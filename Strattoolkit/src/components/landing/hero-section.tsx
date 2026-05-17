"use client";

import { motion, useScroll, useTransform } from "framer-motion";
import { ThreeDButton } from "@/components/ThreeDButton";

export default function HeroSection() {
    const { scrollYProgress } = useScroll();

    // Parallax effect for hero content
    const y = useTransform(scrollYProgress, [0, 1], [0, 300]);
    const opacity = useTransform(scrollYProgress, [0, 0.5], [1, 0]);
    const scale = useTransform(scrollYProgress, [0, 0.5], [1, 0.8]);

    return (
        <section className="flex-1 flex flex-col items-center justify-center text-center px-4 py-32 space-y-12 relative z-10 min-h-screen">
            <motion.div
                className="space-y-6 max-w-5xl flex flex-col items-center"
                style={{ y, opacity, scale }}
            >
                <motion.div
                    initial={{ opacity: 0, y: 50 }}
                    animate={{ opacity: 1, y: 0 }}
                    transition={{ duration: 0.8, ease: "easeOut" }}
                >
                    <h1 className="text-7xl md:text-9xl font-black tracking-tighter text-foreground mb-4 drop-shadow-2xl">
                        OPTIX<br className="md:hidden" /> TOOLKIT
                    </h1>
                    <p className="text-xl md:text-2xl text-muted-foreground max-w-2xl mx-auto font-light tracking-wide">
                        Streamlining FRC Operations for Team 3749.
                    </p>
                </motion.div>
            </motion.div>

            <motion.div
                className="flex flex-col sm:flex-row gap-6 w-full sm:w-auto items-center"
                initial={{ opacity: 0 }}
                animate={{ opacity: 1 }}
                transition={{ delay: 0.5, duration: 0.8 }}
                style={{ opacity }}
            >
                <ThreeDButton href="/outreach">Outreach</ThreeDButton>
                <ThreeDButton href="/scouting">Scouting</ThreeDButton>
            </motion.div>
        </section>
    );
}
