package neon.xdp.data.scripts.campaign.ids;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.PersonImportance;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.characters.FullName;
import com.fs.starfarer.api.characters.ImportantPeopleAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.util.WeightedRandomPicker;
import lunalib.lunaSettings.LunaSettings;

import neon.xdp.data.plugins.XDPModPlugin;
import neon.xdp.data.scripts.world.vigil.*;

import static com.fs.starfarer.api.campaign.AICoreOfficerPlugin.AUTOMATED_POINTS_MULT;
import static com.fs.starfarer.api.impl.campaign.AICoreOfficerPluginImpl.*;

public class XDP_People {

    public static String INVICTA = "xdp_invicta";
    public static String STEADFAST = "xdp_steadfast";
    public static String PRESIDING = "xdp_presiding";

    public static PersonAPI getPerson(String id){
        return Global.getSector().getImportantPeople().getPerson(id);
    }

    public void xdp_createPeople() {
        ImportantPeopleAPI ip = Global.getSector().getImportantPeople();

        if (getPerson(STEADFAST) == null) {
            PersonAPI steadfast = Global.getFactory().createPerson();
            //PersonAPI steadfast = Misc.getAICoreOfficerPlugin(Commodities.BETA_CORE).createPerson(Commodities.BETA_CORE, Factions.DERELICT, Misc.random);
            steadfast.setId(STEADFAST);
            steadfast.setAICoreId(Commodities.BETA_CORE);
            steadfast.setGender(FullName.Gender.ANY);
            steadfast.setPostId(Ranks.POST_ADMINISTRATOR);
            steadfast.setRankId(Ranks.AI_CORE);
            steadfast.getName().setFirst("Eminent");
            steadfast.getName().setLast("Steadfast");
            steadfast.setPortraitSprite("graphics/portraits/portrait_ai3.png");

            steadfast.setFaction("derelict");
            steadfast.setImportance(PersonImportance.MEDIUM);

            steadfast.getStats().setSkillLevel("damage_control", 2.0F);
            steadfast.getStats().setSkillLevel("target_analysis", 2.0F);
            steadfast.getStats().setSkillLevel("impact_mitigation", 2.0F);
            steadfast.getStats().setSkillLevel("combat_endurance", 2.0F);
            steadfast.getStats().setSkillLevel("point_defense", 2.0F);
            steadfast.getStats().setSkillLevel("systems_expertise", 2.0F);

            //steadfast.getStats().setSkillLevel(Skills.HYPERCOGNITION, 1);
            steadfast.getStats().setSkillLevel(Skills.INDUSTRIAL_PLANNING, 1);

            steadfast.setPersonality(Personalities.RECKLESS);

            steadfast.getMemoryWithoutUpdate().set(AUTOMATED_POINTS_MULT, BETA_MULT);

            MarketAPI market = Global.getSector().getEconomy().getMarket("xdp_holdout_market");
            market.setAdmin(steadfast);
            market.getCommDirectory().addPerson(steadfast, 0);
            market.addPerson(steadfast);
            market.getCommDirectory().getEntryForPerson(steadfast).setHidden(false);

            ip.addPerson(steadfast);
        }

        /*if (getPerson(PRESIDING) == null) {
            PersonAPI presiding = Global.getFactory().createPerson();
            //PersonAPI presiding = Misc.getAICoreOfficerPlugin(Commodities.GAMMA_CORE).createPerson(Commodities.GAMMA_CORE, Factions.DERELICT, Misc.random);
            presiding.setId(PRESIDING);
            presiding.setAICoreId(Commodities.GAMMA_CORE);
            presiding.setGender(FullName.Gender.ANY);
            presiding.setPostId(Ranks.POST_PORTMASTER);
            presiding.setRankId(Ranks.AI_CORE);
            presiding.getName().setFirst("Nine");
            presiding.getName().setLast("Presiding");
            presiding.setPortraitSprite("graphics/portraits/portrait_ai1b.png");

            presiding.setFaction("derelict");
            presiding.setImportance(PersonImportance.VERY_LOW);

            presiding.getStats().setSkillLevel("damage_control", 2.0F);
            presiding.getStats().setSkillLevel("combat_endurance", 2.0F);
            presiding.getStats().setSkillLevel("systems_expertise", 2.0F);

            presiding.setPersonality(Personalities.RECKLESS);

            presiding.getMemoryWithoutUpdate().set(AUTOMATED_POINTS_MULT, GAMMA_POINTS);

            MarketAPI market = Global.getSector().getEconomy().getMarket("xdp_holdout_market");

            market.getCommDirectory().addPerson(presiding, 1);
            market.addPerson(presiding);
            market.getCommDirectory().getEntryForPerson(presiding).setHidden(false);

            ip.addPerson(presiding);
        }*/
    }
}
