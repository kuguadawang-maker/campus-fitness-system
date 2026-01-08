<template>
  <div class="navbar-container" :style="navbarStyle">
    <!-- 动态背景粒子效果 -->
    <div class="navbar-bg-particles">
      <div v-for="n in 15" :key="n" class="particle" :style="particleStyle(n)"></div>
    </div>
    
    <div class="navbar-content">
      <!-- 左侧Logo和系统名称 -->
      <div class="navbar-left">
        <div class="logo-container">
          <div class="logo-icon">
            <svg viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path d="M12 2L13.09 8.26L20 9L14.55 13.47L16.18 20L12 16.77L7.82 20L9.45 13.47L4 9L10.91 8.26L12 2Z" fill="currentColor"/>
            </svg>
          </div>
          <div class="system-name">
            <h2>AI校园体测系统</h2>
            <p>大学生体质健康检测平台</p>
          </div>
        </div>
        
        <!-- 主要功能菜单 -->
        <div class="main-menu">
          <el-menu
            :default-active="activeMenu"
            mode="horizontal"
            background-color="transparent"
            text-color="rgba(255, 255, 255, 0.8)"
            active-text-color="#ffffff"
            @select="handleMenuSelect"
            class="horizontal-menu"
          >
            <el-menu-item index="/home">
              <el-icon><HomeFilled /></el-icon>
              首页
            </el-menu-item>
            <el-menu-item index="/menu">
              <el-icon><Picture /></el-icon>
            菜单管理
            </el-menu-item>

            <el-menu-item index="/qa">
              <el-icon><Picture /></el-icon>
            智能问答
            </el-menu-item>

            <!-- <el-menu-item index="/videoPredict">
              <el-icon><VideoPlay /></el-icon>
              视频检测
            </el-menu-item> -->
            <!-- <el-menu-item index="/cameraPredict">
              <el-icon><Camera /></el-icon>
              摄像检测
            </el-menu-item> -->
            <el-sub-menu index="records">
              <template #title>
                <el-icon><Document /></el-icon>
               个人中心
              </template>
              <el-menu-item index="/imgRecord" style="color: #303133;">图片记录</el-menu-item>
              <!-- <el-menu-item index="/videoRecord" style="color: #303133;">视频记录</el-menu-item> -->
              <!-- <el-menu-item index="/cameraRecord" style="color: #303133;">摄像记录</el-menu-item> -->
            </el-sub-menu>
            <el-menu-item v-if="userInfo.role === 'admin'" index="/usermanage">
              <el-icon><User /></el-icon>
              用户管理
            </el-menu-item>
          </el-menu>
        </div>
      </div>
      
      <!-- 右侧用户信息和功能 -->
      <div class="navbar-right">
        <!-- 背景颜色调节 -->
        <div class="color-picker-container">
          <el-tooltip content="调节背景颜色" placement="bottom">
            <el-color-picker
              v-model="bgColor"
              :predefine="predefineColors"
              @change="onBgColorChange"
              size="small"
            />
          </el-tooltip>
        </div>
        
        <!-- 用户信息下拉菜单 -->
        <el-dropdown @command="handleCommand" class="user-dropdown">
          <div class="user-info">
            <!-- 添加头像显示 -->
            <div class="user-avatar" v-if="userInfo.avatar">
              <img :src="userInfo.avatar" alt="用户头像" />
            </div>
            <el-icon v-else><UserFilled /></el-icon>
            <span class="user-name">{{ userInfo.name || userInfo.username }}</span>
            <el-icon><ArrowDown /></el-icon>
          </div>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item command="personal">
                <el-icon><User /></el-icon>
                个人中心
              </el-dropdown-item>
              <el-dropdown-item command="settings">
                <el-icon><Setting /></el-icon>
                系统设置
              </el-dropdown-item>
              <el-dropdown-item divided command="logout">
                <el-icon><SwitchButton /></el-icon>
                退出登录
              </el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, reactive, onMounted, onUnmounted, watch } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { ElMessage, ElMessageBox } from 'element-plus';
import { 
  User, 
  Setting, 
  SwitchButton, 
  ArrowDown, 
  HomeFilled,
  Picture,
  VideoPlay,
  Camera,
  Document,
  UserFilled
} from '@element-plus/icons-vue';
import { storeToRefs } from 'pinia';
import { useUserInfo } from '/@/stores/userInfo';
import { Session } from '/@/utils/storage';
import request from '/@/utils/request';

// 定义变量
const router = useRouter();
const route = useRoute();
const stores = useUserInfo();
const { userInfos } = storeToRefs(stores);

// 用户信息
const userInfo = reactive({
  username: '',
  name: '',
  role: '',
  avatar: '' // 添加头像字段
});

// 当前激活菜单
const activeMenu = ref('/home');

// 背景颜色相关 - 修改默认颜色为 #DD098F
const bgColor = ref('#DD098F');
const predefineColors = ref([
  '#DD098F', // 粉色系
  '#1a1a2e', // 深蓝
  '#16213e',
  '#0f3460',
  '#533483',
  '#1e3a5f',
  '#2c3e50'
]);

// 粒子动画相关
const particles = ref<Array<{x: number, y: number, size: number, speed: number}>>([]);

// 计算导航栏样式 - 修改渐变颜色
const navbarStyle = computed(() => {
  return {
    background: `linear-gradient(135deg, ${bgColor.value} 0%, #0f3460ff 100%)`,
    'box-shadow': '0 4px 20px 0 rgba(0, 0, 0, 0.1)'
  };
});

// 粒子样式
const particleStyle = (index: number) => {
  if (!particles.value[index]) return {};
  
  const particle = particles.value[index];
  return {
    left: `${particle.x}%`,
    top: `${particle.y}%`,
    width: `${particle.size}px`,
    height: `${particle.size}px`,
    animation: `float ${particle.speed}s infinite ease-in-out`
  };
};

// 初始化粒子
const initParticles = () => {
  for (let i = 0; i < 15; i++) {
    particles.value.push({
      x: Math.random() * 100,
      y: Math.random() * 100,
      size: Math.random() * 3 + 1,
      speed: Math.random() * 10 + 5
    });
  }
};

// 更新粒子位置
const updateParticles = () => {
  particles.value.forEach(particle => {
    particle.y -= 0.05;
    if (particle.y < -10) {
      particle.y = 110;
      particle.x = Math.random() * 100;
    }
  });
};

// 背景颜色变化处理
const onBgColorChange = (color: string) => {
  localStorage.setItem('navbar-bg-color', color);
};

// 菜单选择处理
const handleMenuSelect = (index: string) => {
  router.push(index);
};

// 下拉菜单命令处理
const handleCommand = (command: string) => {
  switch (command) {
    case 'personal':
      router.push('/personal');
      break;
    case 'settings':
      ElMessage.info('系统设置功能开发中');
      break;
    case 'logout':
      handleLogout();
      break;
  }
};

// 退出登录处理
const handleLogout = () => {
  ElMessageBox.confirm('确定要退出登录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    // 清除登录信息
    Session.clear();
    localStorage.removeItem('token');
    localStorage.removeItem('navbar-bg-color');
    
    // 重置用户信息
    Object.assign(userInfo, {
      username: '',
      name: '',
      role: '',
      avatar: ''
    });
    
    // 跳转到登录页
    router.push('/login');
    
    ElMessage.success('已成功退出登录');
  }).catch(() => {
    // 用户取消操作
  });
};

// 获取用户信息 - 简化版本，直接从store获取
const fetchUserInfo = async () => {
  try {
    // 从store获取基础信息
    userInfo.username = userInfos.value.userName;
    
    if (!userInfo.username) {
      console.warn('用户名不存在，无法获取用户信息');
      return;
    }
    
    // 直接从store获取用户信息，假设store中已经包含了完整的用户信息
    if (userInfos.value.name) {
      userInfo.name = userInfos.value.name;
    } else {
      userInfo.name = userInfo.username;
    }
    
    // 角色处理
    if (userInfos.value.role) {
      userInfo.role = userInfos.value.role;
    } else {
      userInfo.role = 'user';
    }
    
    // 头像处理 - 从store获取头像信息
    if (userInfos.value.avatar) {
      userInfo.avatar = userInfos.value.avatar;
    } else {
      // 如果没有头像，可以设置一个默认头像或者留空
      userInfo.avatar = '';
    }
    
    console.log('导航栏获取用户信息成功:', {
      name: userInfo.name,
      role: userInfo.role,
      avatar: userInfo.avatar
    });
    
  } catch (error) {
    console.error('获取用户信息失败:', error);
    // 使用默认信息
    userInfo.name = userInfo.username;
    userInfo.role = 'user';
    userInfo.avatar = '';
  }
};

// 监听用户信息变化，当个人中心更新头像后同步更新导航栏
watch(() => stores.userInfos, (newUserInfo) => {
  if (newUserInfo.userName && newUserInfo.userName !== userInfo.username) {
    fetchUserInfo();
  }
  // 同时监听头像变化
  if (newUserInfo.avatar !== userInfo.avatar) {
    userInfo.avatar = newUserInfo.avatar;
  }
}, { deep: true });

// 更新激活菜单
const updateActiveMenu = () => {
  activeMenu.value = route.path;
};

// 动画帧ID
let animationFrameId: number;

// 页面加载时
onMounted(() => {
  // 从本地存储获取背景颜色
  const savedColor = localStorage.getItem('navbar-bg-color');
  if (savedColor) {
    bgColor.value = savedColor;
  }
  
  // 初始化粒子
  initParticles();
  
  // 启动粒子动画
  const animate = () => {
    updateParticles();
    animationFrameId = requestAnimationFrame(animate);
  };
  animate();
  
  // 获取用户信息
  fetchUserInfo();
  
  // 设置当前激活菜单
  updateActiveMenu();
  
  // 监听路由变化
  router.afterEach(updateActiveMenu);
});

// 页面卸载时
onUnmounted(() => {
  if (animationFrameId) {
    cancelAnimationFrame(animationFrameId);
  }
});
</script>

<style scoped lang="scss">
.navbar-container {
  position: relative;
  height: 60px;
  width: 100%;
  overflow: hidden;
  z-index: 100;
  
  .navbar-bg-particles {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    pointer-events: none;
    
    .particle {
      position: absolute;
      background: rgba(255, 255, 255, 0.1);
      border-radius: 50%;
      opacity: 0.6;
    }
  }
  
  .navbar-content {
    position: relative;
    z-index: 2;
    display: flex;
    justify-content: space-between;
    align-items: center;
    height: 100%;
    padding: 0 20px;
    backdrop-filter: blur(10px);
    
    .navbar-left {
      display: flex;
      align-items: center;
      flex: 1;
      
      .logo-container {
        display: flex;
        align-items: center;
        margin-right: 40px;
        
        .logo-icon {
          width: 36px;
          height: 36px;
          margin-right: 12px;
          color: #ffffff; // 修改为白色，在粉色背景下更显眼
          display: flex;
          align-items: center;
          justify-content: center;
          background: rgba(255, 255, 255, 0.2); // 调整背景透明度
          border-radius: 8px;
          backdrop-filter: blur(5px);
        }
        
        .system-name {
          h2 {
            font-size: 18px;
            font-weight: 600;
            color: white;
            margin: 0;
            line-height: 1.2;
          }
          
          p {
            font-size: 12px;
            color: rgba(255, 255, 255, 0.8); // 提高副标题可见度
            margin: 0;
            line-height: 1;
          }
        }
      }
      
      .main-menu {
        flex: 1;
        
        .horizontal-menu {
          border: none;
          background: transparent;
          
          :deep(.el-menu-item) {
            height: 60px;
            line-height: 60px;
            border-bottom: 2px solid transparent;
            transition: all 0.3s ease;
            
            &:hover {
              background: rgba(255, 255, 255, 0.15);
              border-bottom-color: rgba(255, 255, 255, 0.4);
            }
            
            &.is-active {
              background: rgba(255, 255, 255, 0.2);
              border-bottom-color: #ffffff; // 修改激活状态边框为白色
            }
          }
          
          :deep(.el-sub-menu) {
            .el-sub-menu__title {
              height: 60px;
              line-height: 60px;
              border-bottom: 2px solid transparent;
              transition: all 0.3s ease;
              
              &:hover {
                background: rgba(255, 255, 255, 0.15);
                border-bottom-color: rgba(255, 255, 255, 0.4);
              }
            }
            
            &.is-active .el-sub-menu__title {
              border-bottom-color: #ffffff; // 修改激活状态边框为白色
            }
          }
        }
      }
    }
    
    .navbar-right {
      display: flex;
      align-items: center;
      gap: 15px;
      
      .color-picker-container {
        display: flex;
        align-items: center;
      }
      
      .user-dropdown {
        cursor: pointer;
        
        .user-info {
          display: flex;
          align-items: center;
          gap: 8px;
          padding: 4px 8px;
          border-radius: 8px;
          transition: all 0.3s ease;
          
          &:hover {
            background: rgba(255, 255, 255, 0.15);
          }
          
          // 添加头像样式
          .user-avatar {
            width: 32px;
            height: 32px;
            border-radius: 50%;
            overflow: hidden;
            border: 2px solid rgba(255, 255, 255, 0.4); // 增强边框可见度
            background: rgba(255, 255, 255, 0.2);
            display: flex;
            align-items: center;
            justify-content: center;
            
            img {
              width: 100%;
              height: 100%;
              object-fit: cover;
            }
          }
          
          .user-name {
            color: white;
            font-size: 14px;
          }
        }
      }
    }
  }
}

@keyframes float {
  0%, 100% {
    transform: translateY(0) translateX(0);
  }
  50% {
    transform: translateY(-10px) translateX(5px);
  }
}

// 响应式设计
@media (max-width: 1200px) {
  .navbar-container {
    .navbar-content {
      .navbar-left {
        .main-menu {
          :deep(.el-menu--horizontal) {
            .el-menu-item,
            .el-sub-menu .el-sub-menu__title {
              span:not(.el-icon) {
                display: none;
              }
              
              .el-icon {
                margin-right: 0;
              }
            }
          }
        }
      }
    }
  }
}

@media (max-width: 768px) {
  .navbar-container {
    height: auto;
    min-height: 60px;
    
    .navbar-content {
      flex-direction: column;
      padding: 10px;
      
      .navbar-left {
        width: 100%;
        justify-content: space-between;
        margin-bottom: 10px;
        
        .logo-container {
          margin-right: 20px;
          
          .system-name {
            h2 {
              font-size: 16px;
            }
            
            p {
              display: none;
            }
          }
        }
        
        .main-menu {
          flex: none;
        }
      }
      
      .navbar-right {
        width: 100%;
        justify-content: flex-end;
        
        .user-dropdown {
          .user-info {
            .user-name {
              display: none;
            }
            
            // 移动端头像调整
            .user-avatar {
              width: 28px;
              height: 28px;
            }
          }
        }
      }
    }
  }
}
</style>