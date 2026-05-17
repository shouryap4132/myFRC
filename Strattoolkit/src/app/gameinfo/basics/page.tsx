import Link from "next/link";
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from "@/components/ui/card";
import { BookOpen, ChevronRight, Cog, FileText } from "lucide-react";
import { AnimationWrapper } from "@/components/AnimationWrapper";

const infoTopics = [
    {
        title: "FRC Game Mechanics",
        description: "Detailed breakdown of qualification matches, eliminations, ranking points, and game phases.",
        href: "/gameinfo/basics/mechanics",
        icon: <BookOpen className="w-8 h-8 text-primary" />
    },
    {
        title: "Subsystems",
        description: "Overview of common robot mechanisms like Drivetrains, Intakes, and Shooters.",
        href: "/gameinfo/basics/subsystems",
        icon: <Cog className="w-8 h-8 text-primary" />
    },
    {
        title: "Glossary",
        description: "Definitions of common FRC terms like RPs, Serpentine Draft, and Double Elimination.",
        href: "/gameinfo/basics/glossary",
        icon: <FileText className="w-8 h-8 text-primary" />
    },
];

export default function BasicsIndex() {
    return (
        <div className="container mx-auto py-12 px-4 space-y-8">
            <div className="text-center space-y-4">
                <h1 className="text-4xl md:text-5xl font-bold tracking-tight bg-gradient-to-r from-primary to-blue-600 bg-clip-text text-transparent">
                    The Basics
                </h1>
                <p className="text-muted-foreground max-w-2xl mx-auto">
                    Fundamental concepts for understanding FRC games and robots.
                </p>
            </div>

            <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-3 max-w-5xl mx-auto">
                {infoTopics.map((topic, index) => (
                    <AnimationWrapper key={topic.href} delay={index * 100}>
                        <Link href={topic.href} className="group h-full">
                            <Card className="h-full border-muted/40 hover:border-primary/50 transition-all hover:shadow-lg bg-card/50 backdrop-blur group-hover:-translate-y-1">
                                <CardHeader className="flex flex-row items-start justify-between space-y-0 pb-2">
                                    <CardTitle className="text-xl font-bold group-hover:text-primary transition-colors">
                                        {topic.title}
                                    </CardTitle>
                                    <div className="p-2 bg-primary/10 rounded-lg group-hover:bg-primary/20 transition-colors">
                                        {topic.icon}
                                    </div>
                                </CardHeader>
                                <CardContent>
                                    <CardDescription className="mb-4">
                                        {topic.description}
                                    </CardDescription>
                                    <div className="flex items-center text-sm font-medium text-primary opacity-0 group-hover:opacity-100 transition-opacity duration-300">
                                        Read More <ChevronRight className="w-4 h-4 ml-1" />
                                    </div>
                                </CardContent>
                            </Card>
                        </Link>
                    </AnimationWrapper>
                ))}
            </div>
        </div>
    );
}
