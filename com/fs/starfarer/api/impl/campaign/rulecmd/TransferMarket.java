package com.fs.starfarer.api.impl.campaign.rulecmd;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.InteractionDialogAPI;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.campaign.rules.MemoryAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.ids.Factions;
import com.fs.starfarer.api.impl.campaign.ids.Ranks;
import com.fs.starfarer.api.impl.campaign.rulecmd.BaseCommandPlugin;
import com.fs.starfarer.api.util.Misc;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public class TransferMarket extends BaseCommandPlugin {

    @Override
    public boolean execute(String ruleId,
                           InteractionDialogAPI dialog,
                           List<Misc.Token> params,
                           Map<String, MemoryAPI> memoryMap) {

        if (dialog == null) return false;

        String sectorEntityId = params.get(0).getString(memoryMap);
        SectorEntityToken sectorEntity = Global.getSector().getEntityById(sectorEntityId);
        if (sectorEntity == null) return false;

        MarketAPI targetMarket = sectorEntity.getMarket();
        if (targetMarket == null) return false;

        String targetFactionId = params.get(1).getString(memoryMap);

        sectorEntity.setFaction(targetFactionId);
        targetMarket.setFactionId(targetFactionId);
        targetMarket.setPlayerOwned(true);

        ArrayList<String> selectedPostIds = new ArrayList<>();
        selectedPostIds.add(Ranks.POST_BASE_COMMANDER);
        selectedPostIds.add(Ranks.POST_STATION_COMMANDER);
        selectedPostIds.add(Ranks.POST_PERSONNEL_OFFICER);
        selectedPostIds.add(Ranks.POST_PORTMASTER);
        selectedPostIds.add(Ranks.POST_SUPPLY_OFFICER);

        for (PersonAPI person : targetMarket.getPeopleCopy()) {
            if(selectedPostIds.contains(person.getPostId())) {
                person.setFaction(Factions.PLAYER);
            }
        }

        //done!
        return true;
    }
}

