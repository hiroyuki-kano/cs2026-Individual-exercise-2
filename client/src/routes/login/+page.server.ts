import { fail, type Actions } from "@sveltejs/kit";

export const actions: Actions = {
    default: async ({ request, fetch }) => {
        // 1. フォームからユーザー名とパスワードを取得
        const formData = await request.formData();
        const username = formData.get('username');
        const password = formData.get('password');

        // 2. Spring BootのログインAPIを呼び出す
        const response = await fetch('/api/users/login', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ username, password })
        });

        // 3. レスポンスのJSONを取得
        const data = await response.json();

        if (response.status === 200) {
            // 4. ログイン成功：APIレスポンスのデータをクライアントに返す
            return { success: true, ...data };
        } else {
            // 5. ログイン失敗：エラー情報をクライアントに返す
            return fail(response.status, data);
        }
    }
}
