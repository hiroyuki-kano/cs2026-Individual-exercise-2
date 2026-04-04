<script lang="ts">
  //アプリケーション全体のレイアウトを管理するコンポーネント
  import { user, setLogout } from '$lib/stores/auth.svelte';
  import { goto } from '$app/navigation';
  //本レイアウトにはめ込まれるページコンポーネントをchildrenとして受け取る
  const { children } = $props();
</script>

<svelte:head>
  <!-- headタグに挿入するコンテンツを設定 -->
  <!-- CSS変数を設定しているCSSファイルを読み込み -->
  <link rel="stylesheet" href="/styles.css" />
</svelte:head>

<div class="app">
  <header>
    {#if user.username}
      <div class="user-info">
        <span>ログインユーザー：{user.username}</span>
        <button
          onclick={() => {
            setLogout();
            goto('/login');
          }}>ログアウト</button
        >
      </div>
    {/if}
  </header>

  <main>
    {@render children()}
  </main>
</div>

<style>
  .app {
    min-height: 100vh;
  }

  header {
    padding: 1rem;
    border-bottom: 1px solid #777;
    display: flex;
    flex-direction: row;
    justify-content: flex-end;
  }

  button {
    background-color: var(--secondary-color);
    color: white;
    border: none;
    padding: 0.5rem 1rem;
    border-radius: 4px;
    cursor: pointer;
  }

  button:hover {
    opacity: 0.9;
  }

  main {
    padding: 1rem;
  }
</style>
