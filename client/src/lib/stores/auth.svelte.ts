import { browser } from "$app/environment";
import type { User } from "$lib/types/UserType";

// ユーザー情報の初期値格納用
let initialUser: User;

if (browser) {
    // ブラウザで動作している場合：localStorageからユーザー情報を復元
    const storedUser = localStorage.getItem('user');
    initialUser = storedUser ? JSON.parse(storedUser) : { username: '', token: '' };
} else {
    // サーバーで動作している場合：localStorageは使えないのでデフォルト値を設定
    initialUser = { username: '', token: '' };
}

// ユーザー情報を管理するリアクティブな状態変数
export const user = $state<User>(initialUser);

// ログイン状態を設定する関数
export function setLoginStatus(username: string, token: string) {
    user.username = username;
    user.token = token;
    localStorage.setItem('user', JSON.stringify(user));
}

// ログアウトする関数
export function setLogout() {
    user.username = '';
    user.token = '';
    localStorage.removeItem('user');
}