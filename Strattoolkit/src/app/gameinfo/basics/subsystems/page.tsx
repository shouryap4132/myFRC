import { Card, CardContent, CardHeader, CardTitle, CardDescription } from "@/components/ui/card";
import { Cpu, Cog, ArrowUpCircle, Target, Shield, Zap } from "lucide-react";

export default function SubsystemsPage() {
    const subsystems = [
        { name: "Drivetrain", icon: <Cog className="w-6 h-6" />, desc: "The base that moves the robot (Tank, Swerve, Mecanum)." },
        { name: "Intake", icon: <ArrowUpCircle className="w-6 h-6" />, desc: "Mechanism to collect game pieces from the floor or station." },
        { name: "Spindexer", icon: <Zap className="w-6 h-6" />, desc: "A spinning indexer to organize and feed game pieces." },
        { name: "Indexer", icon: <Cpu className="w-6 h-6" />, desc: "Stores and queues game pieces for the shooter." },
        { name: "Elevator", icon: <ArrowUpCircle className="w-6 h-6" />, desc: "Lifts mechanisms or game pieces vertically." },
        { name: "Arm", icon: <Cog className="w-6 h-6" />, desc: "Articulated limb to manipulate game pieces." },
        { name: "Shooter", icon: <Target className="w-6 h-6" />, desc: "Propels game pieces towards a goal." },
        { name: "Climber", icon: <ArrowUpCircle className="w-6 h-6" />, desc: "Lifts the robot at the end of the match." },
        { name: "Turret", icon: <Target className="w-6 h-6" />, desc: "Rotates a mechanism (usually shooter) independently of the chassis." },
    ];

    return (
        <div className="container mx-auto py-12 px-4 space-y-8">
            <div className="text-center space-y-4">
                <h1 className="text-4xl md:text-5xl font-bold tracking-tight text-primary">Robot Subsystems</h1>
                <p className="text-muted-foreground max-w-2xl mx-auto">
                    Common mechanical systems found on FRC robots and their functions.
                </p>
            </div>

            <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-3">
                {subsystems.map((sub) => (
                    <Card key={sub.name} className="bg-card/50 backdrop-blur border-muted/40 hover:border-primary/50 transition-colors h-full">
                        <CardHeader className="flex flex-row items-center gap-4 pb-2">
                            <div className="p-2 bg-primary/10 rounded-lg text-primary">
                                {sub.icon}
                            </div>
                            <CardTitle className="text-xl">{sub.name}</CardTitle>
                        </CardHeader>
                        <CardContent>
                            <CardDescription className="text-base text-muted-foreground">
                                {sub.desc}
                            </CardDescription>
                        </CardContent>
                    </Card>
                ))}
            </div>
        </div>
    );
}
