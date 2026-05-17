package frc.robot.commands.auto;

public class Autos {

        // public static void registerEventMarkers() {
        //         AutoUtils.registerEventMarker("scoreTower",
        //                         () -> Commands.print("[Auto] Scoring at tower").andThen(new ScoreTower()));
        //         AutoUtils.registerEventMarker("deployIntake",
        //                         () -> Commands.print("[Auto] Deploying intake").andThen(new DeployIntake()));
        //         AutoUtils.registerEventMarker("stowIntake",
        //                         () -> Commands.print("[Auto] Stowing intake").andThen(new StowIntake()));
        //         AutoUtils.registerEventMarker("startPassing",
        //                         () -> Commands.print("[Auto] Manual Passing").andThen(new ManualPass()));
        //         AutoUtils.registerEventMarker("bumpMode",
        //                         () -> Commands.print("[Auto] Activating bump mode").andThen(new BumpMode()));
        //         AutoUtils.registerEventMarker("runIntake",
        //                         () -> Commands.print("[Auto] Running intake").andThen(new RunIntake()));
        //         AutoUtils.registerEventMarker("runHopper",
        //                         () -> Commands.print("[Auto] Running hopper").andThen(new RunHopper()));
        // }
        // // REAL PATHS:

        // public static Command s3_passingNeutralZone(){
        //         Command path1 = 
        //                         AutoUtils.trajectory("Start3_MiddleRightNear")
        //                         .bindEvent("runIntake", "runIntake")
        //                         .bindEvent("bumpMode", "bumpMode")
        //                         .bindEvent("deployIntake", "deployIntake")
        //                         .bindEvent("startPassing", "startPassing")
        //                         .holdFinalPose(false)
        //                         .resetOdometry(true)
        //                         .build();
        //         Command path2 = 
        //                         AutoUtils.trajectory("MiddleRightNear_AllianceRight")
        //                         .bindEvent("runIntake", "runIntake")
        //                         .holdFinalPose(true)
        //                         .build();

        //         return path1.andThen(path2);
                
        // }

        //  public static Command start2_tower() {
        //         Command path = AutoUtils.trajectory("Start2_Shoot")
        //                         .bindEvent("scoreTower", "scoreTower")
        //                         .bindEvent("runHopper", "runHopper")
        //                         .holdFinalPose(true).resetOdometry(true).build();

        //         Command move = (new RunHopper()).withDeadline(path);

        //         // Command full = new ParallelCommandGroup(path.andThen(new ScoreTower()));

        //         Command waitForDeploy = Commands.race(new DeployIntake(), Commands.waitSeconds(2));

        //         return move.andThen(waitForDeploy).andThen(new ScoreTower()).andThen(new FullReset());
        // }
        // // NON USED PATHS
        // public static Command test() {
        //         return AutoUtils.trajectory("test").resetOdometry(true)
        //                         .bindEvent("scoreTower", "scoreTower")
        //                         .bindEvent("runHopper", "runHopper").holdFinalPose(true).build();
        // }

        // public static Command getStart1LeftNear() {
        //         Command path = AutoUtils.trajectory("Start1_LeftNearIntake").holdFinalPose(true)
        //                         .resetOdometry(true).build();
        //         return path;
        // }

        

       

        // public static Command outpostShoot() {
        //         return Commands.sequence(AutoUtils.trajectory("Start3_Outpost")
        //                         // .bindEvent("startHopper", "startHopper")
        //                         .resetOdometry(true).holdFinalPose(true).build(),
        //                         AutoUtils.trajectory("Outpost_Shoot").bindEvent("sourceIntake", "sourceIntake")
        //                                         .bindEvent("startHopper", "startHopper")

        //                                         // .bindEvent("intake", "intake")
        //                                         .holdFinalPose(true).build());
        // }

        // public static Command s1_depot() {
        //         return Commands.sequence(
        //                         AutoUtils.trajectory("Start1_Depot").bindEvent("deployIntake", "deployIntake")
        //                                         .resetOdometry(true).holdFinalPose(true).build(),
        //                         AutoUtils.trajectory("Depot_DepotThrough").bindEvent("runIntake", "runIntake")
        //                                         .holdFinalPose(true).build(),
        //                         AutoUtils.trajectory("DepotThrough_Shoot").bindEvent("shootTower", "shootTower")
        //                                         .holdFinalPose(true).build());
        // }

        // public static Command s2_depot() {
        //         return Commands.sequence(
        //                         AutoUtils.trajectory("Start2_Depot").bindEvent("deployIntake", "deployIntake")
        //                                         .resetOdometry(true).holdFinalPose(true).build(),
        //                         AutoUtils.trajectory("Depot_DepotThrough").bindEvent("runIntake", "runIntake")
        //                                         .holdFinalPose(true).build(),
        //                         AutoUtils.trajectory("DepotThrough_Shoot").bindEvent("shootTower", "shootTower")
        //                                         .holdFinalPose(true).build());
        // }

        // public static Command s3_middle() {
        //         return Commands.sequence(
        //                         AutoUtils.trajectory("Start3_MiddleRightNear").bindEvent("runIntake", "runIntake")
        //                                         .bindEvent("bumpMode", "bumpMode")
        //                                         .bindEvent("deployIntake", "deployIntake")
        //                                         .resetOdometry(true).holdFinalPose(true).build(),
        //                         AutoUtils.trajectory("MiddleRightNear_Shoot").bindEvent("scoreTower", "scoreTower")
        //                                         .bindEvent("bumpMode", "bumpMode").bindEvent("stowIntake", "stowIntake")
        //                                         .holdFinalPose(true).build());
        // }

        // public static Command tripleThreatAuto() {
        //         return Commands.sequence(
        //                         AutoUtils.trajectory("Start1_LeftNearIntake").resetOdometry(true).build(),
        //                         AutoUtils.trajectory("LeftNearIntake_LeftNearIntakeThrough")
        //                                         .bindEvent("intake", "intake").build(),
        //                         AutoUtils.trajectory("LeftNearIntakeThrough_Shoot")
        //                                         .bindEvent("scoreTower", "scoreTower").build());
        // }

        // public static Command getStart2RightNear() {
        //         return AutoUtils.trajectory("Start2_RightNearIntake").resetOdometry(true)
        //                         .holdFinalPose(true).build();
        // }

        // public static Command getTaxiAuto() {
        //         Command path = AutoUtils.trajectory("tinytest").bindEvent("scoreTower", "scoreTower")
        //                         .holdFinalPose(true).resetOdometry(true).build();
        //         return path;
        // }
}
