  <template>
    <el-menu
        :default-active="active"
        class="el-menu-demo"
        mode="horizontal"
        @select="handleSelect"
        :router="true"
    >
      <el-menu-item index="/dataSourceList" indexPath="" >数据源</el-menu-item>
      <el-menu-item index="/microData" indexPath="" >微数据</el-menu-item>
      <el-menu-item index="/microComponentList" indexPath="" >微组件</el-menu-item>
      <el-menu-item index="/app" indexPath="" >微组件</el-menu-item>

<!--      <el-sub-menu index="2">
        <template #title>数据源</template>
        <el-menu-item index="/dataSourceIndex">新建数据源</el-menu-item>
        <el-menu-item index="/dataSourceList">我的数据源</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="3">
        <template #title>微数据</template>
        <el-menu-item index="/">新建微数据</el-menu-item>
        <el-menu-item index="/microDataList">我的微数据</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="4">
        <template #title>微组件</template>
        <el-menu-item index="/microComponentIndex">新建微组件</el-menu-item>
        <el-menu-item index="/microComponentList">我的微组件</el-menu-item>
      </el-sub-menu>
      <el-sub-menu index="5">
        <template #title>应用管理</template>
        <el-menu-item index="/shareAppList">我共享的应用</el-menu-item>
        <el-menu-item index="/app">应用管理配置</el-menu-item>
      </el-sub-menu>-->
    </el-menu>
</template>

<script>
export default {
  name: 'EyeHeader',
  props: {
    active: String
  },
  data(){
    return{}
  },
  methods:{
    handleSelect(a,b){
      console.info(a)
      console.info(b)
    },
  }
}
</script>

<style scoped>
.el-link {
  margin-right: 8px;
}
.el-link .el-icon--right.el-icon {
  vertical-align: text-bottom;
}
</style>
