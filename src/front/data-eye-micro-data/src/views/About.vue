<template>
  <div class="about">
    <data-source-list />
  </div>
</template>
<script>
import HelloWorld from "@/components/HelloWorld";
import DataSourceIndex from "@/views/data-source/DataSourceIndex";
import DataSourceList from "@/views/data-source/DataSourceList";
export default {
  name: 'About',
  components: {
    DataSourceList,
    DataSourceIndex
  },
  data(){
    return{h1:"This is an about page"}
  },
  mounted(){
    this.init();
  },
  methods:{
    init(){

    }
  },
  watch:{

  }
}
</script>
