import React, { useState, useEffect } from 'react';
import './App.css';
import CandleChart from './component/CandleChart';
import websocketService from './services/websocketService';

function App() {
  const [candles, setCandles] = useState([]);

  useEffect(() => {
    websocketService.connect((newCandle) => {
      setCandles(prev => {
        const updated = [...prev, newCandle];
        return updated.slice(-50);
      });
    });

    return () => {
      websocketService.disconnect();
    };
  }, []);

  return (
    <div className="App">
      {candles.length > 0 ? (
        <CandleChart candles={candles} />
      ) : (
        <div className="waiting">
          Waiting for data
        </div>
      )}
    </div>
  );
}

export default App;