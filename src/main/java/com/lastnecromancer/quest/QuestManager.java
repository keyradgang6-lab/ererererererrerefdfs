package com.lastnecromancer.quest;

import com.lastnecromancer.capability.PlayerData;
import com.lastnecromancer.capability.PlayerDataManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class QuestManager {
    public static final QuestManager INSTANCE = new QuestManager();
    private final Map<String, Quest> quests = new HashMap<>();
    private final Map<UUID, Map<String, Integer>> playerProgress = new HashMap<>();

    private QuestManager() {
        registerMainQuests();
        registerSideQuests();
    }

    private void registerMainQuests() {
        add(new Quest("the_awakening", "The Awakening",
            "Awaken in the ancient crypt and learn your first necromancy.",
            list("Wake up in the crypt", "Discover the mysterious voice", "Learn your first ability", "Defeat your first enemy"),
            100, 50, true));
        add(new Quest("first_soul", "First Soul",
            "Defeat enemies and collect your first souls.",
            list("Collect 5 souls", "Unlock Raise Skeleton"),
            150, 75, true));
        add(new Quest("forgotten_graveyard", "The Forgotten Graveyard",
            "Explore the abandoned graveyard and find the summoning altar.",
            list("Enter the graveyard", "Find the summoning altar", "Summon your first undead warrior"),
            200, 100, true));
        add(new Quest("order_of_dawn", "The Order of Dawn",
            "Discover the organization that destroyed your village.",
            list("Find the research facility", "Discover the truth about your past"),
            300, 150, true));
        add(new Quest("first_executioner", "The First Executioner",
            "Hunt down the first commander of the Order and defeat him.",
            list("Locate the Executioner", "Defeat the Executioner", "Obtain the ancient artifact"),
            500, 250, true));
        add(new Quest("path_of_lich", "The Path of the Lich",
            "Unlock advanced necromancy and complete the lich ritual.",
            list("Reach level 20", "Discover lich secrets", "Complete the ancient ritual"),
            800, 400, true));
    }

    private void registerSideQuests() {
        add(new Quest("bone_collector", "Bone Collector",
            "Gather bones from the undead.",
            list("Collect 20 bones"),
            80, 40, false));
        add(new Quest("dark_whispers", "Dark Whispers",
            "Listen to the voices in the void.",
            list("Meditate at the soul altar"),
            60, 30, false));
        add(new Quest("graveyard_keeper", "Graveyard Keeper",
            "Cleanse the graveyard of intruders.",
            list("Defeat 10 enemies in the graveyard"),
            120, 60, false));
    }

    private void add(Quest q) { quests.put(q.id, q); }

    public Quest getQuest(String id) { return quests.get(id); }

    public List<Quest> getAllQuests() { return new ArrayList<>(quests.values()); }

    public List<Quest> getMainQuests() {
        List<Quest> out = new ArrayList<>();
        for (Quest q : quests.values()) if (q.mainQuest) out.add(q);
        return out;
    }

    public int getProgress(PlayerEntity player, String questId) {
        Map<String, Integer> p = playerProgress.get(player.getUuid());
        if (p == null) return 0;
        return p.getOrDefault(questId, 0);
    }

    public void setProgress(PlayerEntity player, String questId, int progress) {
        playerProgress.computeIfAbsent(player.getUuid(), k -> new HashMap<>()).put(questId, progress);
        Quest q = quests.get(questId);
        if (q != null && progress >= q.objectives.size()) {
            completeQuest(player, q);
        }
    }

    public void advance(PlayerEntity player, String questId) {
        Quest q = quests.get(questId);
        if (q == null) return;
        int cur = getProgress(player, questId);
        setProgress(player, questId, cur + 1);
    }

    private void completeQuest(PlayerEntity player, Quest q) {
        PlayerData data = PlayerDataManager.get(player);
        if (data != null) {
            data.addXp(q.xpReward);
            data.addSouls(q.soulReward);
            data.addSkillPoints(1);
        }
        player.sendMessage(Text.literal("Quest Complete: " + q.title).formatted(net.minecraft.ChatFormatting.GREEN), true);
    }

    private static List<String> list(String... s) {
        List<String> l = new ArrayList<>();
        for (String x : s) l.add(x);
        return l;
    }
}
