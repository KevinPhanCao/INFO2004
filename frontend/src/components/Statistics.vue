<template>
  <v-chart class="chart" :option="option" autoresize />
</template>

<script>
import { use } from 'echarts/core';
import { CanvasRenderer } from 'echarts/renderers';
import { PieChart } from 'echarts/charts';
import { BarChart } from 'echarts/charts';
import { GridComponent } from 'echarts/components'

import {
  TitleComponent,
  TooltipComponent,
  LegendComponent,
} from 'echarts/components';
import VChart from 'vue-echarts';
import { ref, defineComponent } from 'vue';

use([
  CanvasRenderer,
  PieChart,
  BarChart,
  GridComponent,
  TitleComponent,
  TooltipComponent,
  LegendComponent,
]);

export default {
  mounted() {
    this.generateChart()
  },
  components: {
    VChart,
  },
  props:{
    statistics_data:Object
  },data(){
    return {
      option:Object(),
    }
  },methods:{
    generateChart(){
      if (this.statistics_data.type=="pie"){
        this.option = {
          title: {
            text: this.statistics_data.name,
            left: 'left',
          },
          tooltip: {
            trigger: 'item',
            formatter: '{a} <br/>{b} : {c} ({d}%)',
          },
          series: [
            this.statistics_data
          ],
        };
      }
      if (this.statistics_data.type=="bar"){
        this.option = {
          title: {
            text: this.statistics_data.name,
            left: 'left',
          },
          tooltip: {
            trigger: 'item',
            formatter: '{a} <br/>{b} : {c} ({d}%)',
          },
          xAxis: {
            data: this.statistics_data.xAxis
          },
          yAxis: {},
          series: [
            {
              data: this.statistics_data.data,
              type: this.statistics_data.type,
              stack: 'x',
            },]
        };
      }
    }
  },watch:{
    'statistics_data.data'(newValue, oldValue){
      deep:true, this.generateChart()
    }
  }

};
</script>

<style scoped>

</style>
