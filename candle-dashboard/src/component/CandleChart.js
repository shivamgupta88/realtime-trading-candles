import React from 'react';
import { Chart } from 'react-chartjs-2';
import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  TimeScale,
  Title,
  Tooltip,
  Legend
} from 'chart.js';
import { CandlestickController, CandlestickElement } from 'chartjs-chart-financial';

ChartJS.register(
  CategoryScale,
  LinearScale,
  TimeScale,
  Title,
  Tooltip,
  Legend,
  CandlestickController,
  CandlestickElement
);

const CandleChart = ({ candles }) => {
  const data = {
    datasets: [{
      label: 'Price',
      data: candles.map((candle, i) => {
        return {
          x: i + 1,
          o: candle.open,
          h: candle.high,
          l: candle.low,
          c: candle.close
        };
      }),
      color: {
        up: 'green',
        down: 'red',
        unchanged: 'gray'
      },
      borderColor: {
        up: 'green',
        down: 'red',
        unchanged: 'gray'
      }
    }]
  };

  const options = {
    responsive: true,
    maintainAspectRatio: false,
    plugins: {
      legend: { display: false },
      title: { display: false },
      tooltip: {
        callbacks: {
          label: function(ctx) {
            const d = ctx.raw;
            return [
              'Open: ' + d.o.toFixed(2),
              'High: ' + d.h.toFixed(2),
              'Low: ' + d.l.toFixed(2),
              'Close: ' + d.c.toFixed(2)
            ];
          }
        }
      }
    },
    scales: {
      x: {
        type: 'linear',
        grid: { color: '#ddd' },
        ticks: { color: '#666' }
      },
      y: {
        beginAtZero: false,
        grid: { color: '#ddd' },
        ticks: { color: '#666' }
      }
    }
  };

  return (
    <div style={{ height: '90vh', width: '100%' }}>
      <Chart type='candlestick' data={data} options={options} />
    </div>
  );
};

export default CandleChart;
