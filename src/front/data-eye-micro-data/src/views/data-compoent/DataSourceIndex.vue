<template>
    <div class="common-layout">
      <el-container>
        <el-header>
          <EyeHeader active="2"></EyeHeader>
        </el-header>
        <el-container>
          <el-main>

          </el-main>
        </el-container>
      </el-container>
    </div>
</template>

<script >
import EyeHeader from "../../components/EyeHeader.vue";
export default {
  name:"DataSourceIndex",
  props:{},
  components:{EyeHeader},
  data(){return {}},

}
</script>
<style lang="css" scoped>
.common-layout {
  border: lightskyblue solid 1px;
  height: 738px;
}
</style>
