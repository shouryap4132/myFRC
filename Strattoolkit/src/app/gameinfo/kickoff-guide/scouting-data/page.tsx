import { NavbarServerConfig } from "@/components/NavbarServerConfig";
import { Database, LineChart, FileText, Smartphone, Tablet, Eye, ArrowLeft, ExternalLink, Activity, Network } from "lucide-react";
import Link from "next/link";
import { cn } from "@/lib/utils";

export default function ScoutingDataPage() {
    return (
        <div className="min-h-screen bg-background text-foreground">
            <NavbarServerConfig />

            <main className="container mx-auto px-4 py-12 max-w-5xl">
                <Link
                    href="/gameinfo/kickoff-guide"
                    className="inline-flex items-center gap-2 text-sm text-muted-foreground hover:text-foreground mb-8 transition-colors"
                >
                    <ArrowLeft className="w-4 h-4" />
                    Back to Kickoff Guide
                </Link>

                <header className="mb-12 space-y-4">
                    <div className="inline-flex items-center justify-center p-3 rounded-full bg-primary/10 text-primary mb-4">
                        <Database className="w-6 h-6" />
                    </div>
                    <h1 className="text-5xl md:text-6xl font-extrabold tracking-tight text-foreground">
                        Scouting & Data
                    </h1>
                    <p className="text-xl text-muted-foreground max-w-3xl">
                        Data wins championships. Comprehensive guide to collecting, analyzing, and using match data for strategic dominance.
                    </p>
                </header>

                {/* Why Scout? */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <div className="flex items-center gap-3 mb-6">
                        <LineChart className="w-8 h-8 text-primary" />
                        <h2 className="text-3xl font-bold">Why Scout?</h2>
                    </div>
                    <div className="prose prose-lg dark:prose-invert max-w-none text-muted-foreground">
                        <p>
                            Scouting transforms raw observations into actionable strategy. It is not just about recording numbers; it's about understanding the playing field.
                        </p>
                        <div className="grid md:grid-cols-2 gap-6 my-6 not-prose">
                            <div className="p-6 bg-background rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                <h3 className="font-bold text-lg mb-2 text-foreground">During Qualifications</h3>
                                <p className="text-sm">
                                    Develop <strong>match strategies</strong> based on your partners' strengths and opponents' weaknesses. Predict match outcomes and adjust tactics.
                                </p>
                            </div>
                            <div className="p-6 bg-background rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                <h3 className="font-bold text-lg mb-2 text-foreground">During Alliance Selection</h3>
                                <p className="text-sm">
                                    Create accurate <strong>picklists</strong>. Identify "sleeper" picks—teams that rank low but perform well—that others might miss.
                                </p>
                            </div>
                        </div>
                    </div>
                </section>

                {/* Types of Scouting */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <h2 className="text-3xl font-bold mb-6">Methods of Data Collection</h2>

                    <div className="space-y-6">
                        {/* Objective */}
                        <div className="flex flex-col md:flex-row gap-6 p-6 bg-background rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.01] hover:shadow-sm">
                            <div className="flex-shrink-0">
                                <div className="p-3 bg-primary/10 rounded-xl text-primary">
                                    <Tablet className="w-8 h-8" />
                                </div>
                            </div>
                            <div>
                                <h3 className="text-2xl font-bold mb-2">Objective Scouting</h3>
                                <p className="text-muted-foreground mb-3">
                                    Quantitative data collected during matches. Usually 1 scouter per robot (6 scouters total).
                                </p>
                                <div className="grid sm:grid-cols-2 gap-4">
                                    <ul className="text-sm space-y-1 text-muted-foreground">
                                        <li className="font-medium text-foreground">Data Points:</li>
                                        <li>• Points scored (Auto/Teleop)</li>
                                        <li>• Game pieces scored (Low/High)</li>
                                        <li>• Cycles per match</li>
                                        <li>• Endgame (Climb success/level/fail)</li>
                                    </ul>
                                    <ul className="text-sm space-y-1 text-muted-foreground">
                                        <li className="font-medium text-foreground">Tools:</li>
                                        <li>• Scouting Apps (custom or generic)</li>
                                        <li>• Google Forms</li>
                                        <li>• Paper Sheets (failsafe)</li>
                                    </ul>
                                </div>
                            </div>
                        </div>

                        {/* Subjective */}
                        <div className="flex flex-col md:flex-row gap-6 p-6 bg-background rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.01] hover:shadow-sm">
                            <div className="flex-shrink-0">
                                <div className="p-3 bg-primary/10 rounded-xl text-primary">
                                    <Eye className="w-8 h-8" />
                                </div>
                            </div>
                            <div>
                                <h3 className="text-2xl font-bold mb-2">Subjective Scouting</h3>
                                <p className="text-muted-foreground mb-3">
                                    Qualitative observations about driver skill, robot reliability, and strategy.
                                </p>
                                <div className="grid sm:grid-cols-2 gap-4">
                                    <ul className="text-sm space-y-1 text-muted-foreground">
                                        <li className="font-medium text-foreground">Observations:</li>
                                        <li>• Driver skill (smooth vs. jerky)</li>
                                        <li>• Defense quality (effective/fouls)</li>
                                        <li>• Speed & maneuverability</li>
                                        <li>• "Clutch" factor</li>
                                    </ul>
                                    <div className="bg-accent/50 p-3 rounded-lg text-xs border border-primary/20 hover:bg-accent transition-colors">
                                        <strong>Note:</strong> Subjective data helps break ties between robots with similar stats.
                                    </div>
                                </div>
                            </div>
                        </div>

                        {/* Pit Scouting */}
                        <div className="flex flex-col md:flex-row gap-6 p-6 bg-background rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.01] hover:shadow-sm">
                            <div className="flex-shrink-0">
                                <div className="p-3 bg-primary/10 rounded-xl text-primary">
                                    <FileText className="w-8 h-8" />
                                </div>
                            </div>
                            <div>
                                <h3 className="text-2xl font-bold mb-2">Pit Scouting</h3>
                                <p className="text-muted-foreground mb-3">
                                    Gathering technical specs and taking photos of robots in the pits before matches start.
                                </p>
                                <div className="grid sm:grid-cols-2 gap-4">
                                    <ul className="text-sm space-y-1 text-muted-foreground">
                                        <li className="font-medium text-foreground">Collect:</li>
                                        <li>• Drivetrain type (Swerve/Tank)</li>
                                        <li>• Robot weight & dimensions</li>
                                        <li>• Photos (Iso & mechanisms)</li>
                                        <li>• Auto capabilities (claimed)</li>
                                    </ul>
                                    <div className="bg-accent/50 p-3 rounded-lg text-xs border border-primary/20 hover:bg-accent transition-colors">
                                        <strong>Verify!</strong> Teams often overestimate their capabilities in the pits. Trust match data over pit promises.
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </section>

                {/* Metrics */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <div className="flex items-center gap-3 mb-6">
                        <Activity className="w-8 h-8 text-primary" />
                        <h2 className="text-3xl font-bold">Advanced Metrics</h2>
                    </div>
                    <div className="grid md:grid-cols-2 gap-6">
                        <div className="p-5 bg-background rounded-xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                            <h3 className="text-xl font-bold mb-2 text-foreground">EPA (Expected Points Added)</h3>
                            <p className="text-sm text-muted-foreground mb-3">
                                A predictive model that estimates how many points a robot contributes to its alliance's score.
                            </p>
                            <div className="text-xs bg-muted p-2 rounded border border-border text-muted-foreground">
                                Uses past match scores to solve a system of linear equations. Most popular metric on Statbotics.io.
                            </div>
                        </div>
                        <div className="p-5 bg-background rounded-xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                            <h3 className="text-xl font-bold mb-2 text-foreground">OPR (Offensive Power Rating)</h3>
                            <p className="text-sm text-muted-foreground mb-3">
                                Similar to EPA but purely calculates offensive contribution based on match scores.
                            </p>
                        </div>
                        <div className="p-5 bg-background rounded-xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                            <h3 className="text-xl font-bold mb-2 text-foreground">DPR (Defensive Power Rating)</h3>
                            <p className="text-sm text-muted-foreground mb-3">
                                Calculates how many points a team <em>prevents</em> on average when they play.
                            </p>
                        </div>
                        <div className="p-5 bg-background rounded-xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                            <h3 className="text-xl font-bold mb-2 text-foreground">CCWM (Calculated Contribution to Win Margin)</h3>
                            <p className="text-sm text-muted-foreground mb-3">
                                OPR minus DPR. A measure of net point contribution. OPR - DPR ≈ CCWM.
                            </p>
                        </div>
                    </div>
                </section>

                {/* Tools */}
                <section className="bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <h2 className="text-2xl font-bold mb-4">Recommended Tools</h2>
                    <div className="grid md:grid-cols-3 gap-4">
                        <Link
                            href="https://statbotics.io"
                            target="_blank"
                            className="group p-4 rounded-xl border border-border hover:border-primary transition-all hover:scale-[1.02] bg-background hover:shadow-sm"
                        >
                            <div className="flex items-center justify-between mb-2">
                                <span className="font-bold text-lg group-hover:text-primary transition-colors">Statbotics.io</span>
                                <ExternalLink className="w-5 h-5 opacity-50 group-hover:opacity-100 transition-opacity" />
                            </div>
                            <p className="text-sm text-muted-foreground">
                                The gold standard for pre-match strategy and world rankings.
                            </p>
                        </Link>
                        <Link
                            href="https://www.thebluealliance.com"
                            target="_blank"
                            className="group p-4 rounded-xl border border-border hover:border-primary transition-all hover:scale-[1.02] bg-background hover:shadow-sm"
                        >
                            <div className="flex items-center justify-between mb-2">
                                <span className="font-bold text-lg group-hover:text-primary transition-colors">The Blue Alliance</span>
                                <ExternalLink className="w-5 h-5 opacity-50 group-hover:opacity-100 transition-opacity" />
                            </div>
                            <p className="text-sm text-muted-foreground">
                                Official match results, schedules, and unparalleled video archives.
                            </p>
                        </Link>
                        <div className="p-4 rounded-xl border border-border bg-background opacity-75 cursor-not-allowed">
                            <div className="flex items-center justify-between mb-2">
                                <span className="font-bold text-lg">Tableau / Excel</span>
                                <Network className="w-5 h-5 opacity-50" />
                            </div>
                            <p className="text-sm text-muted-foreground">
                                For custom data visualization and deep dives into raw data.
                            </p>
                        </div>
                    </div>
                </section>
            </main>
        </div>
    );
}