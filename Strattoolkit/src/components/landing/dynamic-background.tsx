"use client";

import { motion, useScroll, useTransform } from "framer-motion";
import { useRef, useEffect, useState } from "react";

export default function DynamicBackground() {
    const containerRef = useRef<HTMLDivElement>(null);
    const { scrollYProgress } = useScroll();
    const [mousePos, setMousePos] = useState({ x: 0, y: 0 });
    const [windowSize, setWindowSize] = useState({ width: 0, height: 0 });

    // Track mouse position (client-side only)
    useEffect(() => {
        setWindowSize({ width: window.innerWidth, height: window.innerHeight });

        const handleMouseMove = (e: MouseEvent) => {
            setMousePos({ x: e.clientX, y: e.clientY });
        };

        window.addEventListener("mousemove", handleMouseMove);
        return () => window.removeEventListener("mousemove", handleMouseMove);
    }, []);

    // Calculate cursor influence on waves
    const cursorXPercent = windowSize.width > 0 ? mousePos.x / windowSize.width : 0;
    const cursorYPercent = windowSize.height > 0 ? mousePos.y / windowSize.height : 0;

    // Shifting Gradient Colors based on scroll
    const gradientColor = useTransform(
        scrollYProgress,
        [0, 0.2, 0.5, 0.8, 1],
        [
            "linear-gradient(to bottom right, #000000, #1a1a1a)",
            "linear-gradient(to bottom right, #0f172a, #1e293b)",
            "linear-gradient(to bottom right, #1a2e05, #000000)",
            "linear-gradient(to bottom right, #2a0a2e, #000000)",
            "linear-gradient(to bottom right, #000000, #1a1a1a)"
        ]
    );

    return (
        <motion.div
            ref={containerRef}
            className="fixed inset-0 z-0 overflow-hidden pointer-events-none"
            style={{ background: gradientColor }}
        >
            {/* Topographic Map Lines - Constantly Animated */}
            <svg className="absolute w-full h-full" xmlns="http://www.w3.org/2000/svg" preserveAspectRatio="none">
                <defs>
                    <linearGradient id="topoGrad1" x1="0%" y1="0%" x2="100%" y2="100%">
                        <stop offset="0%" stopColor="rgba(100, 150, 255, 0.12)" />
                        <stop offset="100%" stopColor="rgba(100, 150, 255, 0.04)" />
                    </linearGradient>
                    <linearGradient id="topoGrad2" x1="0%" y1="100%" x2="100%" y2="0%">
                        <stop offset="0%" stopColor="rgba(150, 100, 255, 0.12)" />
                        <stop offset="100%" stopColor="rgba(150, 100, 255, 0.04)" />
                    </linearGradient>
                    <linearGradient id="topoGrad3" x1="50%" y1="0%" x2="50%" y2="100%">
                        <stop offset="0%" stopColor="rgba(100, 200, 150, 0.08)" />
                        <stop offset="100%" stopColor="rgba(100, 200, 150, 0.02)" />
                    </linearGradient>
                </defs>

                {/* Layer 1 - Fast chaotic waves */}
                <motion.path
                    d="M -500 200 Q 200 150 700 220 T 1400 180 T 2100 250 T 2800 200"
                    fill="none"
                    stroke="url(#topoGrad1)"
                    strokeWidth="1.5"
                    animate={{
                        d: [
                            "M -500 200 Q 200 150 700 220 T 1400 180 T 2100 250 T 2800 200",
                            "M -500 220 Q 200 100 700 240 T 1400 160 T 2100 270 T 2800 200",
                            "M -500 180 Q 200 180 700 200 T 1400 200 T 2100 230 T 2800 220",
                            "M -500 240 Q 200 120 700 260 T 1400 140 T 2100 280 T 2800 180",
                            "M -500 200 Q 200 150 700 220 T 1400 180 T 2100 250 T 2800 200",
                        ],
                    }}
                    transition={{
                        duration: 15,
                        repeat: Infinity,
                        ease: "easeInOut",
                    }}
                    style={{
                        filter: `drop-shadow(0 0 ${2 + (cursorYPercent > 0.2 ? 2 : 0)}px rgba(100, 150, 255, 0.2))`,
                    }}
                />

                {/* Layer 2 - Medium speed */}
                <motion.path
                    d="M -300 350 Q 300 320 800 380 T 1600 340 T 2400 360 T 3200 350"
                    fill="none"
                    stroke="url(#topoGrad2)"
                    strokeWidth="1.2"
                    animate={{
                        d: [
                            "M -300 350 Q 300 320 800 380 T 1600 340 T 2400 360 T 3200 350",
                            "M -300 330 Q 300 300 800 360 T 1600 320 T 2400 380 T 3200 330",
                            "M -300 370 Q 300 350 800 400 T 1600 360 T 2400 340 T 3200 370",
                            "M -300 320 Q 300 280 800 340 T 1600 300 T 2400 390 T 3200 360",
                            "M -300 350 Q 300 320 800 380 T 1600 340 T 2400 360 T 3200 350",
                        ],
                    }}
                    transition={{
                        duration: 20,
                        repeat: Infinity,
                        ease: "easeInOut",
                        delay: 0.5,
                    }}
                    style={{
                        filter: `drop-shadow(0 0 ${1 + (cursorXPercent < 0.3 ? 1.5 : 0)}px rgba(150, 100, 255, 0.15))`,
                    }}
                />

                {/* Layer 3 - Slow waves */}
                <motion.path
                    d="M -400 500 Q 250 480 750 530 T 1500 500 T 2250 480 T 3000 520"
                    fill="none"
                    stroke="url(#topoGrad1)"
                    strokeWidth="1"
                    animate={{
                        d: [
                            "M -400 500 Q 250 480 750 530 T 1500 500 T 2250 480 T 3000 520",
                            "M -400 520 Q 250 460 750 550 T 1500 480 T 2250 500 T 3000 540",
                            "M -400 480 Q 250 510 750 510 T 1500 520 T 2250 460 T 3000 500",
                            "M -400 530 Q 250 470 750 560 T 1500 490 T 2250 510 T 3000 550",
                            "M -400 500 Q 250 480 750 530 T 1500 500 T 2250 480 T 3000 520",
                        ],
                    }}
                    transition={{
                        duration: 25,
                        repeat: Infinity,
                        ease: "easeInOut",
                        delay: 1,
                    }}
                    style={{
                        filter: `drop-shadow(0 0 ${1 + (cursorYPercent > 0.6 ? 1.5 : 0)}px rgba(100, 150, 255, 0.12))`,
                    }}
                />

                {/* Layer 4 - Very chaotic fast */}
                <motion.path
                    d="M -200 650 Q 400 600 900 700 T 1800 650 T 2700 620 T 3600 680"
                    fill="none"
                    stroke="url(#topoGrad3)"
                    strokeWidth="1.3"
                    animate={{
                        d: [
                            "M -200 650 Q 400 600 900 700 T 1800 650 T 2700 620 T 3600 680",
                            "M -200 620 Q 400 680 900 670 T 1800 620 T 2700 700 T 3600 640",
                            "M -200 700 Q 400 570 900 730 T 1800 680 T 2700 580 T 3600 720",
                            "M -200 630 Q 400 700 900 650 T 1800 630 T 2700 680 T 3600 660",
                            "M -200 650 Q 400 600 900 700 T 1800 650 T 2700 620 T 3600 680",
                        ],
                    }}
                    transition={{
                        duration: 12,
                        repeat: Infinity,
                        ease: "easeInOut",
                        delay: 0.2,
                    }}
                    style={{
                        filter: `drop-shadow(0 0 ${1.5 + (cursorXPercent > 0.7 ? 2 : 0)}px rgba(100, 200, 150, 0.15))`,
                    }}
                />

                {/* Layer 5 - Medium chaos */}
                <motion.path
                    d="M -100 800 Q 350 780 850 820 T 1700 800 T 2550 770 T 3400 830"
                    fill="none"
                    stroke="url(#topoGrad2)"
                    strokeWidth="1"
                    animate={{
                        d: [
                            "M -100 800 Q 350 780 850 820 T 1700 800 T 2550 770 T 3400 830",
                            "M -100 820 Q 350 750 850 840 T 1700 780 T 2550 820 T 3400 800",
                            "M -100 770 Q 350 820 850 800 T 1700 820 T 2550 750 T 3400 860",
                            "M -100 830 Q 350 760 850 850 T 1700 810 T 2550 800 T 3400 820",
                            "M -100 800 Q 350 780 850 820 T 1700 800 T 2550 770 T 3400 830",
                        ],
                    }}
                    transition={{
                        duration: 18,
                        repeat: Infinity,
                        ease: "easeInOut",
                        delay: 1.5,
                    }}
                    style={{
                        filter: `drop-shadow(0 0 ${1 + (cursorYPercent < 0.5 ? 1.5 : 0)}px rgba(150, 100, 255, 0.1))`,
                    }}
                />

                {/* Layer 6 - Extra detail layer */}
                <motion.path
                    d="M 0 450 Q 500 420 1000 480 T 2000 450 T 3000 420 T 4000 490"
                    fill="none"
                    stroke="url(#topoGrad3)"
                    strokeWidth="0.8"
                    opacity="0.5"
                    animate={{
                        d: [
                            "M 0 450 Q 500 420 1000 480 T 2000 450 T 3000 420 T 4000 490",
                            "M 0 470 Q 500 400 1000 500 T 2000 430 T 3000 450 T 4000 510",
                            "M 0 430 Q 500 460 1000 460 T 2000 470 T 3000 400 T 4000 470",
                            "M 0 480 Q 500 410 1000 510 T 2000 440 T 3000 460 T 4000 520",
                            "M 0 450 Q 500 420 1000 480 T 2000 450 T 3000 420 T 4000 490",
                        ],
                    }}
                    transition={{
                        duration: 17,
                        repeat: Infinity,
                        ease: "easeInOut",
                        delay: 0.8,
                    }}
                    style={{
                        filter: `drop-shadow(0 0 ${0.5 + (cursorXPercent > 0.5 ? 1 : 0)}px rgba(100, 200, 150, 0.1))`,
                    }}
                />
            </svg>

            {/* Soft blurred organic shapes - Independent chaotic movement */}
            <motion.div
                className="absolute w-96 h-96 rounded-full blur-3xl opacity-10"
                style={{
                    background: "radial-gradient(circle, rgba(100, 150, 255, 0.3), transparent)",
                }}
                animate={{
                    top: [
                        `${10 - cursorYPercent * 30}%`,
                        `${20 - cursorYPercent * 30}%`,
                        `${5 - cursorYPercent * 30}%`,
                        `${25 - cursorYPercent * 30}%`,
                        `${10 - cursorYPercent * 30}%`,
                    ],
                    left: [
                        `${-10 + cursorXPercent * 40}%`,
                        `${0 + cursorXPercent * 40}%`,
                        `${-15 + cursorXPercent * 40}%`,
                        `${10 + cursorXPercent * 40}%`,
                        `${-10 + cursorXPercent * 40}%`,
                    ],
                }}
                transition={{
                    duration: 22,
                    repeat: Infinity,
                    ease: "easeInOut",
                }}
            />
            <motion.div
                className="absolute w-80 h-80 rounded-full blur-3xl opacity-10"
                style={{
                    background: "radial-gradient(circle, rgba(150, 100, 255, 0.3), transparent)",
                }}
                animate={{
                    bottom: [
                        `${5 - cursorYPercent * 25}%`,
                        `${15 - cursorYPercent * 25}%`,
                        `${-5 - cursorYPercent * 25}%`,
                        `${20 - cursorYPercent * 25}%`,
                        `${5 - cursorYPercent * 25}%`,
                    ],
                    right: [
                        `${-5 + cursorXPercent * 35}%`,
                        `${5 + cursorXPercent * 35}%`,
                        `${-15 + cursorXPercent * 35}%`,
                        `${15 + cursorXPercent * 35}%`,
                        `${-5 + cursorXPercent * 35}%`,
                    ],
                }}
                transition={{
                    duration: 26,
                    repeat: Infinity,
                    ease: "easeInOut",
                    delay: 1.2,
                }}
            />
        </motion.div>
    );
}
