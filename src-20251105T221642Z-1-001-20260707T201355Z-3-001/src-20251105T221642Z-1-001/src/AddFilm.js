
import './App.css';
import React from 'react';


class AddFilm extends React.Component {
    constructor(props) {
        super(props);
        this.state = {
            
                title:""
            
        }
    }

    onChange = (event) => {
        var value = event.target.value;
        
        this.setState({
            title: value
        })
    }

    add=()=>{
            this.props.addFilmMethod(this.state);
    }


  render(){
      return (<div>
          <input type="text" onChange={this.onChange}/>
          <button onClick={this.add} >Add</button>
      </div>)
  }


}

export default AddFilm;
