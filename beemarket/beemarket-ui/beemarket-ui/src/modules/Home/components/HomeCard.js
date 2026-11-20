import Card from "react-bootstrap/Card";
import "./HomeCard.css";

const HomeCard = (card) => {
  return (
    <div className="card">
      <Card>
        {card.img && <Card.Img className="img" variant="top" src={card.img} />}
        <Card.Body className="body">
          {card.title && (
            <Card.Title className="title">{card.title}</Card.Title>
          )}
          {card.text && <Card.Text className="text">{card.text}</Card.Text>}
          {card.link && (
            <a href={card.link}>
              <button className="hcbutton">More Details</button>
            </a>
          )}
        </Card.Body>
      </Card>
    </div>
  );
};

export default HomeCard;
