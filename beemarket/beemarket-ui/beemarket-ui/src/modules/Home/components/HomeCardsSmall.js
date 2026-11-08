import "./HomeCardsSmall.css";
import HomeCardSmall from "./HomeCardSmall.js";
import CardGroup from "react-bootstrap/CardGroup";

const HomeCardsSmall = (props) => {
  return (
    <div>
      <CardGroup>
        {props.cards.map((card) => (
          <HomeCardSmall key={card.id} {...card} />
        ))}
      </CardGroup>
    </div>
  );
};

export default HomeCardsSmall;
