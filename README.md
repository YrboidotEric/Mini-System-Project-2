## Ownership, Branding & Third-Party Trademarks

### Original Work & Brand Assets
- **SurgeFlex / SwiftStride** branding, custom logo files (`IMG/bglogo.png`, `IMG/shop_logo.png`), UI layout, and original source code are the personal creation of the repository author.
- **All rights reserved** for the SurgeFlex name and logo assets—they may not be reused, redistributed, or represented as another project's branding without permission.

### Third-Party Brands & Product Imagery Disclaimer
- This is a **student-developed, non-commercial mini-system project** built for academic and portfolio demonstration purposes only.
- All third-party brand names, trademarks, logos, and product names featured in the sample catalog—including **Nike, Adidas, Puma, Reebok, New Balance, Altra, Brooks, Saucony, On Running, Condor, GUB, Mikasa, NBA, Molten, and Spalding**—are the property of their respective owners.
- Product images inside `IMG/shs/`, `IMG/tops/`, `IMG/bottom/`, and `IMG/accs/` are used solely as placeholder assets for educational demonstration. No affiliation with, sponsorship by, or endorsement from any of these brands is implied.
- If you are a rights holder and would like any asset removed from this repository, please open an issue or contact the repository owner.



# SurgeFlex (SwiftStride) — Java Swing Sportswear Shop

A modular Java Swing desktop application for browsing and purchasing sportswear across Footwear, Apparel, and Accessories, styled with a dark teal (`#002B32`), teal (`#004F4F` / `#0B5650`), and neon lime (`#ADFF2F`) theme—using flat text files for storage (no external database required).

## Features

- **Split-Screen Authentication (`LoginShop.java`):** Spacious login and account creation dialog with SHA-256 hashing for new accounts, backward compatibility with existing `users.txt` entries, and themed status notices.
- **Main Storefront (`SwiftStrideShop.java`):** Responsive desktop workspace with active category tab switching (`Footwear`, `Apparel`, `Accessories`), live search, 4-column product grids, and a custom product details modal.
- **Interactive Shopping Cart (`SwiftStrideShop.java`):** Card-based cart panel displaying thumbnails, selected size and color, item counts, per-item removal (`×`), and one-click cart clearing.
- **Checkout & Receipt Flow (`Checkout.java`):** Styled checkout dialog calculating **12% VAT**, supporting Cash on Delivery, E-Wallet, and Credit/Debit Card options with shipping selection and an Order Confirmed receipt modal.
- **Catalog & Theme Separation (`Product.java`, `ProductCatalog.java`, `Theme.java`):** Centralized data models, product entries, color/font constants, hover-styled buttons, image scaling, and reusable notice dialogs.

## Project Structure

```text
.
├── SwiftStrideShop.java         # Main storefront, product cards, info modal, and cart panel
├── LoginShop.java               # Split-screen login & sign-up dialog with SHA-256
├── Checkout.java                # Checkout modal, 12% VAT calculation, and receipt dialog
├── Product.java                 # Product and CartItem data models
├── ProductCatalog.java          # Footwear, Apparel, and Accessories catalog data
├── Theme.java                   # Colors, fonts, button helpers, scaling, and notices
├── IMG/
│   ├── shop_logo.png            # Header brand emblem
│   ├── bglogo.png               # Login panel brand artwork
│   ├── shs/                     # Footwear images
│   ├── tops/                    # Apparel tops images
│   ├── bottom/                  # Apparel bottoms images
│   └── accs/                    # Accessories images
├── users.txt                    # Local user credentials (username:passwordOrHash)
└── README.md                    # Project documentation
