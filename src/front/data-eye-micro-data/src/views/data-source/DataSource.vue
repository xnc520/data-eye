<template>
  <div style="border-bottom: lightskyblue solid 1px;margin-bottom: 3px;" v-if="this.show">
    <el-icon v-if="index>0&&oprType!='browse'" style="cursor: pointer" @click="this.show=false">
      <Delete/>
    </el-icon>
    <el-row>
      <el-col :span="8">
        <el-form-item label="数据原名称">
          <el-select v-model="form.dbType" placeholder="数据库类型" @change="fieldChange($event)" :disabled="oprType=='browse'">
            <el-option
                v-for="item in types"
                :key="item.id"
                :label="item.name"
                :value="item.id"></el-option>
          </el-select>
        </el-form-item>
      </el-col>
      <el-col :span="16">
        <el-form-item label="地址">
          <el-input v-model="form.url" @change="fieldChange($event)" :disabled="oprType=='browse'"/>
        </el-form-item>
      </el-col>
    </el-row>
    <el-row>
      <el-col :span="8">
        <el-form-item label="模式（schemaName） ">
          <el-input v-model="form.schemaName" @change="fieldChange($event)" :disabled="oprType=='browse'"/>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="用户名">
          <el-input v-model="form.dbUserName" @change="fieldChange($event)" :disabled="oprType=='browse'"/>
        </el-form-item>
      </el-col>
      <el-col :span="8">
        <el-form-item label="密码">
          <el-input type="password" v-model="form.dbUserPassword" @change="fieldChange($event)" show-password :disabled="oprType=='browse'"/>
        </el-form-item>
      </el-col>
    </el-row>
  </div>
</template>

<script lang="js">
import {Delete} from '@element-plus/icons-vue'

export default {
  name: "DataSource",
  props: {
    index: String,
    data:Object,
    oprType:String
  },
  components: {Delete},
  data() {
    return {
      show:true,
      types:[{id:0,name:'Mysql'},{id:1,name:'csv/json'},{id:2,name:'oracle'},{id:3,name:'SqlServer'},
        {id:4,name:'PostgreSQL'},{id:5,name:'Flink'},{id:6,name:'MongoDB'},{id:7,name:'ES'},{id:7,name:'Memory（对象）'},
        {id:8,name:'KingbaseES'},{id:9,name:'神通数据库'},{id:10,name:'DM'}
      ],
      form: {
        dbType: '',
        url: '',
        dbUserName: '',
        dbUserPassword: '',
        schemaName: '',
      }
    }
  },
  created() {
    this.form=this.data?this.data:this.form;
  },
  methods: {
    fieldChange(e) {
      this.$emit('fieldChange', this.index, this.form);
    }
  }

}
</script>
<style lang="css" scoped>
.common-layout {
  border: lightskyblue solid 1px;
  height: 738px;
}
</style>
