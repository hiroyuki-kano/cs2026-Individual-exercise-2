<script lang="ts">
    import { goto } from "$app/navigation";
    import { user } from "$lib/stores/auth.svelte";
    import { onMount } from "svelte";

    // ログイン済みならTodo一覧へ、未ログインならログイン画面へリダイレクト
    onMount(() => {
        if (user.username) {
            goto("/todos");
        } else {
            goto("/login");
        }
    });
</script>
