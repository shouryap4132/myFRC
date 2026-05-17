"use client"

import * as React from "react"
import Image from "next/image"
import {
    BookOpen,
    Trophy,
    Map,
    Brain,
    Database,
    Hammer,
    Wrench,
    Settings2,
    Calendar,
    Layers,
    FileText
} from "lucide-react"

import {
    Sidebar,
    SidebarContent,
    SidebarGroup,
    SidebarGroupLabel,
    SidebarMenu,
    SidebarMenuButton,
    SidebarMenuItem,
    SidebarHeader,
    SidebarRail,
} from "@/components/ui/sidebar"
import Link from "next/link"
import { usePathname } from "next/navigation"

const basics = [
    {
        title: "Glossary",
        url: "/gameinfo/basics/glossary",
        icon: BookOpen,
    },
    {
        title: "Mechanics",
        url: "/gameinfo/basics/mechanics",
        icon: Wrench,
    },
    {
        title: "Subsystems",
        url: "/gameinfo/basics/subsystems",
        icon: Layers,
    },
]

const kickoffGuide = [
    {
        title: "Strategy Overview",
        url: "/gameinfo/kickoff-guide/frc-strategy-overview",
        icon: Map,
    },
    {
        title: "Strategic Design",
        url: "/gameinfo/kickoff-guide/strategic-design",
        icon: Brain,
    },
    {
        title: "Mechanism Design",
        url: "/gameinfo/kickoff-guide/mechanism-design",
        icon: Settings2,
    },
    {
        title: "Build Season",
        url: "/gameinfo/kickoff-guide/build-season",
        icon: Hammer,
    },
    {
        title: "Competition Season",
        url: "/gameinfo/kickoff-guide/competition-season",
        icon: Trophy,
    },
    {
        title: "Scouting Data",
        url: "/gameinfo/kickoff-guide/scouting-data",
        icon: Database,
    },
]

export function GameInfoSidebar({ ...props }: React.ComponentProps<typeof Sidebar>) {
    const pathname = usePathname()

    return (
        <Sidebar collapsible="icon" {...props}>
            <SidebarHeader>
                <SidebarMenu>
                    <SidebarMenuItem>
                        <Link
                            href="/gameinfo"
                            className="peer/menu-button flex w-full items-center gap-2 overflow-hidden rounded-md p-2 text-left text-sm outline-hidden ring-sidebar-ring transition-[width,height,padding] hover:bg-sidebar-accent hover:text-sidebar-accent-foreground focus-visible:ring-2 active:bg-sidebar-accent active:text-sidebar-accent-foreground disabled:pointer-events-none disabled:opacity-50 aria-disabled:pointer-events-none aria-disabled:opacity-50 data-[active=true]:bg-sidebar-accent data-[active=true]:font-medium data-[active=true]:text-sidebar-accent-foreground data-[state=open]:hover:bg-sidebar-accent data-[state=open]:hover:text-sidebar-accent-foreground h-12 group-data-[collapsible=icon]:!p-0"
                        >
                            <div className="flex aspect-square size-8 items-center justify-center rounded-lg bg-primary text-primary-foreground">
                                <BookOpen className="size-4" />
                            </div>
                            <div className="grid flex-1 text-left text-sm leading-tight">
                                <span className="truncate font-semibold">Game Info</span>
                                <span className="truncate text-xs">Optix Toolkit</span>
                            </div>
                        </Link>
                    </SidebarMenuItem>
                </SidebarMenu>
            </SidebarHeader>
            <SidebarContent>
                <SidebarGroup>
                    <SidebarGroupLabel>The Basics</SidebarGroupLabel>
                    <SidebarMenu>
                        {basics.map((item) => (
                            <SidebarMenuItem key={item.title}>
                                <SidebarMenuButton asChild isActive={pathname === item.url} tooltip={item.title}>
                                    <Link href={item.url}>
                                        <item.icon />
                                        <span>{item.title}</span>
                                    </Link>
                                </SidebarMenuButton>
                            </SidebarMenuItem>
                        ))}
                    </SidebarMenu>
                </SidebarGroup>
                <SidebarGroup>
                    <SidebarGroupLabel>Kickoff Guide</SidebarGroupLabel>
                    <SidebarMenu>
                        {kickoffGuide.map((item) => (
                            <SidebarMenuItem key={item.title}>
                                <SidebarMenuButton asChild isActive={pathname === item.url} tooltip={item.title}>
                                    <Link href={item.url}>
                                        <item.icon />
                                        <span>{item.title}</span>
                                    </Link>
                                </SidebarMenuButton>
                            </SidebarMenuItem>
                        ))}
                    </SidebarMenu>
                </SidebarGroup>
            </SidebarContent>
            <SidebarRail />
        </Sidebar>
    )
}
