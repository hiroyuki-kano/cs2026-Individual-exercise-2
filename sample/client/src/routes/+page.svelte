<script lang="ts">
  //デフォルト表示ページのコンポーネント
  import { user } from '$lib/stores/auth.svelte';
  import { goto } from '$app/navigation';
  import { onMount } from 'svelte';

  onMount(() => {
    if (user.username) {
      goto('/todos');
    } else {
      goto('/login');
    }
  });
</script>
