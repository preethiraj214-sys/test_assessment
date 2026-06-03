import http from 'k6/http';
import { check } from 'k6';

export let options = {
  vus: 50,        // 50 users
  duration: '2m', // 2 minutes
};

export default function () {
  let res = http.get('https://reqres.in/api/users?page=1');

  check(res, {
    'status is 200': (r) => r.status === 200,
  });
}