package com.lastnecromancer.quest;

import java.util.ArrayList;
import java.util.List;

public class Quest {
    public final String id;
    public final String title;
    public final String description;
    public final List<String> objectives;
    public final int xpReward;
    public final int soulReward;
    public final boolean mainQuest;
    public int currentStep = 0;

    public Quest(String id, String title, String description, List<String> objectives, int xpReward, int soulReward, boolean mainQuest) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.objectives = objectives;
        this.xpReward = xpReward;
        this.soulReward = soulReward;
        this.mainQuest = mainQuest;
    }

    public String getObjectiveText(int step) {
        if (step >= 0 && step < objectives.size()) return objectives.get(step);
        return "Quest complete.";
    }

    public boolean isComplete() {
        return currentStep >= objectives.size();
    }
}
