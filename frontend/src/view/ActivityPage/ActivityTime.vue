<template>
  <el-table
      :data="tableData3"
      style="width: 100%">
    <el-table-column
        prop="date"
        label="Date"
        width="150">
    </el-table-column>
    <el-table-column label="Delivery Info">
      <el-table-column
          prop="name"
          label="Name"
          width="120">
      </el-table-column>
      <el-table-column label="Address Info">
        <el-table-column
            prop="state"
            label="State"
            width="120">
        </el-table-column>
        <el-table-column
            prop="city"
            label="City"
            width="120">
        </el-table-column>
        <el-table-column
            prop="address"
            label="Address"
            width="300">
        </el-table-column>
        <el-table-column
            prop="zip"
            label="Zip"
            width="120">
        </el-table-column>
      </el-table-column>
    </el-table-column>
  </el-table>
</template>

<script>
export default {
  data() {
    return {
      tableData3: [{
        date: '2016-05-03',
        name: 'Tom',
        state: 'NSW',
        city: 'Sydney',
        address: 'No. 189, Grove St, NSW',
        zip: '2000'
      }, {
        date: '2019-05-02',
        name: 'Andrew',
        state: 'NSW',
        city: 'Syndey',
        address: '39, Lane st, NSW',
        zip: '2016'
      }, {
        date: '2023-04-04',
        name: 'Luke',
        state: 'VIC',
        city: 'Melbourne',
        address: '129, Lane St, Los Angeles',
        zip: '2188'
      }, {
        date: '2020-01-30',
        name: 'Gabriel',
        state: 'NSW',
        city: 'Sydney',
        address: '45, Tumbalong Boulevard, Los Angeles',
        zip: '1029'
      }, {
        date: '2020-01-31',
        name: 'Tony',
        state: 'NSW',
        city: 'Sydney',
        address: '9, Merry St, Los Angeles',
        zip: '2098'
      }, {
        date: '2023-05-06',
        name: 'Tyler',
        state: 'NSW',
        city: 'Sydney',
        address: '9, Grove St, Los Angeles',
        zip: '3097'
      }, {
        date: '2022-05-07',
        name: 'Eric',
        state: 'NSW',
        city: 'sydney',
        address: 'Darling St, Los Angeles',
        zip: '1036'
      }]
    }
  }
}
</script>