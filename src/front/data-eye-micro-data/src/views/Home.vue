<template>
  <div class="common-layout">
    <el-container>
      <el-header style="border-bottom: lightskyblue solid 1px;height: 60px;">
        <EyeHeader active="1"></EyeHeader>
      </el-header>
      <el-container>
        <el-aside width="200px" style="border-right:  lightskyblue solid 1px; height: 680px">
          <Schematree :source-id="this.$store.dataSourceId"></Schematree>
        </el-aside>
        <el-container>
          <el-main>
            <SqlEditor :source-id="this.$store.dataSourceId"></SqlEditor>
          </el-main>

        </el-container>
        <el-aside width="200px" style="border-left:  lightskyblue solid 1px; height: 680px">
          <grid-layout
              :layout.sync="layout"
              :col-num="12"
              :row-height="30"
              :is-draggable="true"
              :is-resizable="true"
              :is-mirrored="false"
              :vertical-compact="true"
              :margin="[10, 10]"
              :use-css-transforms="true">

            <grid-item style="border: lightskyblue solid 1px;" v-for="item in layout"
                       :x="item.x"
                       :y="item.y"
                       :w="item.w"
                       :h="item.h"
                       :i="item.i"
                       :key="item.i">

            </grid-item>
          </grid-layout>
        </el-aside>
      </el-container>
    </el-container>
  </div>
</template>

<style scoped>
.common-layout {
  border: lightskyblue solid 1px;
  height: 738px;
}
</style>
<script>
// @ is an alias to /src
import HelloWorld from '@/components/HelloWorld.vue'
import EyeHeader from '@/components/EyeHeader.vue'
import Schematree from "@/components/SchemaTree.vue";
import SqlEditor from "@/components/SqlEditor.vue";
import EyeTable from "@/components/EyeTable";
import MicroDataCondition from "@/views/micro-data/MicroDataCondition";
import VueGridLayout from 'vue-grid-layout';
export default {
  name: 'Home',
  components: {
    MicroDataCondition,
    EyeTable,
    SqlEditor,
    Schematree,
    HelloWorld,
    EyeHeader,
    GridLayout: VueGridLayout.GridLayout,
    GridItem: VueGridLayout.GridItem
  },
  data() {
    return {sourceId:1,
      layout:[
          //x=第几列开始，y=第几行开始，w=占多少列，h=张多少行，i=div的ID
      {"x":0,"y":0,"w":12,"h":5,"i":"a"}/*,
        {"x":0,"y":6,"w":12,"h":5,"i":"b"},
        {"x":0,"y":12,"w":12,"h":5,"i":"c"},*/
    ],
      conditions:[]
    }
  },
  methods: {}
}
</script>
