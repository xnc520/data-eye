<template>
  <div class="SchemaTree">
    <el-input v-model="filterText" placeholder="请输入表名"/>
    <el-tree :data="data"
             ref="unitTree"
             :default-expand-all="true"
             @node-click="handleNodeClick"
             :filter-node-method="filterNode"
             @node-contextmenu="rightClick">
      <template #default="scope">
        <div class="custom-node">
          <el-icon v-if="scope.node.isLeaf">
            <Grid/>
          </el-icon>
          <span>{{ scope.node.label }}</span>
        </div>
      </template>
    </el-tree>
  </div>


  <el-dialog v-model="table.isShowTableDetail" :title="table.tableName">
    <EyeTable v-if="table.isShowTableDetail"
        url="microData/execute"
              :isNeedPage="false"
              :isShowSelectDate="false"
              :params="table.params"
    ></EyeTable>
  </el-dialog>

</template>

<script>
// @vue/component

import axios from "axios";
import {Grid} from '@element-plus/icons-vue'
import EyeTable from "@/components/EyeTable";
import { useStore } from "vuex";

export default {
  name: 'Schematree',
  components: {EyeTable, Grid},
  mixins: [],
  props: {
    sourceId:String
  },
  data() {
    return {
      loading:false,
      table: {
        isShowTableDetail: false,
        tableName: '',
        params:{}
      },
      data: [],
      filterText: '',
    }
  },
  computed: {},
  watch: {
    filterText(val) {
      if (val == '') {
        this.data = []
        this.init();
      } else {
        this.$refs.unitTree.filter(val);
        this.getFilterData()
      }
    }
  },
  created() {
    this.init();
  },

  methods: {
    init() {
      this.loading = true
      const store = useStore();
      axios.get("dataSource/schema/"+this.sourceId).then(res => {
        const ds = res.data.data;
        store.commit('changeTablesTips',ds);
        for (const d of ds) {
          const root = {label: d.schemaName};
          const tables = d.tableNames;
          const tbs = [];
          for (const tableName of tables) {
            tbs.push({label: tableName});
          }
          root.children = tbs;
          this.data.push(root);
          this.loading = false
        }
      }).then(res=>{
        this.loading = false;
      });

    },
    handleNodeClick() {

    },
    rightClick(e, node) {
      this.table.isShowTableDetail = true
      this.table.tableName = node.label;
      this.table.params ={dataSourceId:this.sourceId,sqlText:"select columnName,typeName,isNullable from metadata.columns where tableName='"+node.label+"' limit 1000"};
    },
    /**
     * @description: 递归遍历数据
     * @param {array} nodes
     */
    recursionNodes(childNodes) {
      const nodes = childNodes
      const result = []
      for (const item of nodes) {
        if (item.visible) {
          result.push(item.data)
        }
        if (item.childNodes && item.childNodes.length) {
          const tempResult = this.recursionNodes(item.childNodes)
          item.data.children = tempResult
        }
      }
      return result
    },
    /**
     * @description: 获取过滤后的数据
     */
    getFilterData() {
      if (this.filterText) {
        const rootData = this.$refs.unitTree.root
        if (rootData.visible) {
          //const childNodesStr = JSON.stringify(rootData.childNodes)
          // const childNodes = JSON.parse(rootData.childNodes)
          this.filterData = this.recursionNodes(rootData.childNodes)
          console.log(this.filterData)
        } else {
          console.log('暂无数据')
        }
      }
    },
    filterNode(value, data) {
      if (!value) {
        //这里过滤之后展开节点
        this.$nextTick(() => {
          for (let i = 0; i < this.$refs.unitTree.store._getAllNodes().length; i++) {
            this.$refs.unitTree.store._getAllNodes()[i].expanded = false;
          }
        });
        return true;
      }
      return data.label.indexOf(value) !== -1;
    },
  }
}


</script>

