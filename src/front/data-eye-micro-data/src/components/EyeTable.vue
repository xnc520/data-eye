<template>
  <div style="margin-top: 5px;">
    <div v-if="isShowSelectDate"
         style="border-top: lightskyblue solid 1px;text-align: right;font-family: '微软雅黑 Light';font-size: small">
      <span>{{ data.takeUpTime }}</span>
      <span v-if="data.total!=null">,查询{{ data.total }}条数据</span>
    </div>
    <el-table v-loading="loading"
              :fit="true"
              :data="this.data.data"
              @row-dblclick="rowDbClick"
              border style="width: 100%;height: 300px"
              row-key="id" highlight-current-row>
      <el-table-column type="index" width="50"/>
      <el-table-column v-for="(column,index) in this.data.columns" :prop="column" :label="this.data.fixColumns[index]"
                       show-overflow-tooltip/>
      <el-table-column v-if="allowOpr" fixed="right" label="操作" width="140">
        <template #default="scope">
          <el-button link type="primary" size="small" v-for="button in this.buttons">
            <router-link v-if="button.delete==false" :to="{path:button.router,query:{id:scope.row.id,edit:button.edit}}">
              {{button.name}}
            </router-link>
            <Delete  v-if="button.delete==true" > {{button.name}}</Delete>
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination v-if="isNeedPage" layout="prev, pager, next" :total="this.data.total"/>
  </div>
</template>

<script>
import axios from "axios";

export default {
  name: 'EyeTable',
  props: {
    isNeedPage: Boolean,
    isShowSelectDate: Boolean,
    params: Object,
    url: String,
    tableHeader: Object,
    allowOpr:Boolean,
    buttons:Array
  },

  data() {
    return {
      loading: false,
      data: {
        data: null,
        columns: [],
        total: null,
        fixColumns: [],
        takeUpTime: null
      }
    }
  },
  created() {
    this.init();
  },
  methods: {
    init() {
      this.loading = true;
      console.info(this.url)
      axios.post(this.url, this.params).then(res => {
        this.loading = false;
        if (res.data.code != 1) {
          alert(res.data.message);
          return
        }
        this.data = res.data.data
        console.info(this.data)
        if (res.data.data.columns) {
          this.data.fixColumns = this.data.columns;
        } else {
          this.data.columns=[]
          this.data.fixColumns=[]
          for (const key in this.tableHeader) {
            this.data.columns.push(key)
            this.data.fixColumns.push(this.tableHeader[key])
          }
        }
      }).catch(res => {
        this.loading = false;
      });
    },
    rowDbClick(row,column,event){
      this.$store.dataSourceId=row.id;
      this.$router.push("/microData");
    }
  }
}
</script>

<style scoped>

</style>
