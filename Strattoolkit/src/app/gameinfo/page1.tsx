import Link from "next/link";
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from "@/components/ui/card";
import { BookOpen, ChevronRight } from "lucide-react";
import { AnimationWrapper } from "@/components/AnimationWrapper";

const infoTopics = [
    {
        title: "The Basics",
        description: "Everything you need to know to get started: Game Mechanics, Subsystems, and Glossary.",
        href: "/gameinfo/basics",
        icon: <BookOpen className="w-8 h-8 text-primary" />
    },
    {
        title: "Kickoff Guide",
        description: "All you need to get started!",
        href: "/gameinfo/kickoff-guide",
        icon: <BookOpen className="w-8 h-8 text-primary" />
    },
    // Future topics will go here
];

export default function GameInfoIndex() {
    return (
        <div className="w-full max-w-6xl mx-auto py-12 px-4 space-y-8">
            <div className="text-center space-y-4">
                <h1 className="text-4xl md:text-5xl font-bold tracking-tight bg-gradient-to-r from-primary to-blue-600 bg-clip-text text-transparent">
                    Game Information
                </h1>
                <p className="text-muted-foreground max-w-2xl mx-auto">
                    Explore documentation and guides about FRC games and rules.
                </p>
            </div>

            <div className="flex flex-wrap justify-center gap-6 max-w-5xl mx-auto">
                {infoTopics.map((topic, index) => (
                    <AnimationWrapper key={topic.href} delay={index * 100}>
                        <Link href={topic.href} className="group h-full w-full md:w-[350px] block">
                            <Card className="h-full border-muted/40 hover:border-primary/50 transition-all hover:shadow-lg bg-card/50 backdrop-blur group-hover:-translate-y-1">
                                <CardHeader className="flex flex-row items-center space-y-0 pb-2 gap-4">
                                    <div className="p-2 bg-primary/10 rounded-lg group-hover:bg-primary/20 transition-colors">
                                        {topic.icon}
                                    </div>
                                    <div className="flex flex-col">
                                        <CardTitle className="text-xl font-bold group-hover:text-primary transition-colors">
                                            {topic.title}
                                        </CardTitle>
                                    </div>
                                </CardHeader>
                                <CardContent>
                                    <CardDescription className="mb-4 text-center sm:text-left">
                                        {topic.description}
                                    </CardDescription>
                                    <div className="flex items-center text-sm font-medium text-primary opacity-0 group-hover:opacity-100 transition-opacity duration-300">
                                        Open Section <ChevronRight className="w-4 h-4 ml-1" />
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
