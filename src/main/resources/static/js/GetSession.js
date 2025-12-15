function getSession(key){
    return axios.post("http://localhost:10081/getSessionServlet",{
        key:key,
    }).then(response=>{
        return response.data.value;
    }).catch(error=>{
        console.log(error);
    })
}