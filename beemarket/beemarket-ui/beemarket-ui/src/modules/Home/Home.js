import React from "react";
import "./Home.css";
import HomeCarousel from "./components/HomeCarousel";
import HomeCards from "./components/HomeCards";
import HomeCard from "./components/HomeCard";
import HomeCardsSmall from "./components/HomeCardsSmall";
import beeKeeper from "../../asserts/home/beeKeeper.jpg";
import flowerBee from "../../asserts/home/flowerBee.jpg";

import {
  homeCard,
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
      <div className="home-box-3">
        <div className="box3">
          <img className="imgb" alt="" src={flowerBee} />
        </div>
        <div className="box4">
          <center>
            <div className="box4-title">{homeCard.title}</div>
            <div className="box4-text">{homeCard.text}</div>
            <div className="box4-text">{homeCard.text1}</div>
            <div className="box4-text">{homeCard.text2}</div>
          </center>
        </div>
        <div className="box5">
          <img className="imgb" alt="" src={beeKeeper} />
        </div>
      </div>
    </>
  );
};

export default Home;
