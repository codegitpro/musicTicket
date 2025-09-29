<template>
  <div style="color: #666; font-size: 14px">
    <div style="padding-bottom: 10px">
      <b>欢迎你！{{ user.nickname }}</b>
      <br />
    </div>
    <!-- <h1>小组成员</h1>
    <div class="container">
      <div class="member">
        <img src="../assets/onlysheep.jpg" alt="">
        <h2></h2>
        <p>职位：组长</p>
        <p>工作内容：
          负责分配小组任务，设计
          <span class="weight">数据库</span> 表结构搭建和
          <span class="weight">产品原型图</span>
          ，把控项目进度，带领组员一起完成项目。
        </p>
      </div>
      <div class="member">
        <img src="../assets/QQ图片20230720103644.jpg" alt="Member 2">
        <h2></h2>
        <p>职位：后端</p>
        <p>工作内容：
          协同后端成员开发对应的模块接口，
          编写<span class="weight">会馆管理</span>的后台接口和
          <span class="weight">订单管理</span>的后台接口。
        </p>
      </div>
      <div class="member">
        <img src="../assets/QQ图片20230720103651.jpg" alt="Member 3">
        <h2></h2>
        <p>职位：后端</p>
        <p>工作内容：
          协同后端成员开发对应的模块接口，
          <span class="weight">演唱会模块</span>后台的接口和
          <span class="weight">票务模块</span>后台的接口开发。
        </p>
      </div>
      <div class="member">
        <img src="../assets/QQ图片20230720103639.jpg" alt="Member 4">
        <h2></h2>
        <p>职位：测试</p>
        <p>工作内容：
          前期完成测试数据收集，中间编写测试报告，
          最后对产品的接口和模块进行
          <span class="weight">黑盒</span>和
          <span class="weight">白盒</span>测试。
        </p>
      </div>
      <div class="member">
        <img src="../assets/QQ图片20230720103648.jpg" alt="Member 5">
        <h2></h2>
        <p>职位：前端</p>
        <p>工作内容：
          和后端对接好接口，整理好前端的静态文件和样式，<span class="weight">美观页面</span>。
        </p>
      </div>
      <div class="member">
        <img src="../assets/QQ图片20230720103627.jpg" alt="Member 6">
        <h2></h2>
        <p>职位：前端</p>
        <p>工作内容：
          和后端对接好接口，将接口
          <span class="weight">数据渲染</span>
          到前端页面，对api接口请求进行编写。
        </p>
      </div>
    </div> -->
  </div>
</template>

<script>
export default {
  name: 'Home',
  data() {
    return {
      user: localStorage.getItem('user')
        ? JSON.parse(localStorage.getItem('user'))
        : {},
    }
  },
}
</script>
<style scoped>
body {
  font-family: Arial, sans-serif;
  margin: 0;
  padding: 0;
  background-color: #f2f2f2;
}

.container {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
}

h1 {
  text-align: center;
  color: #333;
}

.member {
  flex-basis: calc(33.33% - 20px);
  background-color: #fff;
  border-radius: 5px;
  padding: 20px;
  height: 300px;
  margin-bottom: 20px;
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
  display: flex;
  flex-direction: column;
  align-items: center;
}

.member img {
  width: 100px;
  height: 100px;
  border-radius: 50%;
  margin-bottom: 15px;
}

.member h2 {
  font-size: 18px;
  color: #333;
  margin-bottom: 5px;
}

.member p {
  font-size: 14px;
  color: #666;
  line-height: 25px;
}

.weight {
  font-weight: bold;
}
</style>
