<template>
  <div class="common-layout">
    <el-container>
      <el-header>
        <EyeHeader active="2"></EyeHeader>
      </el-header>
      <el-container>
        <el-main>
          <el-row>
            <el-col span="1">
              <el-button type="primary" size="small" @click="addDataSource">
                新建数据源
              </el-button>
            </el-col>
            <el-col span="23"></el-col>
          </el-row>
          <EyeTable url="dataSource/page"
                    :isNeedPage="true"
                    :isShowSelectDate="false"
                    :params="{currentPage:1,pageSize:5}"
                    :allowOpr="true"
                    :buttons="[
                        {name:'编辑',router:'/dataSourceIndex',edit:true,delete:false},
                        {name:'详情',router:'/dataSourceIndex',edit:false,delete:false},
                        {name:'删除',delete:true}]"
                    :table-header="{id:'id',name:'数据源名称',createDate:'创建时间'
                    ,createUserId:'创建人',updateDate:'修改时间',updateUserId:'修改人'}">

          </EyeTable>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script>
import EyeHeader from "../../components/EyeHeader.vue";
import EyeTable from "@/components/EyeTable";

export default {
  name: "DataSourceList",
  props: {},
  components: {EyeTable, EyeHeader},
  data() {
    return {}
  },
  methods: {
    addDataSource() {
      this.$router.push('/dataSourceIndex')
    }
  }
}
</script>
<style lang="css" scoped>
.common-layout {
  border: lightskyblue solid 1px;
  height: auto;
  min-height: 718px;
  margin: 5px 5px 5px 5px;
}
</style>
