package com.github.alexthe666.iceandfire;

import com.github.alexthe666.iceandfire.config.ConfigHolder;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.config.ModConfig;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class IafConfig {
    public static boolean customMainMenu = true;
    public static boolean useVanillaFont = false;

    //public static boolean logCascadingWorldGen = false;
    public static boolean generateDragonSkeletons = true;
    public static int generateDragonSkeletonChance = 300;
    public static int generateDragonDenChance = 180;
    public static int generateDragonRoostChance = 360;
    public static int dragonDenGoldAmount = 4;
    public static boolean spawnGlaciers = true;
    public static int glacierSpawnChance = 4;
    public static boolean generateSnowVillages = true;
    public static int generateSnowVillageChance = 100;
    public static Set<ResourceLocation> snowVillageDimensions = Set.of(new ResourceLocation("minecraft:overworld"));
    public static boolean snowVillageDimensionWhitelist = true;
    public static boolean allowSnowForSapphireTrade = true;
    public static int oreToStoneRatioForDragonCaves = 45;
    public static int dragonEggTime = 7200;
    public static int dragonGriefing = 0;
    public static boolean tamedDragonGriefing = true;
    public static int dragonFlapNoiseDistance = 4;
    public static int dragonFluteDistance = 8;
    public static double dragonHealth = 500;
    public static int dragonAttackDamage = 17;
    public static double dragonAttackDamageFire = 2F;
    public static double dragonAttackDamageIce = 2.5F;
    public static double dragonAttackDamageLightning = 3.5F;
    public static boolean lightningDragonParalysis = true;
    public static int lightningDragonParalysisTicks = 10;
    public static int maxDragonFlight = 256;
    public static int dragonFlightHeight = 48;
    public static int dragonGoldSearchLength = 30;
    public static boolean canDragonsHealFromBiting;
    public static boolean canDragonsDespawn = true;
    public static boolean doDragonsSleep = true;
    public static boolean dragonDigWhenStuck = true;
    public static boolean dragonBreathSway = true;
    public static int dragonBreakBlockCooldown = 5;
    public static boolean dragonDropSkull = true;
    public static boolean dragonDropHeart = true;
    public static boolean dragonDropBlood = true;
    public static int dragonTargetSearchLength = 128;
    public static int dragonWanderFromHomeDistance = 40;
    public static int dragonHungerTickRate = 3000;
    public static boolean spawnHippogryphs = true;
    public static int hippogryphSpawnRate = 2;
    public static boolean generateGorgonTemple = true;
    public static int generateGorgonTempleChance = 75;
    public static double gorgonMaxHealth = 100D;
    public static int spawnPixiesChance = 60;
    public static int pixieVillageSize = 5;
    public static boolean pixiesStealItems = true;
    public static int spawnWanderingCyclopsChance = 900;
    public static int spawnCyclopsCaveChance = 170;
    public static int cyclopesSheepSearchLength = 17;
    public static double cyclopsMaxHealth = 150;
    public static double cyclopsAttackStrength = 15;
    public static double cyclopsBiteStrength = 40;
    public static boolean cyclopsGriefing = true;
    public static double sirenMaxHealth = 50D;
    public static boolean sirenShader = true;
    public static int sirenMaxSingTime = 12000;
    public static int sirenTimeBetweenSongs = 2000;
    public static int generateSirenChance = 400;
    public static int hippocampusSpawnChance = 40;
    public static int deathWormTargetSearchLength = 48;
    public static double deathWormMaxHealth = 10D;
    public static double deathWormAttackStrength = 3D;
    public static boolean deathWormAttackMonsters = true;
    public static int deathWormSpawnRate = 2;
    public static int cockatriceChickenSearchLength = 32;
    public static int cockatriceEggChance = 30;
    public static double cockatriceMaxHealth = 40.0D;
    public static boolean chickensLayRottenEggs = true;
    public static boolean spawnCockatrices = true;
    public static int cockatriceSpawnRate = 4;
    public static int stymphalianBirdTargetSearchLength = 48;
    public static int stymphalianBirdFeatherDropChance = 25;
    public static double stymphalianBirdFeatherAttackStength = 1F;
    public static int stymphalianBirdFlockLength = 40;
    public static int stymphalianBirdFlightHeight = 80;
    public static boolean stymphalianBirdsDataTagDrops = true;
    public static boolean stympahlianBirdAttackAnimals = false;
    public static int stymphalianBirdSpawnChance = 80;
    public static boolean spawnTrolls = true;
    public static int trollSpawnRate = 60;
    public static boolean trollsDropWeapon = true;
    public static double trollMaxHealth = 50;
    public static double trollAttackStrength = 10;
    public static boolean villagersFearDragons = true;
    public static boolean animalsFearDragons = true;
    public static int myrmexPregnantTicks = 2500;
    public static int myrmexEggTicks = 3000;
    public static int myrmexLarvaTicks = 35000;
    public static int myrmexColonyGenChance = 150;
    public static int myrmexColonySize = 80;
    public static int myrmexMaximumWanderRadius = 50;
    public static boolean myrmexHiveIgnoreDaytime = false;
    public static double myrmexBaseAttackStrength = 3.0D;
    public static boolean spawnAmphitheres = true;
    public static int amphithereSpawnRate = 50;
    public static float amphithereVillagerSearchLength = 48;
    public static int amphithereTameTime = 400;
    public static double amphithereFlightSpeed = 1.75F;
    public static double amphithereMaxHealth = 50D;
    public static double amphithereAttackStrength = 7D;
    public static int seaSerpentSpawnChance = 250;
    public static boolean seaSerpentGriefing = true;
    public static double seaSerpentBaseHealth = 20D;
    public static double seaSerpentAttackStrength = 4D;
    public static boolean dragonMovedWronglyFix = false;
    public static boolean weezerTinkers = true;
    public static double dragonBlockBreakingDropChance = 0.1D;
    public static boolean dragonAuto3rdPerson = true;
    // Client: texture set name per dragon type ("classic" or "skeleton") and the male dragon spots overlay
    public static String fireDragonTexture = "classic";
    public static String iceDragonTexture = "classic";
    public static String lightningDragonTexture = "classic";
    public static boolean showMaleDragonSpots = false;
    public static double dreadQueenMaxHealth = 750;
    public static boolean generateMausoleums = true;
    public static boolean spawnLiches = true;
    public static int lichSpawnRate = 4;
    public static int lichSpawnChance = 30;
    public static double hydraMaxHealth = 250D;
    public static int generateHydraChance = 120;
    public static boolean explosiveDragonBreath = false;
    public static double weezerTinkersDisarmChance = 0.2F;
    public static boolean chunkLoadSummonCrystal = true;
    public static boolean dragonforgeInvalidRecipesMakeAsh = true;
    public static String dragonforgeMode = "global";
    public static double bloodedGoldElementalBreathMultiplier = 0.5D;
    public static double dangerousWorldGenDistanceLimit = 200;
    public static double dangerousWorldGenSeparationLimit = 300;
    public static double dragonFlightSpeedMod = 1F;
    public static double hippogryphFlightSpeedMod = 1F;
    public static double hippocampusSwimSpeedMod = 1F;
    public static boolean generateGraveyards = true;
    public static double ghostMaxHealth = 30;
    public static double ghostAttackStrength = 3;
    public static boolean graveyardSoilUsedUp = true;
    public static boolean ghostsFromPlayerDeaths = true;

    public static int dragonPathfindingThreads = 3;
    public static int maxDragonPathingNodes = 5000;
    public static boolean pathfindingDebug = false;
    public static boolean dragonWeaponFireAbility = true;
    public static boolean dragonWeaponIceAbility = true;
    public static boolean dragonWeaponLightningAbility = true;
    public static boolean dragonWeaponGoldAbility = true;
    public static int villagerHouseWeight = 5;
    public static int villageAnimalFarmWeight = 5;
    public static boolean allowAttributeOverriding = true;
    public static boolean scaleArmorBreathProtect = false;
    public static boolean hydraHeartPassRegen = true;
    public static boolean cyclopsEyeWeaknessApply = true;

    // Options ported from the 1.12 version
    public static boolean generateDragonDens = true;
    public static boolean generateDragonRoosts = true;
    public static int generateDragonSkeletonMaximumStage = 5;
    public static Map<ResourceLocation, Integer> generateDragonDenChanceForBiome = Map.of();
    public static Map<ResourceLocation, Integer> generateDragonRoostChanceForBiome = Map.of();
    public static Set<ResourceLocation> dragonDimensionList = Set.of(new ResourceLocation("minecraft:overworld"));
    public static boolean dragonDimensionWhitelist = true;
    public static Set<ResourceLocation> chunkGenDimensionList = Set.of(new ResourceLocation("minecraft:overworld"));
    public static boolean chunkGenDimensionWhitelist = true;
    public static boolean generateSilverOre = true;
    public static boolean generateSapphireOre = true;
    public static boolean generateRubyOre = true;
    public static boolean generateCyclopsCaves = true;
    public static boolean generateWanderingCyclops = true;
    public static boolean generatePixieVillages = true;
    public static boolean generateSirenIslands = true;
    public static boolean generateMyrmexColonies = true;
    public static boolean generateHydraCaves = true;
    public static boolean spawnDeathWorm = true;
    public static int deathWormSpawnCheckChance = 0;
    public static int cockatriceSpawnCheckChance = 0;
    public static int trollSpawnCheckChance = 0;
    public static int trollSpawnCheckHeight = 320;
    public static Map<ResourceLocation, Integer> trollSpawnCheckHeightForBiome = Map.of();
    public static Map<ResourceLocation, String> trollSpawnTypeForBiome = Map.of();
    public static boolean spawnHippocampus = true;
    public static boolean spawnSeaSerpents = true;
    public static boolean spawnStymphalianBirds = true;
    public static int dragonFireChargeDamage = 0;
    public static int dragonIceChargeDamage = 0;
    public static int dragonLightningChargeDamage = 0;
    public static int dragonFireExplosionDamage = 7;
    public static int dragonIceExplosionDamage = 7;
    public static int dragonLightningExplosionDamage = 7;
    public static int dragonChargeExplosionDamage = 6;
    public static double dragonBiteHeal = 0.5D;
    public static Map<ResourceLocation, Integer> dragonGriefingBlockChance = Map.of();
    public static Map<ResourceLocation, Integer> dragonGriefingEffectChance = Map.of();
    public static boolean lightningDragonKnockback = true;
    public static boolean breathDamageBypassImmunities = false;
    public static boolean dragonAffectedBlocksRevert = true;
    public static double amphithereTameDamage = 1;
    public static double hydraBaseHealth = 0;
    public static double hydraBiteAttackStrength = 3;
    public static double hydraBreathAttackDamage = 2;
    public static boolean dreadTargetingCheckSight = true;
    public static Set<ResourceLocation> dreadTargetingEntityBlacklist = Set.of();
    public static double myrmexSwarmerAttackStrength = 2;
    public static double myrmexSwarmerMaxHealth = 5;
    public static int pixieCooldown = 24000;
    public static Set<ResourceLocation> stoneEntityBlacklist = Set.of();
    public static boolean stymphalianBirdFeatherProjectileItem = true;
    public static float[] chainLightningDamagePerHop = {5.0F, 4.0F, 3.0F, 2.0F, 1.0F};
    public static boolean chainLightningBypassesArmor = true;
    public static int chainLightningCooldown = 10;
    public static double arcaneBurstDamage = 4.0D;
    public static double arcaneBurstRadius = 3.0D;
    public static int arcaneBurstCooldown = 10;
    public static Set<ResourceLocation> chainLightningEntityBlacklist = Set.of();
    public static boolean chainLightningParalysis = false;
    public static int[] chainLightningParalysisTicksPerHop = {10, 8, 6, 4, 2};
    public static int chainLightningRange = 8;
    public static int dragonCoffeeTicks = 6000;
    public static Set<ResourceLocation> dragonCoffeePotions = Set.of(new ResourceLocation("charm:coffee"));
    public static boolean spookySeason = true;
    public static boolean hydraBreathAcid = false;
    public static boolean manuscriptsInVanillaChests = false;
    public static boolean copperInVanillaChests = false;
    public static double tideTridentBaseDamage = 12;
    public static double tideTridentUnderwaterDamageMultiplier = 1;
    public static double fishingSpearThrownDamage = 5;
    public static boolean fishingSpearCatchesFish = true;
    public static int fishingSpearCatchDurabilityCost = 2;
    public static double fishingSpearCatchChance = 0.5;
    public static int fishingSpearCatchCooldown = 40;
    public static int bloodedDragonArmorSetEffectCooldown = 0;

    public static void bakeClient(final ModConfig config) {
        try {
            customMainMenu = ConfigHolder.CLIENT.customMainMenu.get();
            useVanillaFont = ConfigHolder.CLIENT.useVanillaFont.get();
            dragonAuto3rdPerson = ConfigHolder.CLIENT.dragonAuto3rdPerson.get();
            fireDragonTexture = ConfigHolder.CLIENT.fireDragonTexture.get();
            iceDragonTexture = ConfigHolder.CLIENT.iceDragonTexture.get();
            lightningDragonTexture = ConfigHolder.CLIENT.lightningDragonTexture.get();
            showMaleDragonSpots = ConfigHolder.CLIENT.showMaleDragonSpots.get();
        } catch (Exception e) {
            IceAndFire.LOGGER.warn("An exception was caused trying to load the client config for Ice and Fire.");
            e.printStackTrace();
        }
    }

    public static void bakeServer(final ModConfig config) {
        try {
            generateDragonSkeletons = ConfigHolder.SERVER.generateDragonSkeletons.get();
            generateDragonSkeletonChance = ConfigHolder.SERVER.generateDragonSkeletonChance.get();
            generateDragonDenChance = ConfigHolder.SERVER.generateDragonDenChance.get();
            generateDragonRoostChance = ConfigHolder.SERVER.generateDragonRoostChance.get();
            dragonDenGoldAmount = ConfigHolder.SERVER.dragonDenGoldAmount.get();
            spawnGlaciers = ConfigHolder.SERVER.spawnGlaciers.get();
            glacierSpawnChance = ConfigHolder.SERVER.glacierSpawnChance.get();
            generateSnowVillages = ConfigHolder.SERVER.generateSnowVillages.get();
            generateSnowVillageChance = ConfigHolder.SERVER.generateSnowVillageChance.get();
            snowVillageDimensions = parseIds(ConfigHolder.SERVER.snowVillageDimensions.get(), "Snow Village Dimensions");
            snowVillageDimensionWhitelist = ConfigHolder.SERVER.snowVillageDimensionWhitelist.get();
            allowSnowForSapphireTrade = ConfigHolder.SERVER.allowSnowForSapphireTrade.get();
            oreToStoneRatioForDragonCaves = ConfigHolder.SERVER.oreToStoneRatioForDragonCaves.get();
            dragonEggTime = ConfigHolder.SERVER.dragonEggTime.get();
            dragonGriefing = ConfigHolder.SERVER.dragonGriefing.get();
            tamedDragonGriefing = ConfigHolder.SERVER.tamedDragonGriefing.get();
            dragonFlapNoiseDistance = ConfigHolder.SERVER.dragonFlapNoiseDistance.get();
            dragonFluteDistance = ConfigHolder.SERVER.dragonFluteDistance.get();
            dragonHealth = ConfigHolder.SERVER.dragonHealth.get();
            dragonAttackDamage = ConfigHolder.SERVER.dragonAttackDamage.get();
            dragonAttackDamageFire = ConfigHolder.SERVER.dragonAttackDamageFire.get();
            dragonAttackDamageIce = ConfigHolder.SERVER.dragonAttackDamageIce.get();
            dragonAttackDamageLightning = ConfigHolder.SERVER.dragonAttackDamageLightning.get();
            lightningDragonParalysis = ConfigHolder.SERVER.lightningDragonParalysis.get();
            lightningDragonParalysisTicks = ConfigHolder.SERVER.lightningDragonParalysisTicks.get();
            maxDragonFlight = ConfigHolder.SERVER.maxDragonFlight.get();
            dragonFlightHeight = ConfigHolder.SERVER.dragonFlightHeight.get();
            dragonGoldSearchLength = ConfigHolder.SERVER.dragonGoldSearchLength.get();
            canDragonsHealFromBiting = ConfigHolder.SERVER.canDragonsHealFromBiting.get();
            canDragonsDespawn = ConfigHolder.SERVER.canDragonsDespawn.get();
            doDragonsSleep = ConfigHolder.SERVER.doDragonsSleep.get();
            dragonDigWhenStuck = ConfigHolder.SERVER.dragonDigWhenStuck.get();
            dragonBreathSway = ConfigHolder.SERVER.dragonBreathSway.get();
            dragonBreakBlockCooldown = ConfigHolder.SERVER.dragonBreakBlockCooldown.get();
            dragonDropSkull = ConfigHolder.SERVER.dragonDropSkull.get();
            dragonDropHeart = ConfigHolder.SERVER.dragonDropHeart.get();
            dragonDropBlood = ConfigHolder.SERVER.dragonDropBlood.get();
            dragonTargetSearchLength = ConfigHolder.SERVER.dragonTargetSearchLength.get();
            dragonWanderFromHomeDistance = ConfigHolder.SERVER.dragonWanderFromHomeDistance.get();
            dragonHungerTickRate = ConfigHolder.SERVER.dragonHungerTickRate.get();
            spawnHippogryphs = ConfigHolder.SERVER.spawnHippogryphs.get();
            hippogryphSpawnRate = ConfigHolder.SERVER.hippogryphSpawnRate.get();
            generateGorgonTemple = ConfigHolder.SERVER.generateGorgonTemple.get();
            generateGorgonTempleChance = ConfigHolder.SERVER.generateGorgonTempleChance.get();
            gorgonMaxHealth = ConfigHolder.SERVER.gorgonMaxHealth.get();
            spawnPixiesChance = ConfigHolder.SERVER.spawnPixiesChance.get();
            pixieVillageSize = ConfigHolder.SERVER.pixieVillageSize.get();
            pixiesStealItems = ConfigHolder.SERVER.pixiesStealItems.get();
            spawnWanderingCyclopsChance = ConfigHolder.SERVER.spawnWanderingCyclopsChance.get();
            spawnCyclopsCaveChance = ConfigHolder.SERVER.spawnCyclopsCaveChance.get();
            cyclopesSheepSearchLength = ConfigHolder.SERVER.cyclopesSheepSearchLength.get();
            cyclopsMaxHealth = ConfigHolder.SERVER.cyclopsMaxHealth.get();
            cyclopsAttackStrength = ConfigHolder.SERVER.cyclopsAttackStrength.get();
            cyclopsBiteStrength = ConfigHolder.SERVER.cyclopsBiteStrength.get();
            cyclopsGriefing = ConfigHolder.SERVER.cyclopsGriefing.get();
            sirenMaxHealth = ConfigHolder.SERVER.sirenMaxHealth.get();
            sirenShader = ConfigHolder.SERVER.sirenShader.get();
            sirenMaxSingTime = ConfigHolder.SERVER.sirenMaxSingTime.get();
            sirenTimeBetweenSongs = ConfigHolder.SERVER.sirenTimeBetweenSongs.get();
            generateSirenChance = ConfigHolder.SERVER.generateSirenChance.get();
            hippocampusSpawnChance = ConfigHolder.SERVER.hippocampusSpawnChance.get();
            deathWormTargetSearchLength = ConfigHolder.SERVER.deathWormTargetSearchLength.get();
            deathWormMaxHealth = ConfigHolder.SERVER.deathWormMaxHealth.get();
            deathWormAttackStrength = ConfigHolder.SERVER.deathWormAttackStrength.get();
            deathWormAttackMonsters = ConfigHolder.SERVER.deathWormAttackMonsters.get();
            deathWormSpawnRate = ConfigHolder.SERVER.deathWormSpawnRate.get();
            cockatriceChickenSearchLength = ConfigHolder.SERVER.cockatriceChickenSearchLength.get();
            cockatriceEggChance = ConfigHolder.SERVER.cockatriceEggChance.get();
            cockatriceMaxHealth = ConfigHolder.SERVER.cockatriceMaxHealth.get();
            chickensLayRottenEggs = ConfigHolder.SERVER.chickensLayRottenEggs.get();
            spawnCockatrices = ConfigHolder.SERVER.spawnCockatrices.get();
            cockatriceSpawnRate = ConfigHolder.SERVER.cockatriceSpawnRate.get();
            stymphalianBirdTargetSearchLength = ConfigHolder.SERVER.stymphalianBirdTargetSearchLength.get();
            stymphalianBirdFeatherDropChance = ConfigHolder.SERVER.stymphalianBirdFeatherDropChance.get();
            stymphalianBirdFeatherAttackStength = ConfigHolder.SERVER.stymphalianBirdFeatherAttackStength.get();
            stymphalianBirdFlockLength = ConfigHolder.SERVER.stymphalianBirdFlockLength.get();
            stymphalianBirdFlightHeight = ConfigHolder.SERVER.stymphalianBirdFlightHeight.get();
            stymphalianBirdsDataTagDrops = ConfigHolder.SERVER.stymphalianBirdsDataTagDrops.get();
            stympahlianBirdAttackAnimals = ConfigHolder.SERVER.stympahlianBirdAttackAnimals.get();
            stymphalianBirdSpawnChance = ConfigHolder.SERVER.stymphalianBirdSpawnChance.get();
            spawnTrolls = ConfigHolder.SERVER.spawnTrolls.get();
            trollSpawnRate = ConfigHolder.SERVER.trollSpawnRate.get();
            trollsDropWeapon = ConfigHolder.SERVER.trollsDropWeapon.get();
            trollMaxHealth = ConfigHolder.SERVER.trollMaxHealth.get();
            trollAttackStrength = ConfigHolder.SERVER.trollAttackStrength.get();
            villagersFearDragons = ConfigHolder.SERVER.villagersFearDragons.get();
            animalsFearDragons = ConfigHolder.SERVER.animalsFearDragons.get();
            myrmexPregnantTicks = ConfigHolder.SERVER.myrmexPregnantTicks.get();
            myrmexEggTicks = ConfigHolder.SERVER.myrmexEggTicks.get();
            myrmexLarvaTicks = ConfigHolder.SERVER.myrmexLarvaTicks.get();
            myrmexColonyGenChance = ConfigHolder.SERVER.myrmexColonyGenChance.get();
            myrmexColonySize = ConfigHolder.SERVER.myrmexColonySize.get();
            myrmexBaseAttackStrength = ConfigHolder.SERVER.myrmexBaseAttackStrength.get();
            myrmexMaximumWanderRadius = ConfigHolder.SERVER.myrmexMaximumWanderRadius.get();
            myrmexHiveIgnoreDaytime = ConfigHolder.SERVER.myrmexHiveIgnoreDaytime.get();
            spawnAmphitheres = ConfigHolder.SERVER.spawnAmphitheres.get();
            amphithereSpawnRate = ConfigHolder.SERVER.amphithereSpawnRate.get();
            amphithereVillagerSearchLength = ConfigHolder.SERVER.amphithereVillagerSearchLength.get();
            amphithereTameTime = ConfigHolder.SERVER.amphithereTameTime.get();
            amphithereFlightSpeed = ConfigHolder.SERVER.amphithereFlightSpeed.get();
            amphithereMaxHealth = ConfigHolder.SERVER.amphithereMaxHealth.get();
            amphithereAttackStrength = ConfigHolder.SERVER.amphithereAttackStrength.get();
            seaSerpentSpawnChance = ConfigHolder.SERVER.seaSerpentSpawnChance.get();
            seaSerpentGriefing = ConfigHolder.SERVER.seaSerpentGriefing.get();
            seaSerpentBaseHealth = ConfigHolder.SERVER.seaSerpentBaseHealth.get();
            seaSerpentAttackStrength = ConfigHolder.SERVER.seaSerpentAttackStrength.get();
            dragonMovedWronglyFix = ConfigHolder.SERVER.dragonMovedWronglyFix.get();
            weezerTinkers = ConfigHolder.SERVER.weezerTinkers.get();
            dragonBlockBreakingDropChance = ConfigHolder.SERVER.dragonBlockBreakingDropChance.get();
            generateMausoleums = ConfigHolder.SERVER.generateMausoleums.get();
            spawnLiches = ConfigHolder.SERVER.spawnLiches.get();
            lichSpawnRate = ConfigHolder.SERVER.lichSpawnRate.get();
            dreadQueenMaxHealth = ConfigHolder.SERVER.dreadQueenMaxHealth.get();
            lichSpawnChance = ConfigHolder.SERVER.lichSpawnChance.get();
            hydraMaxHealth = ConfigHolder.SERVER.hydraMaxHealth.get();
            generateHydraChance = ConfigHolder.SERVER.generateHydraChance.get();
            explosiveDragonBreath = ConfigHolder.SERVER.explosiveDragonBreath.get();
            weezerTinkersDisarmChance = ConfigHolder.SERVER.weezerTinkersDisarmChance.get();
            chunkLoadSummonCrystal = ConfigHolder.SERVER.chunkLoadSummonCrystal.get();
            dragonforgeInvalidRecipesMakeAsh = ConfigHolder.SERVER.dragonforgeInvalidRecipesMakeAsh.get();
            dragonforgeMode = ConfigHolder.SERVER.dragonforgeMode.get();
            bloodedGoldElementalBreathMultiplier = ConfigHolder.SERVER.bloodedGoldElementalBreathMultiplier.get();
            dangerousWorldGenDistanceLimit = ConfigHolder.SERVER.dangerousWorldGenDistanceLimit.get();
            dangerousWorldGenSeparationLimit = ConfigHolder.SERVER.dangerousWorldGenSeparationLimit.get();
            dragonFlightSpeedMod = ConfigHolder.SERVER.dragonFlightSpeedMod.get();
            hippogryphFlightSpeedMod = ConfigHolder.SERVER.hippogryphFlightSpeedMod.get();
            hippocampusSwimSpeedMod = ConfigHolder.SERVER.hippocampusSwimSpeedMod.get();
            generateGraveyards = ConfigHolder.SERVER.generateGraveyards.get();
            ghostMaxHealth = ConfigHolder.SERVER.ghostMaxHealth.get();
            ghostAttackStrength = ConfigHolder.SERVER.ghostAttackStrength.get();
            graveyardSoilUsedUp = ConfigHolder.SERVER.graveyardSoilUsedUp.get();
            ghostsFromPlayerDeaths = ConfigHolder.SERVER.ghostSpawnFromPlayerDeaths.get();
            dragonPathfindingThreads = ConfigHolder.SERVER.dragonPathfindingThreads.get();
            maxDragonPathingNodes = ConfigHolder.SERVER.maxDragonPathingNodes.get();
            dragonWeaponFireAbility = ConfigHolder.SERVER.dragonWeaponFireAbility.get();
            dragonWeaponIceAbility = ConfigHolder.SERVER.dragonWeaponIceAbility.get();
            dragonWeaponLightningAbility = ConfigHolder.SERVER.dragonWeaponLightningAbility.get();
            dragonWeaponGoldAbility = ConfigHolder.SERVER.dragonWeaponGoldAbility.get();
            villagerHouseWeight = ConfigHolder.SERVER.villagerHouseWeight.get();
            villageAnimalFarmWeight = ConfigHolder.SERVER.villageAnimalFarmWeight.get();
            allowAttributeOverriding = ConfigHolder.SERVER.allowAttributeOverriding.get();
            pathfindingDebug = ConfigHolder.SERVER.pathfindingDebug.get();
            scaleArmorBreathProtect = ConfigHolder.SERVER.scaleArmorBreathProtect.get();
            hydraHeartPassRegen = ConfigHolder.SERVER.hydraHeartPassRegen.get();
            cyclopsEyeWeaknessApply = ConfigHolder.SERVER.cyclopsEyeWeaknessApply.get();

            generateDragonDens = ConfigHolder.SERVER.generateDragonDens.get();
            generateDragonRoosts = ConfigHolder.SERVER.generateDragonRoosts.get();
            generateDragonSkeletonMaximumStage = ConfigHolder.SERVER.generateDragonSkeletonMaximumStage.get();
            generateDragonDenChanceForBiome = parseIntMap(ConfigHolder.SERVER.generateDragonDenChanceForBiome.get(), "Generate Dragon Caves Biome Chance");
            generateDragonRoostChanceForBiome = parseIntMap(ConfigHolder.SERVER.generateDragonRoostChanceForBiome.get(), "Generate Dragon Roosts Biome Chance");
            dragonDimensionList = parseIds(ConfigHolder.SERVER.dragonDimensionList.get(), "Dragon Dimension List");
            dragonDimensionWhitelist = ConfigHolder.SERVER.dragonDimensionWhitelist.get();
            chunkGenDimensionList = parseIds(ConfigHolder.SERVER.chunkGenDimensionList.get(), "World Gen Dimension List");
            chunkGenDimensionWhitelist = ConfigHolder.SERVER.chunkGenDimensionWhitelist.get();
            generateSilverOre = ConfigHolder.SERVER.generateSilverOre.get();
            generateSapphireOre = ConfigHolder.SERVER.generateSapphireOre.get();
            generateRubyOre = ConfigHolder.SERVER.generateRubyOre.get();
            generateCyclopsCaves = ConfigHolder.SERVER.generateCyclopsCaves.get();
            generateWanderingCyclops = ConfigHolder.SERVER.generateWanderingCyclops.get();
            generatePixieVillages = ConfigHolder.SERVER.generatePixieVillages.get();
            generateSirenIslands = ConfigHolder.SERVER.generateSirenIslands.get();
            generateMyrmexColonies = ConfigHolder.SERVER.generateMyrmexColonies.get();
            generateHydraCaves = ConfigHolder.SERVER.generateHydraCaves.get();
            spawnDeathWorm = ConfigHolder.SERVER.spawnDeathWorm.get();
            deathWormSpawnCheckChance = ConfigHolder.SERVER.deathWormSpawnCheckChance.get();
            cockatriceSpawnCheckChance = ConfigHolder.SERVER.cockatriceSpawnCheckChance.get();
            trollSpawnCheckChance = ConfigHolder.SERVER.trollSpawnCheckChance.get();
            trollSpawnCheckHeight = ConfigHolder.SERVER.trollSpawnCheckHeight.get();
            trollSpawnCheckHeightForBiome = parseIntMap(ConfigHolder.SERVER.trollSpawnCheckHeightForBiome.get(), "Troll Spawn Check Height For Biome");
            trollSpawnTypeForBiome = parseStringMap(ConfigHolder.SERVER.trollSpawnTypeForBiome.get(), "Troll Spawn Type For Biome");
            spawnHippocampus = ConfigHolder.SERVER.spawnHippocampus.get();
            spawnSeaSerpents = ConfigHolder.SERVER.spawnSeaSerpents.get();
            spawnStymphalianBirds = ConfigHolder.SERVER.spawnStymphalianBirds.get();
            dragonFireChargeDamage = ConfigHolder.SERVER.dragonFireChargeDamage.get();
            dragonIceChargeDamage = ConfigHolder.SERVER.dragonIceChargeDamage.get();
            dragonLightningChargeDamage = ConfigHolder.SERVER.dragonLightningChargeDamage.get();
            dragonFireExplosionDamage = ConfigHolder.SERVER.dragonFireExplosionDamage.get();
            dragonIceExplosionDamage = ConfigHolder.SERVER.dragonIceExplosionDamage.get();
            dragonLightningExplosionDamage = ConfigHolder.SERVER.dragonLightningExplosionDamage.get();
            dragonChargeExplosionDamage = ConfigHolder.SERVER.dragonChargeExplosionDamage.get();
            dragonBiteHeal = ConfigHolder.SERVER.dragonBiteHeal.get();
            dragonGriefingBlockChance = parseIntMap(ConfigHolder.SERVER.dragonGriefingBlockChance.get(), "Dragon Griefing Block Drop Chance");
            dragonGriefingEffectChance = parseIntMap(ConfigHolder.SERVER.dragonGriefingEffectChance.get(), "Dragon Griefing Block Effect Chance");
            lightningDragonKnockback = ConfigHolder.SERVER.lightningDragonKnockback.get();
            breathDamageBypassImmunities = ConfigHolder.SERVER.breathDamageBypassImmunities.get();
            dragonAffectedBlocksRevert = ConfigHolder.SERVER.dragonAffectedBlocksRevert.get();
            amphithereTameDamage = ConfigHolder.SERVER.amphithereTameDamage.get();
            hydraBaseHealth = ConfigHolder.SERVER.hydraBaseHealth.get();
            hydraBiteAttackStrength = ConfigHolder.SERVER.hydraBiteAttackStrength.get();
            hydraBreathAttackDamage = ConfigHolder.SERVER.hydraBreathAttackDamage.get();
            dreadTargetingCheckSight = ConfigHolder.SERVER.dreadTargetingCheckSight.get();
            dreadTargetingEntityBlacklist = parseIds(ConfigHolder.SERVER.dreadTargetingEntityBlacklist.get(), "Dread Targeting Entity Blacklist");
            myrmexSwarmerAttackStrength = ConfigHolder.SERVER.myrmexSwarmerAttackStrength.get();
            myrmexSwarmerMaxHealth = ConfigHolder.SERVER.myrmexSwarmerMaxHealth.get();
            pixieCooldown = ConfigHolder.SERVER.pixieCooldown.get();
            stoneEntityBlacklist = parseIds(ConfigHolder.SERVER.stoneEntityBlacklist.get(), "Stone Entity Blacklist");
            stymphalianBirdFeatherProjectileItem = ConfigHolder.SERVER.stymphalianBirdFeatherProjectileItem.get();
            chainLightningDamagePerHop = toFloatArray(ConfigHolder.SERVER.chainLightningDamagePerHop.get());
            chainLightningBypassesArmor = ConfigHolder.SERVER.chainLightningBypassesArmor.get();
            chainLightningCooldown = ConfigHolder.SERVER.chainLightningCooldown.get();
            arcaneBurstDamage = ConfigHolder.SERVER.arcaneBurstDamage.get();
            arcaneBurstRadius = ConfigHolder.SERVER.arcaneBurstRadius.get();
            arcaneBurstCooldown = ConfigHolder.SERVER.arcaneBurstCooldown.get();
            chainLightningEntityBlacklist = parseIds(ConfigHolder.SERVER.chainLightningEntityBlacklist.get(), "Chain Lightning Entity Blacklist");
            chainLightningParalysis = ConfigHolder.SERVER.chainLightningParalysis.get();
            chainLightningParalysisTicksPerHop = ConfigHolder.SERVER.chainLightningParalysisTicksPerHop.get().stream().mapToInt(Integer::intValue).toArray();
            chainLightningRange = ConfigHolder.SERVER.chainLightningRange.get();
            dragonCoffeeTicks = ConfigHolder.SERVER.dragonCoffeeTicks.get();
            dragonCoffeePotions = parseIds(ConfigHolder.SERVER.dragonCoffeePotions.get(), "Dragon Coffee Potions");
            spookySeason = ConfigHolder.SERVER.spookySeason.get();
            hydraBreathAcid = ConfigHolder.SERVER.hydraBreathAcid.get();
            manuscriptsInVanillaChests = ConfigHolder.SERVER.manuscriptsInVanillaChests.get();
            copperInVanillaChests = ConfigHolder.SERVER.copperInVanillaChests.get();
            tideTridentBaseDamage = ConfigHolder.SERVER.tideTridentBaseDamage.get();
            tideTridentUnderwaterDamageMultiplier = ConfigHolder.SERVER.tideTridentUnderwaterDamageMultiplier.get();
            fishingSpearThrownDamage = ConfigHolder.SERVER.fishingSpearThrownDamage.get();
            fishingSpearCatchesFish = ConfigHolder.SERVER.fishingSpearCatchesFish.get();
            fishingSpearCatchDurabilityCost = ConfigHolder.SERVER.fishingSpearCatchDurabilityCost.get();
            fishingSpearCatchChance = ConfigHolder.SERVER.fishingSpearCatchChance.get();
            fishingSpearCatchCooldown = ConfigHolder.SERVER.fishingSpearCatchCooldown.get();
            bloodedDragonArmorSetEffectCooldown = ConfigHolder.SERVER.bloodedDragonArmorSetEffectCooldown.get();
        } catch (Exception e) {
            IceAndFire.LOGGER.warn("An exception was caused trying to load the common config for Ice and Fire.");
            e.printStackTrace();
        }
    }

    // Reads "namespace:path" entries; bad entries are logged and skipped
    private static Set<ResourceLocation> parseIds(List<? extends String> entries, String option) {
        Set<ResourceLocation> ids = new HashSet<>();
        for (String entry : entries) {
            ResourceLocation id = ResourceLocation.tryParse(entry.trim());
            if (id == null || entry.isBlank()) {
                IceAndFire.LOGGER.warn("Ignoring invalid entry \"{}\" in Ice and Fire config option \"{}\"", entry, option);
            } else {
                ids.add(id);
            }
        }
        return ids;
    }

    // Reads "namespace:path=value" entries into a map of strings
    private static Map<ResourceLocation, String> parseStringMap(List<? extends String> entries, String option) {
        Map<ResourceLocation, String> map = new HashMap<>();
        for (String entry : entries) {
            int split = entry.lastIndexOf('=');
            ResourceLocation id = split > 0 ? ResourceLocation.tryParse(entry.substring(0, split).trim()) : null;
            if (id == null) {
                IceAndFire.LOGGER.warn("Ignoring invalid entry \"{}\" in Ice and Fire config option \"{}\" (expected id=value)", entry, option);
            } else {
                map.put(id, entry.substring(split + 1).trim());
            }
        }
        return map;
    }

    // Reads "namespace:path=number" entries into a map of numbers
    private static Map<ResourceLocation, Integer> parseIntMap(List<? extends String> entries, String option) {
        Map<ResourceLocation, Integer> map = new HashMap<>();
        parseStringMap(entries, option).forEach((id, value) -> {
            try {
                map.put(id, Integer.parseInt(value));
            } catch (NumberFormatException e) {
                IceAndFire.LOGGER.warn("Ignoring invalid number \"{}\" for {} in Ice and Fire config option \"{}\"", value, id, option);
            }
        });
        return map;
    }

    private static float[] toFloatArray(List<? extends Number> values) {
        float[] array = new float[values.size()];
        for (int i = 0; i < array.length; i++) {
            array[i] = values.get(i).floatValue();
        }
        return array;
    }

}
