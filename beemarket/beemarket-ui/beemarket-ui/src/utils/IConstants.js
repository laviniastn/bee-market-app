const homeCards = [
  {
    id: 1,
    title: "The History of BeeKeeping",
    text: "At least 10,000 years ago, humans began to attempt to maintain colonies of wild bees in artificial hives made from hollow logs, wooden boxes, pottery vessels, and woven straw baskets known as skeps.",
    img: require("../asserts/home/beeproducts.png"),
    link: "https://en.wikipedia.org/wiki/Beekeeping",
  },
];

const homeCard = {
  title: "Our BeeKeepers Comunity",
  text: "⬢ Commercial beekeepers control hundreds or thousands of colonies of bees. The most extensive own and operate up to 50,000 colonies of bees, and they produce millions of pounds of honey. The first major commercial beekeeper was Petro Prokopovych from Ukraine, operating 6,600 colonies in the early 19th century.",
  text1:
    "⬢ Our Beekeeping community bring together apiarists, hobbyists and researchers to share practical knowledge on hive management, pest control, and local nectar conditions. Because local microclimates strongly affect colony health, peer mentoring and regional groups play a major role alongside online forums and educational platforms.",
  text2:
    "⬢ Many beekeepers rely on local clubs, experienced mentors, and agricultural or university extension offices for region-specific advice on forage, weather, and pest pressures.",
};
const homeCardsSmall = [
  {
    id: 1,
    title: "Honey",
    img: require("../asserts/home/product1.jpg"),
    link: "https://en.wikipedia.org/wiki/Beekeeping",
  },
  {
    id: 2,
    title: "Honey Comb",
    img: require("../asserts/home/product2.jpg"),
    link: "https://en.wikipedia.org/wiki/Beekeeping",
  },
  {
    id: 3,
    title: "Polen",
    img: require("../asserts/home/product3.jpg"),
    link: "https://en.wikipedia.org/wiki/Beekeeping",
  },
  {
    id: 4,
    title: "Bee Wax",
    img: require("../asserts/home/product4.jpg"),
    link: "https://en.wikipedia.org/wiki/Beekeeping",
  },
];

const homeCardsHoneyProcess = [
  {
    id: 1,
    img: require("../asserts/home/step0.png"),
  },
  {
    id: 2,
    title: "1. Gathering Nectar",
    img: require("../asserts/home/step1.jpg"),
  },
  {
    id: 3,
    title: "2. Transform Nectar",
    img: require("../asserts/home/step2.jpg"),
  },
  {
    id: 4,
    title: "3. Evaporation and Dehydration",
    img: require("../asserts/home/step3.jpg"),
  },
  {
    id: 5,
    title: "4. Capping the Honeycomb",
    img: require("../asserts/home/step4.jpg"),
  },
];

const contactCards = [
  // {
  //   id: 1,
  //   title: "Chef Alain Ducasse",
  //   img: require("../asserts/contact/contact1.JPG"),
  // },
  // {
  //   id: 2,
  //   title: "Chef Alice Waters",
  //   img: require("../asserts/contact/contact2.JPG"),
  // },
];

const adminSidebar = [
  "Profile",
  "Users",
  "Products",
  "Orders",
  "Rating",
  "Logout",
];

const sellerSidebar = ["Profile", "Products", "Orders", "Reviews", "Logout"];

const customerSidebar = [
  "Profile",
  "Products",
  "ShoppingCart",
  "Orders",
  "Logout",
];

export {
  homeCard,
  homeCards,
  homeCardsSmall,
  homeCardsHoneyProcess,
  contactCards,
  adminSidebar,
  sellerSidebar,
  customerSidebar,
};
