import Card from "react-bootstrap/Card";
import "./HomeCardSmall.css";

const HomeCardSmall = (card) => {
  return (
    <Card className="cardsmall">
      <Card.Img className="imgsmall" variant="top" src={card.img} />
      <Card.Body className="bodysmall">
        <Card.Title className="titlesmall">{card.title}</Card.Title>
        {card.link && (
          <a href={card.link}>
            <button className="buttonsmall">Go Shopping</button>
          </a>
        )}
      </Card.Body>
    </Card>
  );
};

export default HomeCardSmall;
