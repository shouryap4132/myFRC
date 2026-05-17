"use client";

import React, { useEffect, useRef, useState } from "react";
import { cn } from "@/lib/utils";
import styles from "./AnimationWrapper.module.css";

interface AnimationWrapperProps extends React.HTMLAttributes<HTMLDivElement> {
    children: React.ReactNode;
    delay?: number; // Delay in ms
    variant?: "default" | "rollInLeft";
}

export function AnimationWrapper({ children, className, delay = 0, variant = "default", ...props }: AnimationWrapperProps) {
    const [isVisible, setIsVisible] = useState(false);
    const ref = useRef<HTMLDivElement>(null);

    useEffect(() => {
        const observer = new IntersectionObserver(
            ([entry]) => {
                if (entry.isIntersecting) {
                    setIsVisible(true);
                    observer.unobserve(entry.target); // Animate once
                }
            },
            {
                threshold: 0.1, // Trigger when 10% visible
                rootMargin: "0px 0px -50px 0px", // Trigger slightly before bottom
            }
        );

        if (ref.current) {
            observer.observe(ref.current);
        }

        return () => {
            if (ref.current) {
                observer.unobserve(ref.current);
            }
        };
    }, []);

    const animationClass = variant === "rollInLeft" ? styles.rollInLeft : styles.fadeInUpSwipe;

    return (
        <div
            ref={ref}
            className={cn(animationClass, isVisible && styles.visible, className)}
            style={{ transitionDelay: `${delay}ms` }}
            {...props}
        >
            {children}
        </div>
    );
}
