import { Card, CardContent, CardHeader, CardTitle, CardDescription } from "@/components/ui/card";
import { Separator } from "@/components/ui/separator";

export default function GlossaryPage() {
    const terms = [
        {
            term: "RP (Ranking Points)",
            definition: "The rank where teams stand in compared to the rest of the teams. Ranked by highest average ranking point (with tiebreakers for same avg RPs)."
        },
        {
            term: "Seed/Placement",
            definition: "Ranking on leaderboard. Alliance selections: top 8 seeded teams become captains of alliances."
        },
        {
            term: "Serpentine Draft",
            definition: "Alliance Selection methodology where it goes from alliance one to eight. Then it goes backwards for the 3rd team pick."
        },
        {
            term: "Double Elim",
            definition: "Playoff matches are played in double matches where the alliance (3 teams) must lose twice to be eliminated (two matches and you’re out!)."
        }
    ];

    return (
        <div className="container mx-auto py-12 px-4 space-y-8">
            <div className="text-center space-y-4">
                <h1 className="text-4xl md:text-5xl font-bold tracking-tight text-primary">FRC Glossary</h1>
                <p className="text-muted-foreground max-w-2xl mx-auto">
                    Key terms and definitions to know for competition.
                </p>
            </div>

            <div className="grid gap-6 max-w-4xl mx-auto">
                {terms.map((item, index) => (
                    <Card key={item.term} className="bg-card/50 backdrop-blur border-muted/40 transition-colors">
                        <CardHeader>
                            <CardTitle className="text-2xl text-primary">{item.term}</CardTitle>
                        </CardHeader>
                        <CardContent>
                            <CardDescription className="text-base text-foreground/90">
                                {item.definition}
                            </CardDescription>
                        </CardContent>
                    </Card>
                ))}
            </div>
        </div>
    );
}
