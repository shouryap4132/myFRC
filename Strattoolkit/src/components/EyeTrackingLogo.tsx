"use client";

import React, { useEffect, useRef, useState } from "react";
import Image from "next/image";

export function EyeTrackingLogo() {
    const [pupilPos, setPupilPos] = useState({ x: 0, y: 0 });
    const eyeRef = useRef<HTMLDivElement>(null);

    useEffect(() => {
        const handleMouseMove = (e: MouseEvent) => {
            if (!eyeRef.current) return;
            const rect = eyeRef.current.getBoundingClientRect();
            const eyeCenterX = rect.left + rect.width / 2;
            const eyeCenterY = rect.top + rect.height / 2;

            // Calculate angle and distance
            const dx = e.clientX - eyeCenterX;
            const dy = e.clientY - eyeCenterY;
            const angle = Math.atan2(dy, dx);

            // Limit the movement radius
            const maxRadius = 5;
            const distance = Math.min(maxRadius, Math.hypot(dx, dy) / 15); // Dampen 

            // Calculate pupil position
            const x = Math.cos(angle) * (maxRadius * (Math.min(1, Math.hypot(dx, dy) / 300)));
            const y = Math.sin(angle) * (maxRadius * (Math.min(1, Math.hypot(dx, dy) / 300)));

            setPupilPos({ x, y });
        };

        window.addEventListener("mousemove", handleMouseMove);
        return () => window.removeEventListener("mousemove", handleMouseMove);
    }, []);

    return (
        <div className="relative w-[500px] h-[500px] flex items-center justify-center select-none pointer-events-none">
            <Image
                src="/hero-eye-logo-v2.png"
                alt="Team Optix Logo"
                width={500}
                height={500}
                className="object-contain"
                priority
            />

            {/* 
        Eye Overlay for V2
        Positioned over the gear-eye in the bottom left "OPTIX" text.
        Approximate position: Left ~24%, Top ~79% based on visual estimation.
      */}
            {/* 
              Outer Black Circle - Covers original image artifact
              Positioned absolutely to match the user's tuned coordinates.
            */}
            <div
                className="absolute w-[40px] h-[40px] bg-black rounded-full flex items-center justify-center z-10"
                style={{
                    top: "81%",
                    left: "25%",
                    transform: "translate(-50%, -50%)"
                }}
            >
                {/* Inner White Circle - The Sclera */}
                <div
                    ref={eyeRef}
                    className="w-[30px] h-[30px] bg-white rounded-full flex items-center justify-center relative ml-[4px]"
                >
                    {/* Pupil */}
                    <div
                        className="w-[12px] h-[12px] bg-black rounded-full transition-transform duration-75 ease-out"
                        style={{
                            transform: `translate(${pupilPos.x}px, ${pupilPos.y}px)`,
                        }}
                    />
                </div>
            </div>
        </div>
    );
}
