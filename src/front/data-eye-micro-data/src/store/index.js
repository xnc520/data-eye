import { createStore } from 'vuex'

export default createStore({
  state: {
    //{meta: "表", caption: "depts", value: "depts", score: 100}
    tablesTips:[],
    dataSourceId:''
  },
  getters:{
    tablesTips(state){
     return  state.tablesTips;
    },
    dataSourceId(state){
      return  state.dataSourceId;
    },
  },
  mutations: {
    changeDataSourceId(state,dataSourceId){
      state.dataSourceId=dataSourceId;
    },
    changeTablesTips(state,ss){
      state.tablesTips=[]
      if(ss==null){
        return;
      }
      for (const d of ss) {
        const tables = d.tableNames;
        if(tables == null){
          continue
        }
        for (const tableName of tables) {
          state.tablesTips.push({meta: "表", caption: d.schemaName+"."+tableName, value: tableName, score: 100});
        }
      }

    }
  },
  actions: {
    changeTablesTips(state,tables){

      return [];
    }
  },
  modules: {
  }
})
