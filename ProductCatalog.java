import java.util.ArrayList;
import java.util.List;

public class ProductCatalog {
    public static List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();

        // --- Footwear ---
        list.add(new Product("Nike Revolution 6", 3650, "IMG/shs/nike_shoes.jpg", "Shoes", "",
                "Nike Revolution 6\nPrice: ₱3,650\nSize: Various\nGender: Unisex\nBrand: Nike\nCategory: Running Shoes"));
        list.add(new Product("Nike Zoom Fly", 4559, "IMG/shs/nike_avi.jpg", "Shoes", "",
                "Nike Zoom Fly\nPrice: ₱4,559\nSize: Various\nGender: Unisex\nBrand: Nike\nCategory: Sneakers"));
        list.add(new Product("Nike Pegasus 41 GTX", 8895, "IMG/shs/pegasusgtx.jpg", "Shoes", "",
                "Nike Pegasus 41 GTX\nPrice: ₱8,895\nSize: Various\nGender: Unisex\nBrand: Nike\nCategory: Running Shoes"));
        list.add(new Product("Nike ZoomX Vaporfly", 11995, "IMG/shs/nike_zoom.jpg", "Shoes", "",
                "Nike ZoomX Vaporfly\nPrice: ₱11,995\nSize: Various\nGender: Unisex\nBrand: Nike\nCategory: Training Shoes"));
        list.add(new Product("Nike Invincible 3", 6292, "IMG/shs/invincible.jpg", "Shoes", "",
                "Nike Invincible 3\nPrice: ₱6,292\nSize: Various\nGender: Unisex\nBrand: Nike\nCategory: Running Shoes"));
        list.add(new Product("Adidas Grand Court 2.0", 2795, "IMG/shs/adidas_shoes.jpg", "Shoes", "",
                "Adidas Grand Court 2.0\nPrice: ₱2,795\nSize: Various\nGender: Unisex\nBrand: Adidas\nCategory: Basketball Shoes"));
        list.add(new Product("Adidas Y-3 Pro", 17936, "IMG/shs/adidas_pro.jpg", "Shoes", "",
                "Adidas Y-3 Pro\nPrice: ₱17,936\nSize: Various\nGender: Unisex\nBrand: Adidas\nCategory: Sneakers"));
        list.add(new Product("Puma Redeem Pro Racer", 2730, "IMG/shs/proracer.jpg", "Shoes", "",
                "Puma Redeem Pro Racer\nPrice: ₱2,730\nSize: Various\nGender: Unisex\nBrand: Puma\nCategory: Running Shoes"));
        list.add(new Product("Puma Rebound Lay-Up Lo", 2660, "IMG/shs/puma_sneakers.jpg", "Shoes", "",
                "Puma Rebound Lay-Up Lo\nPrice: ₱2,660\nSize: Various\nGender: Unisex\nBrand: Puma\nCategory: Training Shoes"));
        list.add(new Product("Reebok NFX Trainers", 4559, "IMG/shs/reebok_trainers.jpg", "Shoes", "",
                "Reebok NFX Trainers\nPrice: ₱4,559\nSize: Various\nGender: Unisex\nBrand: Reebok\nCategory: Training Shoes"));
        list.add(new Product("Altra FWD Experience", 8759, "IMG/shs/Altra_FWDVia.jpg", "Shoes", "",
                "Altra FWD Experience\nPrice: ₱8,759\nSize: Various\nGender: Unisex\nBrand: Altra\nCategory: Running Shoes"));
        list.add(new Product("Brooks Ghost Max Crown", 8495, "IMG/shs/brooksghost.jpg", "Shoes", "",
                "Brooks Ghost Max Crown\nPrice: ₱8,495\nSize: Various\nGender: Unisex\nBrand: Brooks\nCategory: Basketball Shoes"));
        list.add(new Product("Brooks Adrenaline GTS", 3278, "IMG/shs/adrenaline.jpg", "Shoes", "",
                "Brooks Adrenaline GTS\nPrice: ₱3,278\nSize: Various\nGender: Unisex\nBrand: Brooks\nCategory: Running/Basketball Shoes"));
        list.add(new Product("New Balance Tektrel", 4691, "IMG/shs/nbtektrel.jpg", "Shoes", "",
                "New Balance Tektrel\nPrice: ₱4,691\nSize: Various\nGender: Unisex\nBrand: New Balance\nCategory: Sneakers"));
        list.add(new Product("New Balance FreshFoam X", 7547, "IMG/shs/freshfoam.jpg", "Shoes", "",
                "New Balance FreshFoam X\nPrice: ₱7,547\nSize: Various\nGender: Unisex\nBrand: New Balance\nCategory: Sneakers"));
        list.add(new Product("New Balance Elite Pink", 2600, "IMG/shs/pink.jpg", "Shoes", "",
                "New Balance Elite Pink\nPrice: ₱2,600\nSize: Various\nGender: Unisex\nBrand: New Balance\nCategory: Sneakers/Volleyball Shoes"));
        list.add(new Product("Saucony Endorphin Speed 4", 11209, "IMG/shs/endorphin.jpg", "Shoes", "",
                "Saucony Endorphin Speed 4\nPrice: ₱11,209\nSize: Various\nGender: Unisex\nBrand: Saucony\nCategory: Running Shoes"));
        list.add(new Product("On Running CloudSurfer", 14999, "IMG/shs/on.jpg", "Shoes", "",
                "On Running CloudSurfer\nPrice: ₱14,999\nSize: Various\nGender: Unisex\nBrand: On Running\nCategory: Running Shoes/Sneakers"));

        // --- Apparel: Tops ---
        list.add(new Product("Nike SB Dri-Fit", 1695, "IMG/tops/nike_tshirt.jpg", "Apparel", "Tops",
                "Nike SB Dri-Fit\nPrice: ₱1,695\nGender: Mens\nSize: S, M, L, XL\nBrand: Nike\nCategory: T-Shirt"));
        list.add(new Product("Nike Compression Shirt", 4218, "IMG/tops/nikecs.jpg", "Apparel", "Tops",
                "Nike Compression Shirt\nPrice: ₱4,218\nGender: Mens\nSize: S, M, L, XL\nBrand: Nike\nCategory: T-Shirt"));
        list.add(new Product("Nike Pro Fitted Long Sleeve", 3859, "IMG/tops/nikelc.jpg", "Apparel", "Tops",
                "Nike Pro Fitted Long Sleeve\nPrice: ₱3,859\nGender: Mens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Long Sleeve"));
        list.add(new Product("Nike Pro Sleeveless Training Tee", 3859, "IMG/tops/slpp.jpg", "Apparel", "Tops",
                "Nike Pro Sleeveless Training Tee\nPrice: ₱3,859\nGender: Mens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Tank Top"));
        list.add(new Product("Nike Mens Pro Slim LS", 2788, "IMG/tops/PRLS.jpg", "Apparel", "Tops",
                "Nike Mens Pro Slim LS\nPrice: ₱2,788\nGender: Mens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Long Sleeve"));
        list.add(new Product("Nike Women Dri-Fit Park", 1695, "IMG/tops/sbdt.jpg", "Apparel", "Tops",
                "Nike Women Dri-Fit Park\nPrice: ₱1,695\nGender: Womens\nSize: S, M, L, XL\nBrand: Nike\nCategory: T-Shirt"));
        list.add(new Product("Nike Women US Jersey", 2189, "IMG/tops/wms.jpg", "Apparel", "Tops",
                "Nike Women US Jersey\nPrice: ₱2,189\nGender: Womens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Jersey"));
        list.add(new Product("Nike Club Women's Pullover Hoodie", 2399, "IMG/tops/club.jpg", "Apparel", "Tops",
                "Nike Club Women's Pullover Hoodie\nPrice: ₱2,399\nGender: Womens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Hoodie"));
        list.add(new Product("Nike Sportswear Essential Cropped", 2199, "IMG/tops/essential.jpg", "Apparel", "Tops",
                "Nike Sportswear Essential Cropped\nPrice: ₱2,199\nGender: Womens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Cropped Top"));
        list.add(new Product("Nike Swoosh SportsBra", 2200, "IMG/tops/sportsbra.jpg", "Apparel", "Tops",
                "Nike Swoosh SportsBra\nPrice: ₱2,200\nGender: Womens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Sports Bra"));

        // --- Apparel: Bottoms ---
        list.add(new Product("Nike Brooklyn Nets Edition", 1800, "IMG/bottom/nets.jpg", "Apparel", "Bottoms",
                "Nike Brooklyn Nets Edition\nPrice: ₱1,800\nGender: Mens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Shorts"));
        list.add(new Product("Nike Sportswear Club", 2728, "IMG/bottom/sclub.jpeg", "Apparel", "Bottoms",
                "Nike Sportswear Club\nPrice: ₱2,728\nGender: Mens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Shorts"));
        list.add(new Product("Nike Team 10k Running Shorts", 1985, "IMG/bottom/10.jpg", "Apparel", "Bottoms",
                "Nike Team 10k Running Shorts\nPrice: ₱1,985\nGender: Mens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Shorts"));
        list.add(new Product("Nike Los Angeles Lakers Edition", 1995, "IMG/bottom/angeles.jpg", "Apparel", "Bottoms",
                "Nike Los Angeles Lakers Edition\nPrice: ₱1,995\nGender: Mens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Shorts"));
        list.add(new Product("Nike Mens Stock Half Tight", 2889, "IMG/bottom/tight.jpg", "Apparel", "Bottoms",
                "Nike Mens Stock Half Tight\nPrice: ₱2,889\nGender: Mens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Sweatpants"));
        list.add(new Product("Nike Womens Dri-Fit Element Pant", 2795, "IMG/bottom/pant.jpg", "Apparel", "Bottoms",
                "Nike Womens Dri-Fit Element Pant\nPrice: ₱2,795\nGender: Womens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Jogger"));
        list.add(new Product("Nike Womens Pro 8 Tight Fit", 2159, "IMG/bottom/fit.jpg", "Apparel", "Bottoms",
                "Nike Womens Pro 8 Tight Fit\nPrice: ₱2,159\nGender: Womens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Cycling"));
        list.add(new Product("Nike Women Dri-Fit Tempo Short", 900, "IMG/bottom/tempo.jpg", "Apparel", "Bottoms",
                "Nike Women Dri-Fit Tempo Short\nPrice: ₱900\nGender: Womens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Shorts"));
        list.add(new Product("Nike Womens Team Stock FL", 1844, "IMG/bottom/stock.jpg", "Apparel", "Bottoms",
                "Nike Womens Team Stock FL\nPrice: ₱1,844\nGender: Womens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Stocking"));
        list.add(new Product("Nike Womens Dri-Fit Coach", 2895, "IMG/bottom/coahpock.jpg", "Apparel", "Bottoms",
                "Nike Womens Dri-Fit Coach\nPrice: ₱2,895\nGender: Womens\nSize: S, M, L, XL\nBrand: Nike\nCategory: Shorts"));

        // --- Accessories ---
        list.add(new Product("Adidas Performer Boxing Gloves", 500, "IMG/accs/gloves.jpeg", "Accessories", "",
                "Adidas Performer Boxing Gloves\nPrice: ₱500\nBrand: Adidas\nCategory: Gloves"));
        list.add(new Product("Absorbent Sport Sweat Headband", 500, "IMG/accs/swaet.jpeg", "Accessories", "",
                "Absorbent Sport Sweat Headband\nPrice: ₱500\nBrand: Generic\nCategory: Accessories"));
        list.add(new Product("Condor Jr. Badminton Racquet", 500, "IMG/accs/rac.jpeg", "Accessories", "",
                "Condor Jr. Badminton Racquet\nPrice: ₱500\nBrand: Condor\nCategory: Equipment"));
        list.add(new Product("GUB 5200 Sport Sunglasses", 500, "IMG/accs/sun.jpg", "Accessories", "",
                "GUB 5200 Sport Sunglasses\nPrice: ₱500\nBrand: GUB\nCategory: Accessories"));
        list.add(new Product("Mens Nike Light Cap", 500, "IMG/accs/lightc.jpeg", "Accessories", "",
                "Mens Nike Light Cap\nPrice: ₱500\nBrand: Nike\nCategory: Caps/Headwear"));
        list.add(new Product("Mikasa Sports Indoor Volleyball", 500, "IMG/accs/vb.jpeg", "Accessories", "",
                "Mikasa Sports Indoor Volleyball\nPrice: ₱500\nBrand: Mikasa\nCategory: Equipment"));
        list.add(new Product("NBA Basketball Sleeves", 500, "IMG/accs/bbs.jpeg", "Accessories", "",
                "NBA Basketball Sleeves\nPrice: ₱500\nBrand: NBA\nCategory: Accessories"));
        list.add(new Product("Molten Basketball", 500, "IMG/accs/molt.jpeg", "Accessories", "",
                "Molten Basketball\nPrice: ₱500\nBrand: Molten\nCategory: Equipment"));
        list.add(new Product("Nike Pro Knitted Ankle Sleeve", 500, "IMG/accs/anks.jpg", "Accessories", "",
                "Nike Pro Knitted Ankle Sleeve\nPrice: ₱500\nBrand: Nike\nCategory: Accessories"));
        list.add(new Product("Nike Plain Long Socks", 500, "IMG/accs/socks.jpeg", "Accessories", "",
                "Nike Plain Long Socks\nPrice: ₱500\nBrand: Nike\nCategory: Socks"));
        list.add(new Product("Nike Pro Knitted Knee Sleeve", 500, "IMG/accs/proknit.jpeg", "Accessories", "",
                "Nike Pro Knitted Knee Sleeve\nPrice: ₱500\nBrand: Nike\nCategory: Sleeve"));
        list.add(new Product("Patella Band", 500, "IMG/accs/patban.jpeg", "Accessories", "",
                "Patella Band\nPrice: ₱500\nBrand: Generic\nCategory: Accessories"));
        list.add(new Product("Puma Classic Running Waist Bag", 500, "IMG/accs/wasitb.jpg", "Accessories", "",
                "Puma Classic Running Waist Bag\nPrice: ₱500\nBrand: Puma\nCategory: Accessories"));
        list.add(new Product("Spalding Rookie Gear", 500, "IMG/accs/spald.jpeg", "Accessories", "",
                "Spalding Rookie Gear\nPrice: ₱500\nBrand: Spalding\nCategory: Accessories"));
        list.add(new Product("Volleyball Knee Pads White", 500, "IMG/accs/vbknee.jpeg", "Accessories", "",
                "Volleyball Knee Pads White\nPrice: ₱500\nBrand: Generic\nCategory: Accessories"));

        return list;
    }
}