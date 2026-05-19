const axios = require('axios');

axios.post('http://localhost:1234/api/user/register', {
    name: "testuser123",
    username: "testuser123",
    email: "test@test.com",
    password: "password123"
}).then(res => {
    console.log("SUCCESS:", res.data);
}).catch(err => {
    console.log("ERROR STATUS:", err.response?.status);
    console.log("ERROR DATA:", err.response?.data);
});
