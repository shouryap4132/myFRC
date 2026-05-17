import type { Metadata } from "next";
import { Geist, Poppins } from "next/font/google";

import { Toaster } from "@/components/ui/sonner";
import Navbar from "@/components/Navbar";
import NavbarTip from "@/components/NavbarTip";

import "./globals.css";

const geistSans = Geist({
  variable: "--font-geist-sans",
  subsets: ["latin"]
});

const poppins = Poppins({
  variable: "--font-poppins",
  weight: ["100", "200", "300", "400", "500", "600", "700", "800", "900"],
  subsets: ["latin"]
});

// const geistMono = Geist_Mono({
//   variable: "--font-geist-mono",
//   subsets: ["latin"]
// });

export const metadata: Metadata = {
  title: "Optix Toolkit",
  description: "DNHS Team Optix 3749"
};

export default function RootLayout({
  children
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="en" suppressHydrationWarning>
      <body className={"dark"} suppressHydrationWarning>
        <main className={`w-full ${geistSans.className} ${poppins.variable} antialiased`}>
          <Navbar />
          <NavbarTip />
          {children}
        </main>
        <Toaster richColors closeButton />
      </body>
    </html>
  );
}
