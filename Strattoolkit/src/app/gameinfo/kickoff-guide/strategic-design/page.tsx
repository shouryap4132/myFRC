import { NavbarServerConfig } from "@/components/NavbarServerConfig";
import { Compass, Brain, Target, ArrowRight, ArrowLeft, Timer, Hammer, ListChecks, PenTool, ExternalLink } from "lucide-react";
import Link from "next/link";
import { cn } from "@/lib/utils";

export default function StrategicDesignPage() {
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
                        <Compass className="w-6 h-6" />
                    </div>
                    <h1 className="text-5xl md:text-6xl font-extrabold tracking-tight text-foreground">
                        Strategic Design
                    </h1>
                    <p className="text-xl text-muted-foreground max-w-3xl">
                        Build the robot you need, not the robot you want. How to make smart, data-driven design choices that win matches.
                    </p>
                </header>

                {/* Golden Rules */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <div className="flex items-center gap-3 mb-6">
                        <Brain className="w-8 h-8 text-primary" />
                        <h2 className="text-3xl font-bold">The Golden Rules</h2>
                    </div>
                    <div className="grid md:grid-cols-2 gap-6">
                        <div className="p-6 bg-background rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.01] hover:shadow-sm">
                            <h3 className="text-xl font-bold mb-3 flex items-center gap-3 text-foreground">
                                <span className="flex items-center justify-center w-8 h-8 rounded-full bg-blue-100 text-blue-600 font-extrabold text-sm">1</span>
                                KISS
                            </h3>
                            <p className="text-muted-foreground">
                                <strong>Keep It Simple, Silly.</strong> Complexity is the enemy of reliability. A simple robot that works 100% of the time beats a complex robot that works 50% of the time.
                            </p>
                        </div>
                        <div className="p-6 bg-background rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.01] hover:shadow-sm">
                            <h3 className="text-xl font-bold mb-3 flex items-center gap-3 text-foreground">
                                <span className="flex items-center justify-center w-8 h-8 rounded-full bg-green-100 text-green-600 font-extrabold text-sm">2</span>
                                Steal from the Best
                            </h3>
                            <p className="text-muted-foreground">
                                <strong>Invent the Rest.</strong> Don't reinvent the wheel. If a top team has solved a problem (e.g., swerve modules, elevator rigging), use their solution. Focus your innovation where it counts.
                            </p>
                        </div>
                        <div className="p-6 bg-background rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.01] hover:shadow-sm">
                            <h3 className="text-xl font-bold mb-3 flex items-center gap-3 text-foreground">
                                <span className="flex items-center justify-center w-8 h-8 rounded-full bg-purple-100 text-purple-600 font-extrabold text-sm">3</span>
                                Fail Faster
                            </h3>
                            <p className="text-muted-foreground">
                                Prototype early and ugly. Find out what <em>doesn't</em> work in Week 1 so you don't find out in Week 6. Iterate rapidly.
                            </p>
                        </div>
                        <div className="p-6 bg-background rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.01] hover:shadow-sm">
                            <h3 className="text-xl font-bold mb-3 flex items-center gap-3 text-foreground">
                                <span className="flex items-center justify-center w-8 h-8 rounded-full bg-orange-100 text-orange-600 font-extrabold text-sm">4</span>
                                Driver Practice &gt; Features
                            </h3>
                            <p className="text-muted-foreground">
                                A simple robot with 20 hours of driver practice will destroy a complex robot with 0 hours of practice. Finish the robot early.
                            </p>
                        </div>
                    </div>
                </section>

                {/* MoSCoW Method */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <div className="flex items-center gap-3 mb-6">
                        <ListChecks className="w-8 h-8 text-primary" />
                        <h2 className="text-3xl font-bold">The MoSCoW Method</h2>
                    </div>
                    <div className="prose prose-lg dark:prose-invert max-w-none text-muted-foreground">
                        <p>
                            Use the MoSCoW method to prioritize features during Kickoff. Be ruthless—you cannot do everything.
                        </p>
                        <div className="space-y-4 my-6 not-prose">
                            <div className="flex flex-col sm:flex-row sm:items-center gap-4 p-5 bg-background rounded-xl border-l-4 border-l-green-500 border-y border-r border-border hover:bg-green-50/5 hover:border-l-green-600 transition-colors">
                                <div className="min-w-[120px] font-extrabold text-2xl text-green-600">MUST HAVE</div>
                                <div>
                                    <p className="font-bold text-foreground mb-1">Non-negotiable.</p>
                                    <p className="text-sm text-muted-foreground font-normal">Without these, the robot is useless. (e.g., Drivetrain, Bumpers, Scoring in Low Goal).</p>
                                </div>
                            </div>
                            <div className="flex flex-col sm:flex-row sm:items-center gap-4 p-5 bg-background rounded-xl border-l-4 border-l-blue-500 border-y border-r border-border hover:bg-blue-50/5 hover:border-l-blue-600 transition-colors">
                                <div className="min-w-[120px] font-extrabold text-2xl text-blue-600">SHOULD HAVE</div>
                                <div>
                                    <p className="font-bold text-foreground mb-1">Important but not vital.</p>
                                    <p className="text-sm text-muted-foreground font-normal">If these are left out, it's painful but the robot still works. (e.g., Scoring in High Goal, Auto Balance).</p>
                                </div>
                            </div>
                            <div className="flex flex-col sm:flex-row sm:items-center gap-4 p-5 bg-background rounded-xl border-l-4 border-l-yellow-500 border-y border-r border-border hover:bg-yellow-50/5 hover:border-l-yellow-600 transition-colors">
                                <div className="min-w-[120px] font-extrabold text-2xl text-yellow-600">COULD HAVE</div>
                                <div>
                                    <p className="font-bold text-foreground mb-1">Nice to have.</p>
                                    <p className="text-sm text-muted-foreground font-normal">Only if time/resources permit. bells and whistles. (e.g., Buddy Climb, Vision Targeting for everything).</p>
                                </div>
                            </div>
                            <div className="flex flex-col sm:flex-row sm:items-center gap-4 p-5 bg-background rounded-xl border-l-4 border-l-red-500 border-y border-r border-border hover:bg-red-50/5 hover:border-l-red-600 transition-colors">
                                <div className="min-w-[120px] font-extrabold text-2xl text-red-600">WON'T HAVE</div>
                                <div>
                                    <p className="font-bold text-foreground mb-1">Out of scope.</p>
                                    <p className="text-sm text-muted-foreground font-normal">Agreed explicitly NOT to build this time. Prevents scope creep. (e.g., Trap Scoring, Full-field shooting).</p>
                                </div>
                            </div>
                        </div>
                    </div>
                </section>

                {/* Priority List */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <div className="flex items-center gap-3 mb-6">
                        <Target className="w-8 h-8 text-primary" />
                        <h2 className="text-3xl font-bold">Making a Priority List</h2>
                    </div>
                    <div className="prose prose-lg dark:prose-invert max-w-none text-muted-foreground">
                        <p>
                            Don't just list "Shooter" and "Climber". List <strong>capabilities</strong> in order of importance to winning.
                        </p>
                        <div className="my-6 p-6 bg-background rounded-2xl border border-border not-prose hover:border-primary/50 transition-all hover:scale-[1.01] hover:shadow-sm">
                            <h3 className="font-bold text-lg mb-4 text-foreground">Example Priority List (2022 Rapid React)</h3>
                            <ol className="space-y-3 list-decimal list-inside text-sm text-muted-foreground">
                                <li className="pl-2"><span className="font-semibold text-foreground">Drive:</span> Move reliably over bumps.</li>
                                <li className="pl-2"><span className="font-semibold text-foreground">Intake:</span> Pick up balls from ground (Touch it, own it).</li>
                                <li className="pl-2"><span className="font-semibold text-foreground">Score Low:</span> Dump balls into lower hub (100% reliability).</li>
                                <li className="pl-2"><span className="font-semibold text-foreground">Climb Mid:</span> Hang on mid rung (guaranteed points).</li>
                                <li className="pl-2"><span className="font-semibold text-foreground">Score High:</span> Shoot into upper hub.</li>
                                <li className="pl-2"><span className="font-semibold text-foreground">Climb High/Traversal:</span> Swing to higher rungs.</li>
                            </ol>
                        </div>
                        <div className="bg-primary/5 p-4 rounded-xl border border-primary/20 text-foreground">
                            <p className="font-semibold mb-1">The Rule of Thumb</p>
                            <p className="text-muted-foreground mb-0">
                                If you have to choose between adding a new feature (Objective #5) and making Objective #1 more reliable, <strong>always choose reliability</strong>.
                            </p>
                        </div>
                    </div>
                </section>

                {/* Trade-offs */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <div className="flex items-center gap-3 mb-6">
                        <Timer className="w-8 h-8 text-primary" />
                        <h2 className="text-3xl font-bold">Trade-offs & Constraints</h2>
                    </div>
                    <div className="prose prose-lg dark:prose-invert max-w-none text-muted-foreground">
                        <p>
                            Every design choice has a cost. You are limited by:
                        </p>
                        <div className="grid md:grid-cols-3 gap-6 my-6 not-prose">
                            <div className="p-5 bg-background rounded-xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                <Hammer className="w-8 h-8 text-primary mb-3" />
                                <h3 className="font-bold text-lg mb-2 text-foreground">Weight</h3>
                                <p className="text-sm">
                                    ~125 lbs limit. Every mechanism adds weight, which slows down acceleration and increases battery drain.
                                </p>
                            </div>
                            <div className="p-5 bg-background rounded-xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                <Timer className="w-8 h-8 text-primary mb-3" />
                                <h3 className="font-bold text-lg mb-2 text-foreground">Time</h3>
                                <p className="text-sm">
                                    6 weeks seems like a lot. It isn't. Complex designs take longer to build, troubleshoot, and code.
                                </p>
                            </div>
                            <div className="p-5 bg-background rounded-xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                <PenTool className="w-8 h-8 text-primary mb-3" />
                                <h3 className="font-bold text-lg mb-2 text-foreground">Space</h3>
                                <p className="text-sm">
                                    Packaging is hard. Mechanisms interfere with each other. Keep meaningful space for electronics and wiring.
                                </p>
                            </div>
                        </div>
                    </div>
                </section>

                {/* Continue Learning */}
                <section className="bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <h2 className="text-2xl font-bold mb-4">Continue Learning</h2>
                    <div className="grid md:grid-cols-2 gap-4">
                        <Link
                            href="/gameinfo/kickoff-guide/mechanism-design"
                            className="group p-4 rounded-xl border border-border hover:border-primary transition-all hover:shadow-md bg-background"
                        >
                            <div className="flex items-center justify-between mb-2">
                                <span className="font-bold text-lg group-hover:text-primary transition-colors">Mechanism Design →</span>
                                <ExternalLink className="w-5 h-5 opacity-50 group-hover:opacity-100 transition-opacity" />
                            </div>
                            <p className="text-sm text-muted-foreground">
                                Dive into specific mechanisms like intakes, elevators, and shooters.
                            </p>
                        </Link>
                        <Link
                            href="/gameinfo/kickoff-guide/build-season"
                            className="group p-4 rounded-xl border border-border hover:border-primary transition-all hover:shadow-md bg-background"
                        >
                            <div className="flex items-center justify-between mb-2">
                                <span className="font-bold text-lg group-hover:text-primary transition-colors">Build Season Guide →</span>
                                <ExternalLink className="w-5 h-5 opacity-50 group-hover:opacity-100 transition-opacity" />
                            </div>
                            <p className="text-sm text-muted-foreground">
                                Manage your timeline and get it built.
                            </p>
                        </Link>
                    </div>
                </section>
            </main>
        </div>
    );
}