import React from "react";
import "./Home.css";
import HomeCarousel from "./components/HomeCarousel";
import HomeCards from "./components/HomeCards";
import HomeCardsSmall from "./components/HomeCardsSmall";
import {
  homeCards,
  homeCardsSmall,
  homeCardsHoneyProcess,
} from "../../utils/IConstants";

const Home = () => {
  return (
    <>
      <div className="home-box">
        <div className="box1">
          <center>
            <HomeCarousel />
          </center>
        </div>
        <div className="box2">
          <center>
            <HomeCards cards={homeCards} />
          </center>
        </div>
      </div>
      <div className="home-box-1">
        <HomeCardsSmall cards={homeCardsSmall} />
      </div>
      <div className="home-box-2">
        <HomeCardsSmall cards={homeCardsHoneyProcess} />
      </div>
    </>
  );
};

export default Home;
