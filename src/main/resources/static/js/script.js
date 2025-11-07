console.log("js Script");

const toggleSideBar = () => {
    if ($ (".sidebar").is(":visible"))
    {
        $(".sidebar").css("display","none");
        $(".content").css("margin-left","0%");
    }else{
         $(".sidebar").css("display","none");
        $(".content").css("margin-left","20%");
    }
}