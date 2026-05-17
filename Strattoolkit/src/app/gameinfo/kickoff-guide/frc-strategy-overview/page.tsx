import { NavbarServerConfig } from "@/components/NavbarServerConfig";
import { BookOpen, Trophy, Cpu, Database, Shield, Globe, ArrowLeft, ExternalLink, Lightbulb, Target } from "lucide-react";
import Link from "next/link";
import { cn } from "@/lib/utils";

export default function StrategyGuidePage() {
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
                {/* Header */}
                <header className="mb-16 text-center space-y-4 animate-in fade-in slide-in-from-bottom-4 duration-700">
                    <div className="inline-flex items-center justify-center p-3 rounded-full bg-primary/10 text-primary mb-4">
                        <BookOpen className="w-6 h-6" />
                    </div>
                    <h1 className="text-5xl md:text-6xl font-extrabold tracking-tight text-foreground">
                        FRC Strategy & Design
                    </h1>
                    <p className="text-xl text-muted-foreground max-w-2xl mx-auto">
                        The comprehensive guide to mastering the First Robotics Competition, from competition structure to advanced strategic design.
                    </p>
                </header>

                <div className="grid grid-cols-1 md:grid-cols-12 gap-8">
                    {/* Main Content */}
                    <div className="md:col-span-12 space-y-12">

                        {/* Competition Structure */}
                        <section className="bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                            <div className="flex items-center gap-3 mb-6">
                                <Trophy className="w-8 h-8 text-primary" />
                                <h2 className="text-3xl font-bold">Competition Structure</h2>
                            </div>
                            <div className="prose prose-lg dark:prose-invert max-w-none text-muted-foreground">
                                <p>
                                    The FRC season is a rigorous journey divided into distinct phases: <strong>Offseason</strong> (May-Dec) for training, <strong>Build Season</strong> (Jan-Feb), and <strong>Competition Season</strong> (Mar-Apr) culminating in Regionals and Champs.
                                </p>
                                <div className="grid md:grid-cols-2 gap-6 my-6 not-prose">
                                    <div className="bg-background p-6 rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                        <h3 className="text-xl font-semibold mb-2 text-foreground">Review Qualifications (Quals)</h3>
                                        <p className="text-muted-foreground">Teams are randomly paired. The goal is to seed first by earning <strong>Ranking Points (RPs)</strong>.</p>
                                        <ul className="mt-4 space-y-2 text-sm text-muted-foreground">
                                            <li className="flex items-center gap-2"><div className="w-1.5 h-1.5 rounded-full bg-green-500"></div>Win: 2 RP</li>
                                            <li className="flex items-center gap-2"><div className="w-1.5 h-1.5 rounded-full bg-yellow-500"></div>Tie: 1 RP</li>
                                            <li className="flex items-center gap-2"><div className="w-1.5 h-1.5 rounded-full bg-blue-500"></div>Bonus: +2 RP possible</li>
                                        </ul>
                                    </div>
                                    <div className="bg-background p-6 rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                        <h3 className="text-xl font-semibold mb-2 text-foreground">Playoffs (Elims)</h3>
                                        <p className="text-muted-foreground">Double elimination bracket. Alliances are formed via a serpentine draft by the top 8 seeds.</p>
                                        <div className="mt-4 text-sm font-medium text-muted-foreground/80">Prioritizes purely winning matches over bonus objectives.</div>
                                    </div>
                                </div>
                            </div>
                        </section>

                        {/* Strategic Design */}
                        <section className="bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                            <div className="flex items-center gap-3 mb-6">
                                <Cpu className="w-8 h-8 text-primary" />
                                <h2 className="text-3xl font-bold">Strategic Design</h2>
                            </div>
                            <div className="prose prose-lg dark:prose-invert max-w-none text-muted-foreground">
                                <p>
                                    Effective robot design starts with strategy. The golden rules of FRC engineering are:
                                </p>
                                <ul className="list-disc pl-5 space-y-2">
                                    <li><strong>KISS (Keep It Simple, Silly):</strong> Simple equals robust. Function over form.</li>
                                    <li><strong>Steal from the best, invent the rest:</strong> Analyze top teams and game history.</li>
                                    <li><strong>Fail Faster:</strong> Iterate constantly. A robot "finished" on Day 29 allows for critical driver practice.</li>
                                </ul>

                                <h3 className="text-xl font-bold mt-8 mb-4 text-foreground">Mechanisms & Drivetrains</h3>
                                <div className="grid md:grid-cols-3 gap-4 not-prose mb-8">
                                    <div className="p-4 border border-border bg-background rounded-xl hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                        <div className="font-bold mb-1 text-foreground">Tank / West Coast</div>
                                        <div className="text-sm text-muted-foreground">Great pushing power and traction. Simple to build and code.</div>
                                    </div>
                                    <div className="p-4 border border-border bg-background rounded-xl hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                        <div className="font-bold mb-1 text-foreground">Mecanum</div>
                                        <div className="text-sm text-muted-foreground">Omnidirectional movement but low traction. Vulnerable to defense.</div>
                                    </div>
                                    <div className="p-4 border border-border bg-background rounded-xl hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                        <div className="font-bold mb-1 text-foreground">Swerve</div>
                                        <div className="text-sm text-muted-foreground">Top tier maneuverability and traction. Complex code and high cost.</div>
                                    </div>
                                </div>
                                <p>
                                    <strong>Game Object Processing</strong> typically follows the cycle: Acquisition &rarr; Manipulation &rarr; Storage &rarr; Elevation &rarr; Positioning &rarr; Release.
                                </p>
                                <div className="bg-primary/5 p-4 rounded-lg text-foreground font-medium mt-4 border border-primary/20 hover:bg-primary/10 transition-colors">
                                    <div className="flex items-center gap-2 mb-1">
                                        <Lightbulb className="w-4 h-4 text-primary" />
                                        <span className="font-semibold">Pro Tip</span>
                                    </div>
                                    Optimize your "Acquisition Zone" with rolly-grabbers and continuous intakes. "Touch it, own it!"
                                </div>
                            </div>
                        </section>

                        {/* Data & Calculations */}
                        <section className="bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                            <div className="flex items-center gap-3 mb-6">
                                <Database className="w-8 h-8 text-primary" />
                                <h2 className="text-3xl font-bold">Data & Analytics</h2>
                            </div>
                            <div className="grid md:grid-cols-2 gap-8 prose prose-lg dark:prose-invert max-w-none text-muted-foreground">
                                <div>
                                    <h3 className="mt-0 text-foreground">Scouting Types</h3>
                                    <ul className="space-y-1">
                                        <li><strong>Objective:</strong> Quantitative data (Points scored, missed shots).</li>
                                        <li><strong>Subjective:</strong> Qualitative data (Driver awareness, speed, defense).</li>
                                        <li><strong>Pit:</strong> Technical specs (Motor types, drivetrain, weight).</li>
                                    </ul>
                                </div>
                                <div>
                                    <h3 className="mt-0 text-foreground">Key Metrics</h3>
                                    <ul className="space-y-1">
                                        <li><strong>EPA:</strong> Expected Points Added (Predicted contribution).</li>
                                        <li><strong>OPR:</strong> Offensive Power Rating.</li>
                                        <li><strong>DPR:</strong> Defensive Power Rating.</li>
                                        <li><strong>CCWM:</strong> Calculated Contribution to Win Margin.</li>
                                    </ul>
                                </div>
                            </div>
                        </section>

                        <div className="grid md:grid-cols-2 gap-8">
                            {/* Defense */}
                            <section className="bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                                <div className="flex items-center gap-3 mb-6">
                                    <Shield className="w-8 h-8 text-primary" />
                                    <h2 className="text-2xl font-bold">Defense</h2>
                                </div>
                                <div className="prose prose-neutral dark:prose-invert text-muted-foreground">
                                    <p>
                                        Defense is a critical match strategy, often used by "lower tier" robots to disrupt powerful alliances.
                                    </p>
                                    <strong className="block mb-2 text-foreground">Effective Tactics:</strong>
                                    <ul className="grid grid-cols-1 gap-2">
                                        <li className="bg-background p-2 rounded-md border border-border hover:border-primary/40 transition-colors">Cutting off field choke points</li>
                                        <li className="bg-background p-2 rounded-md border border-border hover:border-primary/40 transition-colors">Slowing opponent cycles</li>
                                        <li className="bg-background p-2 rounded-md border border-border hover:border-primary/40 transition-colors">Blocking shots or bumping</li>
                                        <li className="bg-background p-2 rounded-md border border-border hover:border-primary/40 transition-colors">Hoarding game pieces</li>
                                    </ul>
                                </div>
                            </section>

                            {/* Resources */}
                            <section className="bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                                <div className="flex items-center gap-3 mb-6">
                                    <Globe className="w-8 h-8 text-primary" />
                                    <h2 className="text-2xl font-bold">Resources</h2>
                                </div>
                                <div className="space-y-4">
                                    <a href="https://www.chiefdelphi.com" target="_blank" rel="noopener noreferrer" className="block group p-4 rounded-xl border border-border hover:border-primary transition-all hover:scale-[1.02] bg-background">
                                        <div className="font-bold text-lg group-hover:text-primary transition-colors text-foreground">Chief Delphi</div>
                                        <div className="text-sm text-muted-foreground">The premier online forum for FRC discussion and community help.</div>
                                    </a>
                                    <a href="https://www.thebluealliance.com" target="_blank" rel="noopener noreferrer" className="block group p-4 rounded-xl border border-border hover:border-primary transition-all hover:scale-[1.02] bg-background">
                                        <div className="font-bold text-lg group-hover:text-primary transition-colors text-foreground">The Blue Alliance</div>
                                        <div className="text-sm text-muted-foreground">Comprehensive match results, event data, and video archives.</div>
                                    </a>
                                    <a href="https://www.statbotics.io" target="_blank" rel="noopener noreferrer" className="block group p-4 rounded-xl border border-border hover:border-primary transition-all hover:scale-[1.02] bg-background">
                                        <div className="font-bold text-lg group-hover:text-primary transition-colors text-foreground">Statbotics</div>
                                        <div className="text-sm text-muted-foreground">Advanced analytics and EPA predictions for teams and matches.</div>
                                    </a>
                                </div>
                            </section>
                        </div>
                    </div>
                </div>
            </main>
        </div>
    );
}