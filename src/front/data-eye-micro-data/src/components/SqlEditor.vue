<template>
  <div>
    <div style="border-bottom: lightskyblue solid 1px;margin-bottom: 5px">
      <el-row style="margin-bottom: 5px">
        <el-col :span="8">
          <el-input type="input" placeholder="请输入微数据名称" v-model="this.microDataName"></el-input>
        </el-col>
        <el-col :span="8">
          <el-button @click="executeSql">执行</el-button>
          <el-button @click="formatSql">格式化</el-button>
          <el-button @click="saveSql">保存</el-button>
        </el-col>
        <el-col :span="8"></el-col>
      </el-row>
    </div>

    <VAceEditor v-model:value="data.sqlText"
                @init="this.initEditor" lang="sql"
                :theme="data.aceConfig.theme"
                :options="data.aceConfig.options"
                :readonly="data.aceConfig.readOnly" style="height:300px"
                class="ace-editor"/>
    <EyeTable v-if="data.forceRerender"
              url="microData/execute"
              :isNeedPage="false"
              :isShowSelectDate="true"

              :params="{dataSourceId: this.sourceId, sqlText: this.data.sqlText}"
    ></EyeTable>
  </div>
</template>

<script>

import {VAceEditor} from 'vue3-ace-editor';

import "ace-builds/webpack-resolver";
import 'ace-builds/src-noconflict/mode-sql';
import 'ace-builds/src-noconflict/theme-chrome';
import 'ace-builds/src-noconflict/ext-language_tools'
import {format} from 'sql-formatter';
import EyeTable from "@/components/EyeTable";
import {useStore} from "vuex"
import { ElMessage } from 'element-plus'
export default {
  name: 'SqlEditor',
  props: {
    sourceId: String
  },
  data() {
    return {
      microDataName:'',
      data: {
        forceRerender: false,
        params: {},
        sqlText: format("select * from v5.cap_form_definition "),
        aceConfig: {
          lang: 'sql', //解析json
          theme: 'xcode', //主题
          arr: [
            /*所有主题*/
            "ambiance",
            "chaos",
            "chrome",
            "clouds",
            "clouds_midnight",
            "cobalt",
            "crimson_editor",
            "dawn",
            "dracula",
            "dreamweaver",
            "eclipse",
            "github",
            "gob",
            "gruvbox",
            "idle_fingers",
            "iplastic",
            "katzenmilch",
            "kr_theme",
            "kuroir",
            "merbivore",
            "merbivore_soft",
            "monokai",
            "mono_industrial",
            "pastel_on_dark",
            "solarized_dark",
            "solarized_light",
            "sqlserver",
            "terminal",
            "textmate",
            "tomorrow",
            "tomorrow_night",
            "tomorrow_night_blue",
            "tomorrow_night_bright",
            "tomorrow_night_eighties",
            "twilight",
            "vibrant_ink",
            "xcode",
          ],
          readOnly: false, //是否只读
          options: {
            enableBasicAutocompletion: true,
            enableSnippets: true,
            enableLiveAutocompletion: true,
            tabSize: 2,
            showPrintMargin: false,
            fontSize: 13
          }
        }
      }
    }
  },
  components: {
    VAceEditor,
    EyeTable
  },
  methods: {
    initEditor: function (editor) {
      const store = useStore();

      require('brace/mode/html')
      require('brace/mode/javascript')
      require('brace/mode/less')
      require('brace/theme/chrome')
      require('brace/snippets/javascript')
      //meta 描述， caption 显示的名称；value 插入的值；score 权重（数值越大，提示越靠前）；
      //[{meta: "表", caption: "depts", value: "depts", score: 100}]

      let tipsData = store.getters['tablesTips']
      console.info(tipsData)
      debugger
      let tipsCompleter = {
        getCompletions: (editor, session, pos, prefix, callback) => {
          callback(null, tipsData)
        }
      }
      editor.completers.push(tipsCompleter);
    },
    executeSql() {
      this.data.forceRerender = false;
      this.$nextTick(() => {
        // 在 DOM 中添加 my-component 组件
        this.data.forceRerender = true;
      });
    },
    formatSql() {
      this.data.sqlText = format(this.data.sqlText);
    },
    saveSql() {
      if(this.microDataName==null||this.microDataName==''){
        ElMessage({
          message: '微数据名称必填',
          type: 'error',
        });
      }
    }
  }
}
</script>

<style scoped>

</style>
