"use client";

import { motion, useScroll, useTransform } from "framer-motion";
import { ArrowRight, Trophy, Zap, Github, BarChart3, Users } from "lucide-react";
import Link from "next/link";
import { useRef } from "react";

const features = [
    {
        title: "BUILT FOR EXCELLENCE",
        description: "Every pixel, every line of code is crafted for maximum performance. We don't settle for 'good enough'. Designed to withstand the rigors of competition season.",
        icon: Trophy,
        color: "text-amber-500",
    },
    {
        title: "OPEN SOURCE CORE",
        description: "Powered by the community. Fully transparent, fully customizable. Review our code, contribute PRs, and make it your own.",
        icon: Github,
        color: "text-white",
        link: "https://github.com/SlushEE0/otoolkit",
        linkText: "View on GitHub",
    },
    {
        title: "LIGHTNING FAST",
        description: "Built on Next.js 14 with server-side rendering. Zero lag, instant data access. Because in a match, every millisecond counts.",
        icon: Zap,
        color: "text-yellow-400",
    },
    {
        title: "DATA DRIVEN STRATEGY",
        description: "Real-time scouting analytics, match predictions, and alliance selection tools. Turn raw data into championship-winning decisions.",
        icon: BarChart3,
        color: "text-blue-400",
    },
    {
        title: "TEAM COLLABORATION",
        description: "Seamless coordination between drive team, pit crew, and strategy leads. Everyone stays in sync, every match.",
        icon: Users,
        color: "text-green-400",
    },
];

function FeatureCard({ feature, index }: { feature: typeof features[0], index: number }) {
    const ref = useRef<HTMLDivElement>(null);
    const { scrollYProgress } = useScroll({
        target: ref,
        offset: ["start end", "end start"]
    });

    // Different animation patterns based on index
    const xLeft = useTransform(scrollYProgress, [0, 0.5, 1], [-200, 0, 200]);
    const xRight = useTransform(scrollYProgress, [0, 0.5, 1], [200, 0, -200]);
    const yDiagonal = useTransform(scrollYProgress, [0, 0.5, 1], [150, 0, -150]);
    const rotate = useTransform(scrollYProgress, [0, 0.5, 1], [-15, 0, 15]);
    const opacity = useTransform(scrollYProgress, [0, 0.3, 0.7, 1], [0, 1, 1, 0]);
    const scale = useTransform(scrollYProgress, [0, 0.5, 1], [0.8, 1, 0.8]);

    // Assign different animation styles based on index
    const getAnimationStyle = () => {
        const pattern = index % 4;
        switch (pattern) {
            case 0: // Slide from left
                return { x: xLeft, opacity };
            case 1: // Slide from right
                return { x: xRight, opacity };
            case 2: // Diagonal
                return { x: xLeft, opacity };
            case 3: // Rotate & scale
                return { scale, opacity };
            default:
                return { opacity };
        }
    };

    return (
        <motion.div
            ref={ref}
            style={getAnimationStyle()}
            className={`flex flex-col md:flex-row items-start gap-8 md:gap-16 ${index % 2 === 1 ? "md:flex-row-reverse" : ""}`}
        >
            <div className="flex-1 space-y-6">
                <div className="flex items-center gap-4 mb-4">
                    <feature.icon className={`w-12 h-12 ${feature.color}`} />
                    <div className={`h-[2px] w-24 ${feature.color.replace("text-", "bg-")}`} />
                </div>
                <h2 className="text-5xl md:text-7xl font-black tracking-tighter text-foreground uppercase leading-[0.9]">
                    {feature.title}
                </h2>
                <p className="text-xl md:text-2xl text-muted-foreground font-light max-w-xl leading-relaxed">
                    {feature.description}
                </p>
                {feature.link && (
                    <Link
                        href={feature.link}
                        target="_blank"
                        className="inline-flex items-center gap-2 text-lg font-bold text-foreground hover:text-primary transition-colors group"
                    >
                        {feature.linkText} <ArrowRight className="w-5 h-5 group-hover:translate-x-1 transition-transform" />
                    </Link>
                )}
            </div>

            <motion.div
                className="flex-1 w-full aspect-video bg-card/10 border border-white/10 rounded-3xl overflow-hidden relative group"
                whileHover={{ scale: 1.02, rotate: index % 2 === 0 ? 1 : -1 }}
                transition={{ duration: 0.3 }}
            >
                <div className="absolute inset-0 bg-gradient-to-br from-white/5 to-transparent opacity-50" />
                <div className="absolute inset-0 flex items-center justify-center">
                    <feature.icon className={`w-32 h-32 opacity-20 ${feature.color} group-hover:scale-110 transition-transform duration-700`} />
                </div>
            </motion.div>
        </motion.div>
    );
}

export default function FeaturesGrid() {
    return (
        <section className="py-32 px-4 relative z-10">
            <div className="max-w-7xl mx-auto space-y-32">
                {features.map((feature, index) => (
                    <FeatureCard key={index} feature={feature} index={index} />
                ))}
            </div>
        </section>
    );
}
