import React from "react";
import Link from "next/link";
import { cn } from "@/lib/utils";
import styles from "./ThreeDButton.module.css";

interface ThreeDButtonProps extends React.ButtonHTMLAttributes<HTMLButtonElement> {
    href?: string;
    children: React.ReactNode;
}

export function ThreeDButton({ href, className, children, ...props }: ThreeDButtonProps) {
    // If href is provided, render a Link.
    if (href) {
        return (
            <Link
                href={href}
                className={cn(styles.root, className)}
                {...(props as any)} // Casting props for Link, though LinkProps are slightly different, mostly compatible for standard attrs
            >
                <div className={styles.top}>{children}</div>
                <div className={styles.bottom}></div>
            </Link>
        );
    }

    // Otherwise, render a button.
    return (
        <button className={cn(styles.root, className)} {...props}>
            <div className={styles.top}>{children}</div>
            <div className={styles.bottom}></div>
        </button>
    );
}
