package frc.robot.config;

import edu.wpi.first.apriltag.AprilTagFieldLayout;
import edu.wpi.first.apriltag.AprilTagFields;
import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.Vector;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.math.numbers.N3;
import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Radians;
import java.util.List;

public class VisionConfig {
    public static final String[] cameraNames = { "1", "2"};

    /**
     * Camera-to-robot transforms for each camera. Each Transform3d represents the
     * position and
     * orientation of the camera relative to the robot center. Order matches
     * cameraNames.
     */
    public static final Transform3d[] cameraTransforms = {
            // 1
            new Transform3d(
                    new Translation3d(
                            Inches.of(12.044),
                            Inches.of(11.748),
                            Inches.of(10.988)),
                    new Rotation3d(
                            Degrees.of(0),
                            Degrees.of(-60),
                            Degrees.of(30))), //this might be 25 but neel said he measured it and changed it to the correct one so I dunno

            // 2
            new Transform3d(
                    new Translation3d(
                            Inches.of(13.241),
                            Inches.of(8.161),
                            Inches.of(10.989)),
                    new Rotation3d(
                            Degrees.of(0),
                            Degrees.of(-60),
                            Degrees.of(-30))),

            // 3
            new Transform3d(
                    new Translation3d(
                            Inches.of(12.082),
                            Inches.of(1.720),
                            Inches.of(10.192)),
                    new Rotation3d(
                            Degrees.of(-60), //These might be off but we aren't using them yet
                            Degrees.of(-70),
                            Degrees.of(70))),
            // 4
            new Transform3d(
                    new Translation3d(
                            Inches.of(12.064),
                            Inches.of(-1.513),
                            Inches.of(10.373)),

                    new Rotation3d(
                            Degrees.of(-60),
                            Degrees.of(-70),//this also one might be off, not 100% sure for this
                            Degrees.of(110))),

            // 5
            new Transform3d(
                    new Translation3d(
                            Inches.of(0),
                            Inches.of(0),
                            Inches.of(0)),

                    new Rotation3d(0, 0, 0)),

            // 6
            new Transform3d(
                    new Translation3d(
                            Inches.of(0),
                            Inches.of(-1.416),
                            Inches.of(19.185)),

                    new Rotation3d(
                            Degrees.of(-50),
                            Degrees.of(0),
                            Degrees.of(0)))
    };

    public static final AprilTagFieldLayout apriltagField = AprilTagFieldLayout
            .loadField(AprilTagFields.k2026RebuiltWelded);

    // ── Rejection thresholds ────────────────────────────────────────

    public static final double MAX_AMBIGUITY_SINGLE_TAG = 0.2;
    public static final double MAX_AMBIGUITY_MULTI_TAG = 0.35;
    public static final double MAX_TAG_DISTANCE_METERS = 6.0;

    /* max deviation from the ground */
    public static final double MAX_Z_ERROR_METERS = Inches.of(10).in(Meters);
    public static final double FIELD_BORDER_MARGIN_METERS = 0.5;

    public static final double FIELD_LENGTH_METERS = apriltagField.getFieldLength();
    public static final double FIELD_WIDTH_METERS = apriltagField.getFieldWidth();

    public static final double AMBIGUITY_SCALE = 3.0;

    // note: this is really stupid but i can't think of another way.
    public static final double[] STD_DEV_DISTANCE_TIERS = { 1.5, 3.5, Double.MAX_VALUE };

    public static final List<Vector<N3>> SINGLE_TAG_STD_DEVS = List.of(
            VecBuilder.fill(0.5, 0.5, 0.5),
            VecBuilder.fill(1.0, 1.0, 1.5),
            VecBuilder.fill(2.0, 2.0, 3.0));

    public static final List<Vector<N3>> MULTI_TAG_STD_DEVS = List.of(
            VecBuilder.fill(0.2, 0.2, 0.3),
            VecBuilder.fill(0.5, 0.5, 0.7),
            VecBuilder.fill(0.8, 0.8, 1.2));
};
