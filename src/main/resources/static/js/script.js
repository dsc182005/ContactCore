console.log("This is script file")

const toggleSidebar=()=>{
	
	if($('.sidebar').is(":visible")){
		
		$(".sidebar").toggleClass("close");
		$(".content").toggleClass("full");
		//$(".content").css("margin-left","0%");
		
	}else{
		$(".sidebar").css("display","block");
		$(".content").css("margin-left","18%");
		
		
	}
	
};


const search=()=>{

	//console.log("Searching..");
	let query=$("#search-input").val();
	
	if(query==""){

		$(".search-result").hide();
	}
	else{

		console.log(query);

		let url=`http://cc2026.eu-north-1.elasticbeanstalk.com/search/${query}`;
		fetch(url).then((response) => {

			return response.json();



		}).then((data) => {

			
			console.log(data)
			let text=`<div class='list-group'>`;

			data.forEach((contact) =>{
				
				
				
				text+=`<a href='/user/${contact.cId}/contact' class='list-group-item list-group-item-action'> ${contact.name} </a>`

			});



			text+=`</div>`;

			$(".search-result").html(text);
			$(".search-result").show();


		});





		$(".search-result").show();

	}

};