import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Separator } from "@/components/ui/separator";

export default function GameMechanicsPage() {
    return (
        <div className="container mx-auto py-12 px-4 space-y-8">
            <div className="text-center space-y-4">
                <h1 className="text-4xl md:text-5xl font-bold tracking-tight text-primary">FRC Game Mechanics</h1>
                <p className="text-muted-foreground max-w-2xl mx-auto">
                    A comprehensive guide to understanding the structure and strategy of First Robotics Competition games.
                </p>
            </div>

            <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-3">
                {/* Table of Contents Card */}
                <Card className="md:col-span-2 lg:col-span-3 bg-card/50 backdrop-blur">
                    <CardHeader>
                        <CardTitle>Overview</CardTitle>
                    </CardHeader>
                    <CardContent>
                        <ol className="grid grid-cols-1 md:grid-cols-2 gap-2 list-decimal list-inside font-medium text-muted-foreground">
                            <li>Quals & Elims</li>
                            <li>Ranking & Seeding</li>
                            <li>RPs (Ranking Points)</li>
                            <li>Auto, Tele, & Endgame</li>
                            <li>Robot Tiers</li>
                            <li>Fouls & Penalties</li>
                            <li>Cycles</li>
                            <li>Metrics & Where</li>
                            <li>Defense</li>
                            <li>Drafting & Picklist</li>
                        </ol>
                    </CardContent>
                </Card>

                {/* Quals & Elims */}
                <Card>
                    <CardHeader>
                        <CardTitle className="text-xl text-primary">1. Quals & Elims</CardTitle>
                    </CardHeader>
                    <CardContent className="space-y-4">
                        <div>
                            <h3 className="font-semibold mb-1">Qualification</h3>
                            <ul className="list-disc list-inside text-sm text-muted-foreground space-y-1">
                                <li>Randomly paired with teams</li>
                                <li>Play to seed first</li>
                                <li>Goal: Win & Bonus RPs</li>
                            </ul>
                        </div>
                        <Separator />
                        <div>
                            <h3 className="font-semibold mb-1">Playoff/Elimination</h3>
                            <ul className="list-disc list-inside text-sm text-muted-foreground space-y-1">
                                <li>Play with selected alliance</li>
                                <li>Double elimination bracket</li>
                                <li>Goal: Win (Prioritize points)</li>
                            </ul>
                        </div>
                    </CardContent>
                </Card>

                {/* Ranking & Seeding */}
                <Card>
                    <CardHeader>
                        <CardTitle className="text-xl text-primary">2. Ranking & Seeding</CardTitle>
                    </CardHeader>
                    <CardContent className="space-y-4">
                        <p className="text-sm text-muted-foreground">
                            Teams are ranked by highest average Ranking Point (RP). Tiebreakers apply for same avg RPs.
                        </p>
                        <div>
                            <h3 className="font-semibold mb-1">Alliance Selections</h3>
                            <p className="text-sm text-muted-foreground">Top 8 seeded teams become alliance captains.</p>
                        </div>
                        <div>
                            <h3 className="font-semibold mb-1">"Locking First"</h3>
                            <p className="text-sm text-muted-foreground">
                                Strategy to earn enough RPs early to guarantee the first seed, allowing early decision making for alliance picks.
                            </p>
                        </div>
                    </CardContent>
                </Card>

                {/* RPs */}
                <Card>
                    <CardHeader>
                        <CardTitle className="text-xl text-primary">3. RPs (Ranking Points)</CardTitle>
                    </CardHeader>
                    <CardContent className="space-y-4">
                        <p className="text-sm text-muted-foreground">
                            Used to measure rank of teams in a competition. No more RPs in playoffs.
                        </p>
                        <ul className="space-y-2 text-sm font-medium">
                            <li className="flex justify-between border-b pb-1">
                                <span>Win</span>
                                <span className="text-primary">2 RP</span>
                            </li>
                            <li className="flex justify-between border-b pb-1">
                                <span>Tie</span>
                                <span className="text-primary">1 RP</span>
                            </li>
                            <li className="flex justify-between border-b pb-1">
                                <span>Lose</span>
                                <span className="text-muted-foreground">0 RP</span>
                            </li>
                            <li className="flex justify-between">
                                <span>Bonus</span>
                                <span className="text-green-500">+2 RP/bonus</span>
                            </li>
                        </ul>
                    </CardContent>
                </Card>

                {/* Auto, Tele, & Endgame */}
                <Card className="md:col-span-2 lg:col-span-3">
                    <CardHeader>
                        <CardTitle className="text-xl text-primary">4. Auto, Tele, & Endgame</CardTitle>
                    </CardHeader>
                    <CardContent className="grid md:grid-cols-3 gap-6">
                        <div className="space-y-2">
                            <h3 className="font-bold text-lg">Autonomous</h3>
                            <p className="text-xs text-muted-foreground uppercase tracking-wider">First 15 Seconds</p>
                            <ul className="list-disc list-inside text-sm text-muted-foreground space-y-1">
                                <li>Robot not controlled by drivers</li>
                                <li>Follows predetermined instructions</li>
                                <li>May have bonus scoring values</li>
                                <li>High level teams run multiple auto programs</li>
                            </ul>
                        </div>

                        <div className="space-y-2 border-l pl-6 md:border-l-0 md:pl-0 md:border-x md:px-6">
                            <h3 className="font-bold text-lg">Teleop</h3>
                            <p className="text-xs text-muted-foreground uppercase tracking-wider">~135 Seconds</p>
                            <ul className="list-disc list-inside text-sm text-muted-foreground space-y-1">
                                <li>Main phase of the game</li>
                                <li>Robots controlled by human drivers</li>
                                <li>Regular scoring values</li>
                            </ul>
                        </div>

                        <div className="space-y-2">
                            <h3 className="font-bold text-lg">Endgame</h3>
                            <p className="text-xs text-muted-foreground uppercase tracking-wider">Last 20-30 Seconds</p>
                            <ul className="list-disc list-inside text-sm text-muted-foreground space-y-1">
                                <li>Additional scoring objectives</li>
                                <li>Examples: Climbing, Ramps</li>
                                <li>Scoring priorities may shift</li>
                            </ul>
                        </div>
                    </CardContent>
                </Card>
            </div>
        </div>
    );
}
