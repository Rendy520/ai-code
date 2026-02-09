<template>
  <a-layout-footer class="footer">
    <div class="footer-content">
      <p class="copyright">
        <a
          target="_blank"
          rel="noopener noreferrer"
          class="author-link"
        >
          程序员小帅开发
        </a>
      </p>
    </div>
  </a-layout-footer>
</template>

<script setup lang="ts">
// 无需额外的响应式数据
</script>

<style scoped>
.footer {
  background: #fafafa;
  text-align: center;
  padding: 16px;
  margin-top: 40px;
  border-top: 1px solid #f0f0f0;
}

.copyright {
  margin: 0;
  color: #999;
  font-size: 13px;
}
</style>
