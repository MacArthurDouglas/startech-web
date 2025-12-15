function getSession(key){
    return axios.post("getSessionServlet",{
        key:key,
    }).then(response=>{
        return response.data.value;
    }).catch(error=>{
        console.log(error);
    })
}