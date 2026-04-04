import { fail, type Actions } from "@sveltejs/kit";

//ログインフォームの送信を処理するアクション
export const actions: Actions = {
    default: async ({ request, fetch }) => {
        //フォームのデータを取得する
        const formData = await request.formData();
        const username = formData.get('username');
        const password = formData.get('password');
        //Web APIを呼び出してログインを行う
        const response = await fetch('/api/users/login', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ username, password }),
        });
        const data = await response.json();
        if (response.status === 200) {
            //Web APIからの返答が200(OK)の場合はログイン成功
            return { success: true, ...data }
        } else {
            //エラーがある場合は、fail関数を使ってエラーを返す
            return fail(response.status, data)
        }
    }
}
