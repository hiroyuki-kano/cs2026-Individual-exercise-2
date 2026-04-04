//ログイン状態を管理するストア
import { browser } from '$app/environment';
import type { User } from '$lib/models/User';

let initialUser = {} as User;

//ブラウザで実行される場合のみ、ローカルストレージからユーザー情報を取得する。
if (browser) {
  const storedUser = localStorage.getItem('user');
  initialUser = storedUser ? JSON.parse(storedUser) : { username: '', token: '' };
} else {
  initialUser = { username: '', token: '' };
}

//ログイン状態(usernameプロパティに値が入っている場合はログイン済みと見なす）
export const user = $state<User>(initialUser);

//ログイン状態を設定する関数
export function setLoginStatus(username: string, token: string) {
  user.username = username;
  user.token = token;
  localStorage.setItem('user', JSON.stringify(user));
}

//ログアウトする関数
export function setLogout() {
  user.username = '';
  user.token = '';
  localStorage.removeItem('user');
}
