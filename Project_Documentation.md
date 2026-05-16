# Project Proposal: Namma-Vastra (Self-Employment)

## 1. The Problem Statement
Ilkal and Molakalmuru weavers create world-class sarees, but they face two major hurdles:
*   **Wholesalers/Middlemen:** They primarily sell to "Wholesalers" who take a huge profit margin, leaving the weaver with minimal gains.
*   **Modern Color Trend Gap:** Weavers often lack access to "Modern City Trends" (e.g., Pastel colors, Grey tones). They continue producing traditional combinations that may sell slowly in urban markets.

## 2. Detailed Description (The Vision)
Namma-Vastra is a **"Weaver-to-Market Trend Guide."** It empowers weavers with "City Fashion Insights" and a digital bridge to urban boutiques. The app shows "Trending Colors of the Month" and "New Pattern Ideas" curated for handloom. It also allows the weaver to post a photo of their "Loom-Fresh" saree to a community gallery for urban boutiques to see.

## 3. Scope of the App
The app serves as a business companion for weavers, providing them with market intelligence, pricing tools, and a digital showroom to move the "Loom" directly into the "Global Marketplace."

## 4. App Usage & User Flow
*   **Trend Board:** Weavers browse photos of modern sarees and trending color palettes to get inspiration for their next weave.
*   **Loom Gallery:** Weavers upload photos of their finished sarees to a public catalog.
*   **Material Costing:** Weavers enter the price of Silk/Cotton and Zari to get a suggested "Fair Retail Price."
*   **Weaver’s Story:** A dedicated section to document and read about the history and craft of Ilkal/Molakalmuru.
*   **Inquiry Flow:** Interested boutiques/buyers see a saree in the gallery and click "Inquire" to message the weaver directly via WhatsApp.

## 5. Requirements

### 5.1 Functional Requirements
*   **Trend Board:** Display visual feed of modern fashion trends and color palettes.
*   **Loom Gallery:** Allow image uploads and display a public catalog.
*   **WhatsApp Integration:** Enable direct "Inquire" button functionality.
*   **Price Calculator:** Formula-based tool for fair retail price estimation.
*   **History Section:** Display artisanal heritage content.

### 5.2 Non-Functional Requirements
*   **Elegant UI:** Minimalist design focusing on the beauty of the fabric.
*   **Performance:** High-quality, fast image loading using the Coil library.
*   **Reliability:** Real-time data storage via Firebase Firestore.
*   **Usability:** Simple navigation for ease of use by artisans.

## 6. Features

### 6.1 Must-Have Features
*   **Loom Gallery:** Image posting and public viewing.
*   **WhatsApp Inquiry:** Direct contact button.
*   **Trend Feed:** Visual board for color/pattern inspiration.
*   **Costing Logic:** Basic price calculator based on inputs.

### 6.2 Good-to-Have Features
*   **Local Language Support:** Interface available in Kannada.
*   **Analytics:** Track views on gallery items.
*   **Offline Mode:** Basic costing tool functionality without internet.

## 7. Technical Implementation & Hints
*   **UI:** Kotlin with XML (ConstraintLayout), Material Design 3.
*   **Image Loading:** Coil for high-quality, efficient images.
*   **Database:** Firebase Firestore for the public catalog and image metadata.
*   **Logic:** Simple "Price Calculator" formula: `(Material + Zari + Labor) * Margin`.

## 8. Impact Goals
*   **Artisanal Income:** Increasing the profit margin for the actual creator by reducing middleman dependency.
*   **Handloom Revival:** Keeping traditional weaving alive by making it "Fashionable" for modern markets.
*   **Digital Market:** Moving the local "Loom" directly into the "Global Marketplace."

## 9. Success Criteria
*   The "Loom Gallery" allows users to "Inquire" via WhatsApp.
*   The "Trend Board" is updated with new simulated trend images.
*   The UI is elegant and emphasizes the fabric's aesthetic.
