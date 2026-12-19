import logo from './logo.svg';
import './App.css';
import React from 'react';
import ShowFilms from './ShowFilms';
import AddFilm from './AddFilm';

class App extends React.Component {
  constructor(props){
    super(props);
    this.state= {
      films:[{
      id: 1,
      title: "Noce i dnie",
  }, {
      id: 2,
      title: "Pan Tadeusz",
  },
  {
    id: 3,
    title: "Krzyżacy",
}]
    }
  }  
  
  
    
      addFilm = (film) => {
        this.setState(state => {
            var list = state.films;
            var id = list.length + 1;
            list.push({
                id: id,
                title: film.title
            })
            return { films: list };
        })
    }

render(){
  return (<div>
  <ShowFilms films={this.state.films}/>
  <AddFilm addFilmMethod={this.addFilm}/>
  </div>);
}

}

export default App;
