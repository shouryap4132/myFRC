import Link from "next/link";
import { EyeTrackingLogo } from "@/components/EyeTrackingLogo";
import { ThreeDButton } from "@/components/ThreeDButton";
import { AnimationWrapper } from "@/components/AnimationWrapper";
import { NavbarServerConfig } from "@/components/NavbarServerConfig";
import ServerToaster from "@/components/ServerToaster";
import HorizontalScrollSection from "@/components/landing/horizontal-scroll-section";
import DynamicBackground from "@/components/landing/dynamic-background";
import HeroSection from "@/components/landing/hero-section";
import FeaturesGrid from "@/components/landing/features-grid";
import SmoothScroll from "@/components/SmoothScroll";

export const metadata = {
  title: "Optix Toolkit | Team Optix 3749",
  description: "Streamlining FRC Operations for Team Optix 3749.",
};

export default function Home() {
  return (
    <SmoothScroll>
      <main className="min-h-screen flex flex-col relative">
        <NavbarServerConfig setDefaultExpanded={false} />
        <ServerToaster
          message="Welcome to the new Optix Toolkit."
          type="info"
        />

        <DynamicBackground />

        {/* Hero Section */}
        <HeroSection />

        <FeaturesGrid />

        {/* Features Section */}
        <HorizontalScrollSection />

        {/* Footer */}
        <footer className="border-t py-8 mt-auto">
          <div className="container mx-auto px-4 flex flex-col md:flex-row justify-between items-center gap-4 text-sm text-muted-foreground">
            <p>© {new Date().getFullYear()} Team Optix 3749</p>
            <div className="flex gap-6">
              <Link href="https://github.com/SlushEE0/otoolkit" className="hover:text-foreground transition-colors">
                GitHub
              </Link>
              <Link href="/info/privacy" className="hover:text-foreground transition-colors">
                Privacy
              </Link>
            </div>
          </div>
        </footer>
      </main>
    </SmoothScroll>
  );
}
