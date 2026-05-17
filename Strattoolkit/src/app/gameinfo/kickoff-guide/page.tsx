import { NavbarServerConfig } from "@/components/NavbarServerConfig";
import { BookOpen, Wrench, Trophy, Cpu, Target, Database, ArrowRight, ArrowLeft } from "lucide-react";
import Link from "next/link";
import { cn } from "@/lib/utils";

export default function KickoffGuidePage() {
    return (
        <div className="min-h-screen bg-background text-foreground">
            <NavbarServerConfig />

            <main className="container mx-auto px-4 py-12 max-w-6xl">
                <Link
                    href="/gameinfo"
                    className="inline-flex items-center gap-2 text-sm text-muted-foreground hover:text-foreground mb-8 transition-colors"
                >
                    <ArrowLeft className="w-4 h-4" />
                    Back to Game Info
                </Link>

                <div className="text-center mb-16 animate-in fade-in slide-in-from-bottom-4 duration-700">
                    <div className="inline-flex items-center justify-center p-3 rounded-full bg-primary/10 text-primary mb-4">
                        <BookOpen className="w-8 h-8" />
                    </div>
                    <h1 className="text-5xl md:text-6xl font-extrabold tracking-tight text-foreground mb-6">
                        Kickoff Guide
                    </h1>
                    <p className="text-xl text-muted-foreground max-w-2xl mx-auto">
                        Your comprehensive roadmap to a successful FRC season. From the moment the game is revealed to the final buzzer.
                    </p>
                </div>

                <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
                    {/* Strategy Overview */}
                    <Link href="/gameinfo/kickoff-guide/frc-strategy-overview" className="group relative overflow-hidden rounded-3xl bg-card border border-border p-6 hover:shadow-lg hover:-translate-y-1 transition-all duration-300 hover:border-blue-500/50">
                        <div className="absolute top-0 right-0 p-4 opacity-5 group-hover:opacity-10 transition-opacity">
                            <BookOpen className="w-24 h-24 text-blue-500" />
                        </div>
                        <div className="relative z-10">
                            <div className="w-12 h-12 rounded-xl bg-blue-500/10 text-blue-600 flex items-center justify-center mb-4 transition-colors group-hover:bg-blue-500 group-hover:text-white">
                                <BookOpen className="w-6 h-6" />
                            </div>
                            <h2 className="text-2xl font-bold mb-2 group-hover:text-blue-500 transition-colors">Strategy Overview</h2>
                            <p className="text-muted-foreground mb-4">
                                Master the basics of FRC structure, game analysis, and scoring. Start here.
                            </p>
                            <div className="flex items-center text-sm font-semibold text-blue-500">
                                Read Guide <ArrowRight className="w-4 h-4 ml-1 group-hover:translate-x-1 transition-transform" />
                            </div>
                        </div>
                    </Link>

                    {/* Build Season */}
                    <Link href="/gameinfo/kickoff-guide/build-season" className="group relative overflow-hidden rounded-3xl bg-card border border-border p-6 hover:shadow-lg hover:-translate-y-1 transition-all duration-300 hover:border-emerald-500/50">
                        <div className="absolute top-0 right-0 p-4 opacity-5 group-hover:opacity-10 transition-opacity">
                            <Wrench className="w-24 h-24 text-emerald-500" />
                        </div>
                        <div className="relative z-10">
                            <div className="w-12 h-12 rounded-xl bg-emerald-500/10 text-emerald-600 flex items-center justify-center mb-4 transition-colors group-hover:bg-emerald-500 group-hover:text-white">
                                <Wrench className="w-6 h-6" />
                            </div>
                            <h2 className="text-2xl font-bold mb-2 group-hover:text-emerald-500 transition-colors">Build Season</h2>
                            <p className="text-muted-foreground mb-4">
                                Survive the 6-week build. Timeline management, prototyping, and fabrication.
                            </p>
                            <div className="flex items-center text-sm font-semibold text-emerald-500">
                                Read Guide <ArrowRight className="w-4 h-4 ml-1 group-hover:translate-x-1 transition-transform" />
                            </div>
                        </div>
                    </Link>

                    {/* Strategic Design */}
                    <Link href="/gameinfo/kickoff-guide/strategic-design" className="group relative overflow-hidden rounded-3xl bg-card border border-border p-6 hover:shadow-lg hover:-translate-y-1 transition-all duration-300 hover:border-purple-500/50">
                        <div className="absolute top-0 right-0 p-4 opacity-5 group-hover:opacity-10 transition-opacity">
                            <Target className="w-24 h-24 text-purple-500" />
                        </div>
                        <div className="relative z-10">
                            <div className="w-12 h-12 rounded-xl bg-purple-500/10 text-purple-600 flex items-center justify-center mb-4 transition-colors group-hover:bg-purple-500 group-hover:text-white">
                                <Target className="w-6 h-6" />
                            </div>
                            <h2 className="text-2xl font-bold mb-2 group-hover:text-purple-500 transition-colors">Strategic Design</h2>
                            <p className="text-muted-foreground mb-4">
                                The "Golden Rules" of robot design. KISS, MoSCoW method, and priority lists.
                            </p>
                            <div className="flex items-center text-sm font-semibold text-purple-500">
                                Read Guide <ArrowRight className="w-4 h-4 ml-1 group-hover:translate-x-1 transition-transform" />
                            </div>
                        </div>
                    </Link>

                    {/* Mechanism Design */}
                    <Link href="/gameinfo/kickoff-guide/mechanism-design" className="group relative overflow-hidden rounded-3xl bg-card border border-border p-6 hover:shadow-lg hover:-translate-y-1 transition-all duration-300 hover:border-orange-500/50">
                        <div className="absolute top-0 right-0 p-4 opacity-5 group-hover:opacity-10 transition-opacity">
                            <Cpu className="w-24 h-24 text-orange-500" />
                        </div>
                        <div className="relative z-10">
                            <div className="w-12 h-12 rounded-xl bg-orange-500/10 text-orange-600 flex items-center justify-center mb-4 transition-colors group-hover:bg-orange-500 group-hover:text-white">
                                <Cpu className="w-6 h-6" />
                            </div>
                            <h2 className="text-2xl font-bold mb-2 group-hover:text-orange-500 transition-colors">Mechanism Design</h2>
                            <p className="text-muted-foreground mb-4">
                                Deep dive into drivetrains, intakes, shooters, and climbers.
                            </p>
                            <div className="flex items-center text-sm font-semibold text-orange-500">
                                Read Guide <ArrowRight className="w-4 h-4 ml-1 group-hover:translate-x-1 transition-transform" />
                            </div>
                        </div>
                    </Link>

                    {/* Scouting & Data */}
                    <Link href="/gameinfo/kickoff-guide/scouting-data" className="group relative overflow-hidden rounded-3xl bg-card border border-border p-6 hover:shadow-lg hover:-translate-y-1 transition-all duration-300 hover:border-cyan-500/50">
                        <div className="absolute top-0 right-0 p-4 opacity-5 group-hover:opacity-10 transition-opacity">
                            <Database className="w-24 h-24 text-cyan-500" />
                        </div>
                        <div className="relative z-10">
                            <div className="w-12 h-12 rounded-xl bg-cyan-500/10 text-cyan-600 flex items-center justify-center mb-4 transition-colors group-hover:bg-cyan-500 group-hover:text-white">
                                <Database className="w-6 h-6" />
                            </div>
                            <h2 className="text-2xl font-bold mb-2 group-hover:text-cyan-500 transition-colors">Scouting & Data</h2>
                            <p className="text-muted-foreground mb-4">
                                How to collect and use data. Objective vs. Subjective scouting and metrics.
                            </p>
                            <div className="flex items-center text-sm font-semibold text-cyan-500">
                                Read Guide <ArrowRight className="w-4 h-4 ml-1 group-hover:translate-x-1 transition-transform" />
                            </div>
                        </div>
                    </Link>

                    {/* Competition Season */}
                    <Link href="/gameinfo/kickoff-guide/competition-season" className="group relative overflow-hidden rounded-3xl bg-card border border-border p-6 hover:shadow-lg hover:-translate-y-1 transition-all duration-300 hover:border-yellow-500/50">
                        <div className="absolute top-0 right-0 p-4 opacity-5 group-hover:opacity-10 transition-opacity">
                            <Trophy className="w-24 h-24 text-yellow-500" />
                        </div>
                        <div className="relative z-10">
                            <div className="w-12 h-12 rounded-xl bg-yellow-500/10 text-yellow-600 flex items-center justify-center mb-4 transition-colors group-hover:bg-yellow-500 group-hover:text-white">
                                <Trophy className="w-6 h-6" />
                            </div>
                            <h2 className="text-2xl font-bold mb-2 group-hover:text-yellow-500 transition-colors">Competition Season</h2>
                            <p className="text-muted-foreground mb-4">
                                Executing at events. Match strategy, alliance selection, and continuous improvement.
                            </p>
                            <div className="flex items-center text-sm font-semibold text-yellow-500">
                                Read Guide <ArrowRight className="w-4 h-4 ml-1 group-hover:translate-x-1 transition-transform" />
                            </div>
                        </div>
                    </Link>
                </div>
            </main>
        </div>
    );
}
