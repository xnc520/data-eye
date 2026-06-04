<template>
  <div class="common-layout">
    <el-container>
      <el-header>
        <EyeHeader active="2"></EyeHeader>
      </el-header>
      <el-container>
        <el-aside></el-aside>
        <el-main>
          <el-button-group>
            <el-button v-if="this.oprType!='browse'" @click="saveDataSource">保存</el-button>
          </el-button-group>

          <el-form :model="form" label-width="120px" style="margin-top: 5px;">
            <el-row>
              <el-col :span="12">
                <el-input type="hidden" v-model="form.id"></el-input>
                <el-form-item label="数据原名称">
                  <el-input v-model="form.name" placeholder="一个数据源可以链接多个数据库Schema"/>
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="默认数据源名称">
                  <el-input v-model="form.defaultSchema" placeholder="需要和配置的数据库Schema一致"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
          <DataSource :opr-type="this.oprType" v-if="this.showOne" @fieldChange="fieldChange" index="0"
                      :data="this.form.dataSourceVos[0]"/>
          <DataSource :opr-type="this.oprType" v-for="(c,index) in components" :key="c" @fieldChange="fieldChange"
                      :index="index+1" :data="this.form.dataSourceVos[index+1]"/>
          <div style="text-align: right">
            <el-icon v-if="this.oprType!='browse'" @click="addDataSource" style="cursor: pointer">
              <Plus/>
            </el-icon>
          </div>
        </el-main>
        <el-aside></el-aside>
      </el-container>
    </el-container>
  </div>
</template>

<script lang="js">
import EyeHeader from "../../components/EyeHeader.vue";
import DataSource from "@/views/data-source/DataSource";
import {h} from "vue";
import {Plus} from '@element-plus/icons-vue'
import axios from "axios";
import {useRouter} from 'vue-router';

export default {
  name: "DataSourceIndex",
  props: {},
  components: {DataSource, EyeHeader, Plus},
  data() {
    return {
      loading: false,
      showOne: false,
      oprType: 'isNew',
      conut: 0,
      components: [],
      form: {
        name: '',
        defaultSchema:'',
        dataSourceVos: []
      }
    }
  },
  render() {
    return h("div", this.count);
  },
  created() {
    if (this.$route.query && this.$route.query.id) {
      this.loading = true;
      axios.get("dataSource/" + this.$route.query.id).then(res => {
        this.loading = false;
        if (res.data.code != 1) {
          alert(res.data.message);
          return
        }

        this.form.name = res.data.data.name
        this.form.defaultSchema = res.data.data.defaultSchema
        this.form.id = res.data.data.id
        this.form.dataSourceVos = res.data.data.dataSourceVos
        this.showOne = true;
        this.oprType = this.$route.query.edit == 'true' ? 'edit' : 'browse'
        let i = 0;
        for (const dataSourceVo of this.form.dataSourceVos) {
          if (i++ === 0) {
            continue;
          }
          this.components.push(DataSource);
        }
      }).then(res => {
        this.loading = false;
      });
    } else {
      this.showOne = true;
    }

  },
  methods: {
    fieldChange(index, data) {
      this.form.dataSourceVos[index] = data;
      console.log(this.form.dataSourceVos);
    },
    increment() {
      this.count++;
    },
    addDataSource() {

      this.components.push(DataSource);
    },
    saveDataSource() {
      this.loading = true;
      if (this.form.id && this.form.id != '') {
        axios.put("dataSource/" + this.form.id, {
          name: this.form.name,
          defaultSchema: this.form.defaultSchema,
          dataSourceVos: this.form.dataSourceVos
        }).then(res => {
          this.loading = false;
          if (res.data.code != 1) {
            alert(res.data.message);
            return
          }
          alert("保存成功");
          this.$router.push('/dataSourceList')
        }).catch(res => {
        });
      } else {
        axios.post("dataSource/", {name: this.form.name, dataSourceVos: this.form.dataSourceVos}).then(res => {
          this.loading = false;
          if (res.data.code != 1) {
            alert(res.data.message);
            return
          }
          alert("保存成功");
          this.$router.push('/dataSourceList')
        }).catch(res => {
        });
      }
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
