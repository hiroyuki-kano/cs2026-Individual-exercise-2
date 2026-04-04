<script lang="ts">
  //ログインページのコンポーネント
  import { user, setLoginStatus } from '$lib/stores/auth.svelte';
  import { goto } from '$app/navigation';
  import { onMount } from 'svelte';
  import { enhance } from '$app/forms';
  import type { SubmitFunction } from '@sveltejs/kit';

  //ログインページが読み込まれたときに実行される
  onMount(() => {
    if (user.username) {
      goto('/todos');
    }
  });

  //ログインフォーム送信後の処理
  const customEnhance: SubmitFunction = () => {
    return async ({ result }) => {
      if (result.type === 'success' && result.data) {
        setLoginStatus(result.data.username, result.data.token);
        //ログイン成功時は、/todosに遷移する
        goto('/todos');
      } else {
        alert((result as any).data.message);
      }
    };
  };
</script>

<div class="login-page">
  <div class="login-form">
    <h2>ログイン</h2>
    <form method="post" use:enhance={customEnhance}>
      <div>
        <label for="username">ユーザー名：</label>
        <input type="text" id="username" name="username" required />
      </div>
      <div>
        <label for="password">パスワード：</label>
        <input type="password" id="password" name="password" required />
      </div>
      <button type="submit">ログイン</button>
    </form>
  </div>
</div>

<style>
  .login-page {
    max-width: 800px;
    margin: 0 auto;
    padding: 2rem;
  }
  form {
    border: 0px;
    box-shadow: none;
  }

  .login-form {
    max-width: 400px;
    margin: 2rem auto;
    padding: 2rem;
    border: 1px solid #ccc;
    border-radius: 8px;
  }

  form > div {
    margin: 1rem 0;
  }

  label {
    display: block;
    margin-bottom: 0.5rem;
  }

  input {
    width: 100%;
    padding: 0.5rem;
    border: 1px solid #ccc;
    border-radius: 4px;
  }

  button {
    width: 100%;
    padding: 0.5rem;
    background-color: var(--secondary-color);
    color: white;
    border: none;
    border-radius: 4px;
    cursor: pointer;
  }

  button:hover {
    opacity: 0.9;
  }
</style>
