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

const usersTableData = [
  { id: 1, name: "Cupcake", calories: 305, fat: 3.7, carbs: 67, protein: 4.3 },
  { id: 2, name: "Cupcake1", calories: 305, fat: 3.7, carbs: 67, protein: 4.3 },
  { id: 3, name: "Cupcake2", calories: 305, fat: 3.7, carbs: 67, protein: 4.3 },
  { id: 4, name: "Cupcake3", calories: 305, fat: 3.7, carbs: 67, protein: 4.3 },
  { id: 5, name: "Cupcake4", calories: 305, fat: 3.7, carbs: 67, protein: 4.3 },
  { id: 6, name: "Cupcake5", calories: 305, fat: 3.7, carbs: 67, protein: 4.3 },
  { id: 7, name: "Cupcake5", calories: 305, fat: 3.7, carbs: 67, protein: 4.3 },
  { id: 8, name: "Cupcake7", calories: 305, fat: 3.7, carbs: 67, protein: 4.3 },
  { id: 9, name: "Cupcake8", calories: 305, fat: 3.7, carbs: 67, protein: 4.3 },
  {
    id: 10,
    name: "Cupcake9",
    calories: 305,
    fat: 3.7,
    carbs: 67,
    protein: 4.3,
  },
  {
    id: 11,
    name: "Cupcake10",
    calories: 305,
    fat: 3.7,
    carbs: 67,
    protein: 4.3,
  },
  {
    id: 12,
    name: "Cupcake11",
    calories: 305,
    fat: 3.7,
    carbs: 67,
    protein: 4.3,
  },
  {
    id: 13,
    name: "Cupcake12",
    calories: 305,
    fat: 3.7,
    carbs: 67,
    protein: 4.3,
  },
];

const headUsersCells = [
  {
    id: "id",
    numeric: false,
    disablePadding: true,
    label: "ID",
    width: "50px",
  },
  {
    id: "firstName",
    numeric: true,
    disablePadding: false,
    label: "First Name",
    width: "100px",
  },
  {
    id: "lastName",
    numeric: true,
    disablePadding: false,
    label: "Last Name",
    width: "100px",
  },
  {
    id: "userEmail",
    numeric: true,
    disablePadding: false,
    label: "Email",
    width: "150px",
  },
  {
    id: "roleName",
    numeric: true,
    disablePadding: false,
    label: "Role",
    width: "150px",
  },
];

const usersTitle = "Users";

const formatUsers = (users) => {
  return users.map((user) => ({
    id: user.id,
    firstName: user.firstName,
    lastName: user.lastName,
    userEmail: user.userEmail,
    roleName: user.roles?.[0]?.roleName || "",
  }));
};

const formatUserData = (data) => {
  console.log(data);
  return {
    id: data.id,
    firstName: data.firstName,
    lastName: data.lastName,
    userEmail: data.userEmail,
    userPhoto: data.profileImage,
    userPhotoType: data.profileImageType,
    roleName: data.roles?.[0]?.roleName || "",
  };
};

const formatUpdateUserData = (data) => {
  alert(JSON.stringify(data, null, 2));
  return {
    id: data.id,
    firstName: data.firstName,
    lastName: data.lastName,
    userEmail: data.userEmail,
    roles: [{ id: null, roleName: data.roleName }],
  };
};
const usersSearch = {
  field: "userEmail",
  label: "Search by email...",
};

const headProductsCells = [
  {
    id: "id",
    numeric: false,
    disablePadding: true,
    label: "ID",
    width: "50px",
  },
  {
    id: "name",
    numeric: true,
    disablePadding: false,
    label: "Name",
    width: "100px",
  },
  {
    id: "price",
    numeric: true,
    disablePadding: false,
    label: "Price",
    width: "100px",
  },
  {
    id: "brandName",
    numeric: true,
    disablePadding: false,
    label: "BrandName",
    width: "100px",
  },
  {
    id: "origin",
    numeric: true,
    disablePadding: false,
    label: "Origin",
    width: "100px",
  },
  {
    id: "category",
    numeric: true,
    disablePadding: false,
    label: "Category",
    width: "100px",
  },
  {
    id: "beekeeperId",
    numeric: true,
    disablePadding: false,
    label: "BeeKeeper ID",
    width: "100px",
  },
  {
    id: "creationDate",
    numeric: true,
    disablePadding: false,
    label: "Creation Date",
    width: "50px",
  },
];

const formatDate = (date) => {
  if (!date) return "";

  return new Date(date).toLocaleString("en-GB", {
    day: "2-digit",
    month: "short",
    year: "numeric",
    hour: "2-digit",
    minute: "2-digit",
    hour12: false,
  });
};

const formatProducts = (products) => {
  return products.map((product) => ({
    id: product.id,
    name: product.name,
    price: product.price,
    brandName: product.brandName,
    origin: product.origin,
    category: product.category?.name || "",
    beekeeperId: product.beekeeperId,
    creationDate: formatDate(product.createdAt),
  }));
};

const formatProductsList = (products) => {
  console.log(products);
  return products.map((product) => ({
    id: product.id,
    name: product.name,
    category: product.category?.name || "",
    description: product.description,
    price: product.price,
    stockQuantity: product.stockQuantity,
    weightInGrams: product.weightInGrams,
    origin: product.origin,
    brandName: product.brandName,
    active: product.active,
    image: product.productImage,
    imageType: product.productImageType,
  }));
};

const formatProductData = (product) => {
  return {
    ...(product.id != null && { id: product.id }),
    name: product.name,
    category: product.category,
    description: product.description,
    price: Number(product.price),
    stockQuantity: Number(product.stockQuantity),
    weightInGrams: Number(product.weightInGrams) || 0,
    origin: product.origin,
    brandName: product.brandName,
    active: product.active,
    imagePath: product.imagePath || product.image || "",
    beekeeperId: Number(product.beekeeperId),
  };
};

const formatNewProductData = (product) => {
  return {
    name: product.name,
    category: product.category,
    description: product.description,
    price: Number(product.price),
    stockQuantity: Number(product.stockQuantity),
    weightInGrams: Number(product.weightInGrams) || 0,
    origin: product.origin,
    brandName: product.brandName,
    active: product.active,
    imagePath: "/home/honey3.jpg",
    beekeeperId: Number(product.beekeeperId),
  };
};

const productsTitle = "Products";

const productsSearch = {
  field: "name",
  label: "Search by name...",
};
export {
  homeCard,
  homeCards,
  homeCardsSmall,
  homeCardsHoneyProcess,
  contactCards,
  adminSidebar,
  sellerSidebar,
  customerSidebar,
  usersTableData,
  headUsersCells,
  usersTitle,
  formatUsers,
  formatUpdateUserData,
  usersSearch,
  headProductsCells,
  formatProducts,
  productsTitle,
  productsSearch,
  formatUserData,
  formatProductsList,
  formatProductData,
  formatNewProductData,
};
