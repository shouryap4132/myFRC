"use client";

import { useRef, useId } from "react";
import { motion, useScroll, useTransform } from "framer-motion";
import { cn } from "@/lib/utils";
import Image from "next/image";

const items = [
    {
        id: 1,
        title: "Classroom Learning",
        description: "Engaging lectures and hands-on demonstrations.",
        src: "/images/landing/img1.jpg",
        className: "w-[400px] h-[500px]", // Portrait
        yOffset: "translate-y-12",
    },
    {
        id: 2,
        title: "Presentation Skills",
        description: "Students presenting their design concepts.",
        src: "/images/landing/img2.jpg",
        className: "w-[500px] h-[350px]", // Landscape
        yOffset: "-translate-y-8",
    },
    {
        id: 3,
        title: "Discussion & Collaboration",
        description: "Diverse groups working together on strategic problems.",
        src: "/images/landing/img3.jpg",
        className: "w-[350px] h-[350px]", // Square
        yOffset: "translate-y-24",
    },
    {
        id: 4,
        title: "Mentorship",
        description: "Experienced members guiding the next generation.",
        src: "/images/landing/img4.jpg",
        className: "w-[450px] h-[600px]", // Tall Portrait
        yOffset: "-translate-y-16",
    },
    {
        id: 5,
        title: "Active Participation",
        description: "Building confidence through public speaking.",
        src: "/images/landing/img5.jpg",
        className: "w-[600px] h-[400px]", // Wide Landscape
        yOffset: "translate-y-8",
    },
];

export default function HorizontalScrollSection() {
    const targetRef = useRef<HTMLDivElement | null>(null);
    const { scrollYProgress } = useScroll({
        target: targetRef,
    });

    const x = useTransform(scrollYProgress, [0, 1], ["2%", "-75%"]);

    return (
        <section ref={targetRef} className="relative h-[400vh] bg-transparent">
            <div className="sticky top-0 flex h-screen items-center overflow-hidden">

                {/* Background Decorative Lines */}
                <div className="absolute inset-0 z-0 pointer-events-none opacity-20">
                    <svg className="w-full h-full" xmlns="http://www.w3.org/2000/svg">
                        <motion.path
                            d="M 0 400 Q 400 200 800 500 T 1600 400"
                            fill="none"
                            stroke="currentColor"
                            strokeWidth="2"
                            className="text-primary"
                            style={{ pathLength: scrollYProgress, opacity: scrollYProgress }}
                        />
                        <motion.path
                            d="M 0 600 Q 500 800 1000 500 T 2000 600"
                            fill="none"
                            stroke="currentColor"
                            strokeWidth="2"
                            className="text-muted-foreground"
                            style={{ pathLength: scrollYProgress, opacity: scrollYProgress }}
                        />
                    </svg>
                </div>

                <motion.div style={{ x }} className="flex gap-16 px-24 items-center z-10">
                    {items.map((item, index) => (
                        <div
                            key={item.id}
                            className={cn(
                                "relative flex-shrink-0 group",
                                item.className,
                                item.yOffset
                            )}
                        >
                            {/* Connecting Line to previous item (visual only) */}
                            {index > 0 && (
                                <div className="absolute top-1/2 -left-16 w-16 h-[2px] bg-border group-hover:bg-primary transition-colors" />
                            )}

                            <div className="relative w-full h-full overflow-hidden rounded-2xl shadow-xl transition-all duration-500 ease-in-out hover:scale-[1.02] hover:shadow-2xl border border-border/50 group-hover:border-primary/50">
                                <Image
                                    src={item.src}
                                    alt={item.title}
                                    fill
                                    className="object-cover transition-transform duration-700 group-hover:scale-110 grayscale group-hover:grayscale-0"
                                />

                                {/* Overlay Text */}
                                <div className="absolute inset-0 bg-gradient-to-t from-black/80 via-black/20 to-transparent opacity-0 group-hover:opacity-100 transition-opacity duration-300 flex flex-col justify-end p-6">
                                    <span className="text-primary font-bold text-sm tracking-widest uppercase mb-1">0{item.id}</span>
                                    <h3 className="text-white text-2xl font-bold mb-2 translate-y-4 group-hover:translate-y-0 transition-transform duration-300">{item.title}</h3>
                                    <p className="text-gray-300 text-sm translate-y-4 group-hover:translate-y-0 transition-transform duration-300 delay-75">{item.description}</p>
                                </div>
                            </div>
                        </div>
                    ))}
                    {/* End spacer */}
                    <div className="w-[20vw] flex-shrink-0" />
                </motion.div>
            </div>
        </section>
    );
}
