import { SidebarInset, SidebarProvider, SidebarTrigger } from "@/components/ui/sidebar"
import { GameInfoSidebar } from "@/components/game-info-sidebar"
import { Separator } from "@/components/ui/separator"

export default function GameInfoLayout({
    children,
}: {
    children: React.ReactNode
}) {
    // Navbar height interaction: The Navbar is fixed and approx 3.5rem+ (top-2 + h-12ish). 
    // We add padding top to the provider to push the flow content (SidebarGap and SidebarInset) down.
    // We add top offset to the fixed SidebarContainer so it sits below the navbar.
    return (
        <SidebarProvider className="h-svh overflow-hidden">
            <GameInfoSidebar />
            <SidebarInset className="overflow-hidden">
                <header className="flex h-12 shrink-0 items-center gap-2 transition-[width,height] ease-linear group-has-[[data-collapsible=icon]]/sidebar-wrapper:h-12 px-4 mb-4">
                    <SidebarTrigger className="-ml-1" />
                    <Separator orientation="vertical" className="mr-2 h-4" />
                    <div className="font-medium text-sm">Game Info</div>
                </header>
                <div className="flex flex-1 flex-col items-center gap-4 p-4 pt-0 w-full overflow-y-auto h-full">
                    {children}
                </div>
            </SidebarInset>
        </SidebarProvider>
    )
}
