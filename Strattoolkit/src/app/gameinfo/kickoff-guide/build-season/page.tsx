import { NavbarServerConfig } from "@/components/NavbarServerConfig";
import { Wrench, Rocket, Target, Clock, AlertTriangle, ArrowLeft, ExternalLink } from "lucide-react";
import Link from "next/link";
import { cn } from "@/lib/utils";

export default function BuildSeasonPage() {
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
                        <Wrench className="w-6 h-6" />
                    </div>
                    <h1 className="text-5xl md:text-6xl font-extrabold tracking-tight text-foreground">
                        Build Season
                    </h1>
                    <p className="text-xl text-muted-foreground max-w-3xl">
                        Navigate the intense 6-week build period from kickoff to bag day. Time management and rapid iteration are everything.
                    </p>
                </header>

                {/* Overview */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <h2 className="text-3xl font-bold mb-6">Build Season Overview</h2>
                    <div className="prose prose-lg dark:prose-invert max-w-none text-muted-foreground">
                        <p className="text-lg">
                            Build season is approximately <strong>6 weeks</strong> of intense design, prototyping, building, and testing. It starts at Kickoff (early January) and ends when you ship your robot to your first competition.
                        </p>
                        <div className="bg-primary/5 p-6 rounded-2xl border border-primary/20 my-6 hover:shadow-sm transition-shadow">
                            <div className="flex items-center gap-2 mb-2">
                                <Clock className="w-5 h-5 text-primary" />
                                <p className="text-xl font-bold m-0 text-foreground">The Golden Timeline</p>
                            </div>
                            <p className="mb-0 text-muted-foreground">
                                <strong>Day 29:</strong> Robot should be "finished" (fully functional, all mechanisms working). This leaves ~2 weeks for driver practice, refinement, and preparing for competition. Remember: <strong>good drivers beat good robots</strong>.
                            </p>
                        </div>
                        <div className="bg-accent/50 p-5 rounded-xl border-l-4 border-primary hover:bg-accent transition-colors">
                            <p className="font-semibold text-foreground mb-1">Embrace Setbacks</p>
                            <p className="text-muted-foreground mb-0">
                                You'll <strong>always</strong> encounter delays and setbacks—that's normal and expected. Plan for them, work through them, ask for help, and communicate constantly with your team.
                            </p>
                        </div>
                    </div>
                </section>

                {/* Kickoff Weekend */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <div className="flex items-center gap-3 mb-6">
                        <Rocket className="w-8 h-8 text-primary" />
                        <h2 className="text-3xl font-bold">Kickoff Weekend</h2>
                    </div>
                    <div className="prose prose-lg dark:prose-invert max-w-none text-muted-foreground">
                        <p>
                            Kickoff is a weekend dedicated to <strong>brainstorming</strong>, <strong>game analysis</strong>, and <strong>strategic planning</strong>. This is where you set the direction for the entire season.
                        </p>

                        <h3 className="text-2xl font-bold mt-8 mb-4 text-foreground">The "Whats" — Game Analysis</h3>
                        <p>Before you design anything, understand the game inside and out:</p>
                        <ul className="space-y-2">
                            <li><strong>What are the ways to score?</strong> List every scoring opportunity (low goal, high goal, autonomous bonus, etc.)</li>
                            <li><strong>What is each task worth?</strong> Calculate points per task and Ranking Points (RPs) for bonus objectives</li>
                            <li><strong>Difficulty of each task?</strong> Assess both in-game difficulty (cycle time, defense vulnerability) and build difficulty (time, complexity, reliability)</li>
                        </ul>
                        <div className="bg-primary/5 p-4 rounded-xl border-l-4 border-primary my-6 hover:bg-primary/10 transition-colors">
                            <div className="flex items-center gap-2 mb-1">
                                <Target className="w-4 h-4 text-primary" />
                                <p className="font-semibold text-foreground m-0">Strategic Focus</p>
                            </div>
                            <p className="text-muted-foreground mb-0">
                                Just because another team is doing something doesn't mean you should. <strong>Specialization is often necessary.</strong> Pick 2-3 high-value tasks and execute them flawlessly rather than attempting everything poorly.
                            </p>
                        </div>

                        <h3 className="text-2xl font-bold mt-8 mb-4 text-foreground">The "Hows" — Design Strategy</h3>
                        <p>For each task you choose to pursue, answer these questions:</p>
                        <ul className="space-y-2">
                            <li><strong>How will the robot carry out this function?</strong> Sketch mechanism concepts</li>
                            <li><strong>Do we have experience with this design?</strong> Leverage past knowledge or research proven solutions</li>
                            <li><strong>Passive vs. Active?</strong> Passive mechanisms (gravity-fed, spring-loaded) are simpler than active (motor-driven)</li>
                            <li><strong>Game piece processing:</strong> Map out Acquisition → Manipulation → Storage → Elevation → Positioning → Release</li>
                        </ul>

                        <h3 className="text-2xl font-bold mt-8 mb-4 text-foreground">Key Kickoff Decisions</h3>
                        <div className="grid md:grid-cols-3 gap-4 not-prose my-6">
                            <div className="p-5 bg-background rounded-xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                <h4 className="font-bold text-lg mb-2 text-foreground">Drivetrain</h4>
                                <p className="text-sm text-muted-foreground">
                                    Tank, Mecanum, or Swerve? Must be decided by <strong>Day 3</strong> to stay on schedule.
                                </p>
                            </div>
                            <div className="p-5 bg-background rounded-xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                <h4 className="font-bold text-lg mb-2 text-foreground">Strategic Capabilities</h4>
                                <p className="text-sm text-muted-foreground">
                                    Which 2-3 tasks will you specialize in? Low goal? High goal? Defense?
                                </p>
                            </div>
                            <div className="p-5 bg-background rounded-xl border border-border hover:border-primary/50 transition-all hover:scale-[1.02] hover:shadow-sm">
                                <h4 className="font-bold text-lg mb-2 text-foreground">Prototyping Groups</h4>
                                <p className="text-sm text-muted-foreground">
                                    Divide into teams to prototype different mechanisms in parallel.
                                </p>
                            </div>
                        </div>

                        <h3 className="text-2xl font-bold mt-8 mb-4 text-foreground">Hand Drawings & Prototyping</h3>
                        <p>
                            Create <strong>hand drawings</strong> of potential designs showing basic mechanism ideas <strong>with correct scale</strong>. These don't need to be CAD—simple sketches help communicate ideas quickly.
                        </p>
                        <p>
                            Start prototyping immediately. Build quick-and-dirty versions of mechanisms to test feasibility. Use cardboard, wood, or spare parts—speed matters more than polish at this stage.
                        </p>
                    </div>
                </section>

                {/* Rules Test */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <div className="flex items-center gap-3 mb-6">
                        <Target className="w-8 h-8 text-primary" />
                        <h2 className="text-3xl font-bold">Know the Game Manual</h2>
                    </div>
                    <div className="prose prose-lg dark:prose-invert max-w-none text-muted-foreground">
                        <p>
                            Every team member should take the <strong>Rules Test</strong> and thoroughly understand the game manual. Knowing the rules prevents costly mistakes and reveals strategic opportunities.
                        </p>
                        <ul className="space-y-2">
                            <li>Understand robot size constraints (starting configuration, expansion limits)</li>
                            <li>Know weight limits and what counts toward them</li>
                            <li>Learn penalty conditions (what actions result in fouls or tech fouls)</li>
                            <li>Identify bonus objectives for Ranking Points</li>
                            <li>Understand autonomous period rules and bonuses</li>
                        </ul>
                        <div className="bg-accent/50 p-4 rounded-xl border-l-4 border-primary mt-4 hover:bg-accent transition-colors">
                            <p className="font-semibold text-foreground mb-1">Pro Tip</p>
                            <p className="text-muted-foreground mb-0">
                                Read the Q&A forum on the FIRST website. Teams ask clarifying questions about rules, and official answers can reveal strategic insights or prevent design mistakes.
                            </p>
                        </div>
                    </div>
                </section>

                {/* Build Timeline */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <div className="flex items-center gap-3 mb-6">
                        <Clock className="w-8 h-8 text-primary" />
                        <h2 className="text-3xl font-bold">Critical Build Timeline</h2>
                    </div>
                    <div className="space-y-6">
                        {[
                            {
                                day: "Day 0-3",
                                title: "Kickoff & Drivetrain Decision",
                                description: "Game analysis, strategic planning, and drivetrain selection. Start prototyping immediately.",
                            },
                            {
                                day: "Day 3-14",
                                title: "Prototyping Phase",
                                description: "Build and test rough prototypes of all major mechanisms. Fail fast, iterate rapidly. Finalize mechanism designs by Day 14.",
                            },
                            {
                                day: "Day 14-22",
                                title: "CAD & Fabrication",
                                description: "Finalize CAD models and begin fabricating final parts. Order any remaining components. Start assembling drivetrain.",
                            },
                            {
                                day: "Day 22-28",
                                title: "Mechanism Integration",
                                description: "Assemble all mechanisms onto the robot. Wire electronics, install pneumatics, write initial code.",
                            },
                            {
                                day: "Day 29-42",
                                title: "Testing & Driver Practice",
                                description: "Robot is 'finished'—now refine, debug, and practice. This is the most critical period for success.",
                            }
                        ].map((phase, index) => (
                            <div key={index} className="p-6 bg-background rounded-2xl border border-border hover:border-primary/50 transition-all hover:scale-[1.01]">
                                <div className="flex items-center gap-3 mb-3">
                                    <div className="px-3 py-1 rounded-full bg-primary/10 text-primary text-sm font-bold">
                                        {phase.day}
                                    </div>
                                    <h3 className="text-xl font-bold">{phase.title}</h3>
                                </div>
                                <p className="text-muted-foreground">{phase.description}</p>
                            </div>
                        ))}
                    </div>

                    <div className="bg-destructive/5 p-6 rounded-2xl mt-8 border border-destructive/20 hover:bg-destructive/10 transition-colors">
                        <div className="flex items-center gap-2 mb-2">
                            <AlertTriangle className="w-5 h-5 text-destructive" />
                            <p className="text-xl font-bold text-destructive m-0">Critical Deadline: Day 29</p>
                        </div>
                        <p className="mb-0 text-muted-foreground">
                            If you're still building major mechanisms after Day 29, you're behind. Prioritize getting a functional robot early over adding extra features late.
                        </p>
                    </div>
                </section>

                {/* Communication & Documentation */}
                <section className="mb-12 bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <div className="flex items-center gap-3 mb-6">
                        <ExternalLink className="w-8 h-8 text-primary" />
                        <h2 className="text-3xl font-bold">Communication & Documentation</h2>
                    </div>
                    <div className="prose prose-lg dark:prose-invert max-w-none text-muted-foreground">
                        <p>
                            Build season is chaotic. Effective communication prevents duplicate work, missed deadlines, and confusion.
                        </p>
                        <ul className="space-y-2">
                            <li><strong>Update your Project Management Board</strong> (Trello, Notion, GitHub Projects) daily</li>
                            <li><strong>Document progress on Discord/Slack</strong>—share photos, videos, and status updates</li>
                            <li><strong>Hold daily standups</strong>—quick 5-10 minute meetings to sync on progress and blockers</li>
                            <li><strong>Ask for help early</strong>—don't wait until you're stuck for days</li>
                            <li><strong>Take photos and videos</strong> of your build process for the Chairman's Award and future reference</li>
                        </ul>
                        <div className="bg-accent/50 p-4 rounded-xl border-l-4 border-primary mt-4 hover:bg-accent transition-colors">
                            <p className="font-semibold text-foreground mb-1">Team Culture</p>
                            <p className="text-muted-foreground mb-0">
                                Build season is stressful. Support each other, celebrate small wins, and maintain a positive team culture. Burnout helps no one.
                            </p>
                        </div>
                    </div>
                </section>

                {/* Continue Learning */}
                <section className="bg-card rounded-3xl p-8 shadow-sm border border-border hover:shadow-md transition-all duration-300">
                    <h2 className="text-2xl font-bold mb-4">Continue Learning</h2>
                    <div className="grid md:grid-cols-2 gap-4">
                        <Link
                            href="/gameinfo/kickoff-guide/competition-season"
                            className="group p-4 rounded-xl border border-border hover:border-primary transition-all hover:shadow-md bg-background"
                        >
                            <div className="flex items-center justify-between mb-2">
                                <span className="font-bold text-lg group-hover:text-primary transition-colors">Competition Season →</span>
                                <ExternalLink className="w-5 h-5 opacity-50 group-hover:opacity-100 transition-opacity" />
                            </div>
                            <p className="text-sm text-muted-foreground">
                                Prepare for quals, playoffs, and alliance selection.
                            </p>
                        </Link>
                        <Link
                            href="/gameinfo/kickoff-guide/scouting-data"
                            className="group p-4 rounded-xl border border-border hover:border-primary transition-all hover:shadow-md bg-background"
                        >
                            <div className="flex items-center justify-between mb-2">
                                <span className="font-bold text-lg group-hover:text-primary transition-colors">Scouting & Data →</span>
                                <ExternalLink className="w-5 h-5 opacity-50 group-hover:opacity-100 transition-opacity" />
                            </div>
                            <p className="text-sm text-muted-foreground">
                                Learn how to collect and analyze data.
                            </p>
                        </Link>
                    </div>
                </section>
            </main>
        </div>
    );
}