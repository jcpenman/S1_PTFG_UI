
//****ALL VARIABLE NAMES AND FUNCTIONS SHOULD BE PREFIXED WITH saas_Steps_ TO MAKE THEM UNIQUE
//AND AVOID CONFLICT WITH WM JS FILE CODE****
//
//
//
////Internet Explorer Version//
// global variables //
//The amount of time in milliseconds between each cycle in setInterval
//NOT USED
//var TIMER = 10;
//SPEED is the amount the opacity increases or decreases on each cycle of setInterval
//NOT USED
//var SPEED = 2;


//NOT USED
//var WRAPPER = 'content';

var saas_Steps_Toplevelarray = [];

//Function to allow objects to be added to the saas_Steps_Toplevelarray
function saas_Steps_addobject(saas_Steps_newobject)
{
saas_Steps_Toplevelarray.push(saas_Steps_newobject);
}

function saas_Steps_SortObjects()
{
var saas_Steps_errorArray = [];
var saas_Steps_successArray = [];
var saas_Steps_warningArray = [];
var saas_Steps_promptArray = [];

var saas_Steps_counter = 0;
while(saas_Steps_counter < saas_Steps_Toplevelarray.length)
{
if(saas_Steps_Toplevelarray[saas_Steps_counter].saas_Steps_type.toLowerCase() == "error")
{
saas_Steps_errorArray.push(saas_Steps_Toplevelarray[saas_Steps_counter]);
}
if(saas_Steps_Toplevelarray[saas_Steps_counter].saas_Steps_type.toLowerCase() == "success")
{
saas_Steps_successArray.push(saas_Steps_Toplevelarray[saas_Steps_counter]);
}
if(saas_Steps_Toplevelarray[saas_Steps_counter].saas_Steps_type.toLowerCase() == "warning")
{
saas_Steps_warningArray.push(saas_Steps_Toplevelarray[saas_Steps_counter]);
}
if(saas_Steps_Toplevelarray[saas_Steps_counter].saas_Steps_type.toLowerCase() == "prompt")
{
saas_Steps_promptArray.push(saas_Steps_Toplevelarray[saas_Steps_counter]);
}
saas_Steps_counter++;
}

//Clear the master array
saas_Steps_Toplevelarray = [];

//Add the elements from each array in type order 1.error 2.warning 3.prompt 4.success

var saas_Steps_errorcounter = 0;
while(saas_Steps_errorcounter < saas_Steps_errorArray.length)
{
saas_Steps_Toplevelarray.push(saas_Steps_errorArray[saas_Steps_errorcounter]);
saas_Steps_errorcounter++;
}

var saas_Steps_warningcounter = 0;
while(saas_Steps_warningcounter < saas_Steps_warningArray.length)
{
saas_Steps_Toplevelarray.push(saas_Steps_warningArray[saas_Steps_warningcounter]);
saas_Steps_warningcounter++;
}

var saas_Steps_promptcounter = 0;
while(saas_Steps_promptcounter < saas_Steps_promptArray.length)
{
saas_Steps_Toplevelarray.push(saas_Steps_promptArray[saas_Steps_promptcounter]);
saas_Steps_promptcounter++;
}

var saas_Steps_successcounter = 0;
while(saas_Steps_successcounter < saas_Steps_successArray.length)
{
saas_Steps_Toplevelarray.push(saas_Steps_successArray[saas_Steps_successcounter]);
saas_Steps_successcounter++;
}

}



// calculate the current window width //

function saas_Steps_pageWidth()
{
return window.innerWidth != null ? window.innerWidth : document.documentElement && document.documentElement.clientWidth ? 
document.documentElement.clientWidth : document.body != null ? document.body.clientWidth : null;
}



// calculate the current window height //
function saas_Steps_pageHeight()
{
return window.innerHeight != null? window.innerHeight : document.documentElement
&& document.documentElement.clientHeight ? document.documentElement.clientHeight : document.body != null? document.body.clientHeight : null;
}



// calculate the current window vertical offset //
function saas_Steps_topPosition()
{
return typeof window.pageYOffset != 'undefined' ? window.pageYOffset : 
document.documentElement && document.documentElement.scrollTop ? 
document.documentElement.scrollTop : document.body.scrollTop ? document.body.scrollTop : 0;
}



// calculate the draggablePosition starting at the left of the window //
function saas_Steps_leftPosition()
{
return typeof window.pageXOffset != 'undefined' ? window.pageXOffset :
document.documentElement && document.documentElement.scrollLeft ? document.documentElement.scrollLeft :
document.body.scrollLeft ? document.body.scrollLeft : 0;
}




// build/show the dialog box, populate the data and call the fadeDialog function //


//function saas_Steps_showDialog()
//Maintained as showDialog for backward compatibility
function saas_Steps_showDialog()
{
if(saas_Steps_Toplevelarray.length > 0)
{
 //Sort the objects in type order
 saas_Steps_SortObjects();

 var saas_Steps_dialog;
 var saas_Steps_dialogheader;
 var saas_Steps_dialogclose;
 var saas_Steps_dialogtitle;
 var saas_Steps_dialogcontent;
 var saas_Steps_dialogmask;

 saas_Steps_dialog = document.createElement('div');
 saas_Steps_dialog.id = 'saas_Steps_error_dialog';

 //Make the element draggable
 saas_Steps_start(saas_Steps_dialog);

 saas_Steps_dialogheader = document.createElement('div');
 saas_Steps_dialogheader.id = 'saas_Steps_error_dialog-header';
 saas_Steps_dialogtitle = document.createElement('div');
 saas_Steps_dialogtitle.id = 'saas_Steps_error_dialog-title';
 saas_Steps_dialogclose = document.createElement('div');
 saas_Steps_dialogclose.id = 'saas_Steps_error_dialog-close';
 saas_Steps_dialogsubtitle = document.createElement('div');
 saas_Steps_dialogsubtitle.id = 'saas_Steps_error_dialog-subtitle';
 saas_Steps_dialogcontentbg = document.createElement('div');
 saas_Steps_dialogcontentbg.id = 'saas_Steps_error_dialog-content-bg';
 saas_Steps_dialogcontent = document.createElement('div');
 saas_Steps_dialogcontent.id = 'saas_Steps_error_dialog-content';
 saas_Steps_dialogbgbottom = document.createElement('div');
 saas_Steps_dialogbgbottom.id = 'saas_Steps_error_dialog-bg-bottom';
 saas_Steps_dialogmask = document.createElement('div');
 saas_Steps_dialogmask.id = 'saas_Steps_error_dialog-mask';
 document.body.appendChild(saas_Steps_dialogmask);
 document.body.appendChild(saas_Steps_dialog);
 saas_Steps_dialog.appendChild(saas_Steps_dialogheader);
 saas_Steps_dialogheader.appendChild(saas_Steps_dialogtitle);
 
 saas_Steps_dialog.appendChild(saas_Steps_dialogsubtitle);
 saas_Steps_dialog.appendChild(saas_Steps_dialogcontentbg);
 saas_Steps_dialogcontentbg.appendChild(saas_Steps_dialogcontent);
 saas_Steps_dialog.appendChild(saas_Steps_dialogbgbottom);
 saas_Steps_dialogbgbottom.appendChild(saas_Steps_dialogclose);

 saas_Steps_dialogclose.onclick = saas_Steps_hideDialog;
 saas_Steps_dialogclose.onmouseover = saas_Steps_mouseover;
 saas_Steps_dialogclose.onmouseout = saas_Steps_mouseout;

//Set the initial opacity of the dialog box
saas_Steps_dialog.style.filter = "Alpha(opacity=00)";
//Set the initial opacity of the dialog box
saas_Steps_dialogmask.style.filter = "Alpha(opacity=00)";

 var saas_Steps_width = saas_Steps_pageWidth();
 var saas_Steps_height = saas_Steps_pageHeight();
 var saas_Steps_left = saas_Steps_leftPosition();
 var saas_Steps_top = saas_Steps_topPosition();
 var saas_Steps_dialogwidth = saas_Steps_dialog.offsetWidth;
 var saas_Steps_dialogheight = saas_Steps_dialog.offsetHeight;
 var saas_Steps_topposition = saas_Steps_top + (saas_Steps_height / 3) - (saas_Steps_dialogheight / 2) + 100;
 var saas_Steps_leftposition = saas_Steps_left + (saas_Steps_width / 2) - (saas_Steps_dialogwidth / 2);

 saas_Steps_dialog.style.top = saas_Steps_topposition + "px";
 saas_Steps_dialog.style.left = saas_Steps_leftposition + "px";

saas_Steps_showDialog2();

}
}


function saas_Steps_showDialog2()
{
	if(saas_Steps_Toplevelarray.length > 0)
	{
		var saas_Steps_dialogheader = document.getElementById("saas_Steps_error_dialog-header");
		var saas_Steps_dialogsubtitle = document.getElementById("saas_Steps_error_dialog-subtitle");
		var saas_Steps_dialogcontentbg = document.getElementById("saas_Steps_error_dialog-content-bg");
		var saas_Steps_dialogcontent = document.getElementById("saas_Steps_error_dialog-content");
		var saas_Steps_dialogbottom = document.getElementById("saas_Steps_error_dialog-bg-bottom");
		var saas_Steps_dialogclose = document.getElementById("saas_Steps_error_dialog-close");
		
		saas_Steps_title = saas_Steps_Toplevelarray[0].saas_Steps_title;
		saas_Steps_message = saas_Steps_Toplevelarray[0].saas_Steps_message;
		saas_Steps_type = saas_Steps_Toplevelarray[0].saas_Steps_type;
		
		 saas_Steps_dialogheader.className = saas_Steps_type + "header_saas_Steps";
		 saas_Steps_dialogsubtitle.innerHTML = saas_Steps_title;
		 saas_Steps_dialogsubtitle.className = "subtitle_saas_Steps";
		 saas_Steps_dialogcontentbg.className = saas_Steps_type + "bg_saas_Steps";
		 saas_Steps_dialogcontent.className = saas_Steps_type;
		 saas_Steps_dialogcontent.innerHTML = saas_Steps_message;
		 saas_Steps_dialogbgbottom.className = "errorbgbottom_saas_Steps";
		 saas_Steps_dialogclose.className = "closebuttonmouseout_saas_Steps";
		 var saas_Steps_reducedarray = saas_Steps_Toplevelarray.slice(1);
		 saas_Steps_Toplevelarray = saas_Steps_reducedarray;
		 saas_Steps_dialogclose.style.visibility = "visible";
		 var saas_Steps_dialog = document.getElementById('saas_Steps_error_dialog');
		 var saas_Steps_dialogmask = document.getElementById('saas_Steps_error_dialog-mask');
   		 saas_Steps_dialog.style.filter = "Alpha(opacity=99)";
		 saas_Steps_dialogmask.style.filter = "Alpha(opacity=50)";
		
	}
	else
	{
		var saas_Steps_xdialog = document.getElementById('saas_Steps_error_dialog');
        var saas_Steps_xdialogmask = document.getElementById('saas_Steps_error_dialog-mask');
 		var saas_Steps_xdialogheader = document.getElementById('saas_Steps_error_dialog-header');
 		var saas_Steps_xdialogtitle = document.getElementById('saas_Steps_error_dialog-title');
 		var saas_Steps_xdialogclose = document.getElementById('saas_Steps_error_dialog-close');
 		var saas_Steps_xdialogsubtitle = document.getElementById('saas_Steps_error_dialog-subtitle');
 		var saas_Steps_xdialogcontentbg = document.getElementById('saas_Steps_error_dialog-content-bg');
 		var saas_Steps_xdialogcontent = document.getElementById('saas_Steps_error_dialog-content');
 		var saas_Steps_xdialogbgbottom = document.getElementById('saas_Steps_error_dialog-bg-bottom');

        saas_Steps_xdialogbgbottom.removeChild(saas_Steps_xdialogclose);
		saas_Steps_xdialogcontentbg.removeChild(saas_Steps_xdialogcontent);
		saas_Steps_xdialogheader.removeChild(saas_Steps_xdialogtitle);
 		saas_Steps_xdialog.removeChild(saas_Steps_xdialogbgbottom);
		saas_Steps_xdialog.removeChild(saas_Steps_xdialogcontentbg);
		saas_Steps_xdialog.removeChild(saas_Steps_xdialogsubtitle);
		saas_Steps_xdialog.removeChild(saas_Steps_xdialogheader);
	
        document.body.removeChild(saas_Steps_xdialog);
        document.body.removeChild(saas_Steps_xdialogmask);


}
}



function saas_Steps_hideDialog()
{
var saas_Steps_dialog = document.getElementById('saas_Steps_error_dialog');
var saas_Steps_dialogmask = document.getElementById('saas_Steps_error_dialog-mask');
saas_Steps_dialog.style.filter = "Alpha(opacity=0)";
saas_Steps_dialogmask.style.filter = "Alpha(opacity=0)";
saas_Steps_showDialog2();
}





function saas_Steps_mouseover()
{
var saas_Steps_close = document.getElementById('saas_Steps_error_dialog-close');
saas_Steps_close.className = "closebuttonmouseover_saas_Steps";
}

function saas_Steps_mouseout()
{
var saas_Steps_close = document.getElementById('saas_Steps_error_dialog-close');
saas_Steps_close.className = "closebuttonmouseout_saas_Steps";
}

//function saas_Steps_createnewobject(saas_Steps_ttl, saas_Steps_msg, saas_Steps_typ)
//Maintained for backward compatibility
function saas_Steps_createnewobject(saas_Steps_ttl, saas_Steps_msg, saas_Steps_typ)
{
var saas_Steps_newobject = new saas_Steps_alertobject(saas_Steps_ttl,saas_Steps_msg,saas_Steps_typ);
saas_Steps_addobject(saas_Steps_newobject);
}

function saas_Steps_alertobject(saas_Steps_ttl,saas_Steps_msg,saas_Steps_typ)
{
this.saas_Steps_title = saas_Steps_ttl;
this.saas_Steps_message = saas_Steps_msg;
this.saas_Steps_type = saas_Steps_typ;
}








//********************************************************************************

// Draggable Javascript

//********************************************************************************


function saas_Steps_hookEvent(saas_Steps_element, saas_Steps_eventName, saas_Steps_callback)
{
  if(typeof(saas_Steps_element) == "string")
    saas_Steps_element = document.getElementById(saas_Steps_element);
  if(saas_Steps_element == null)
    return;
  if(saas_Steps_element.addEventListener)
    saas_Steps_element.addEventListener(saas_Steps_eventName, saas_Steps_callback, false);
  else if(saas_Steps_element.attachEvent)
    saas_Steps_element.attachEvent("on" + saas_Steps_eventName, saas_Steps_callback);
}

function saas_Steps_unhookEvent(saas_Steps_element, saas_Steps_eventName, saas_Steps_callback)
{
  if(typeof(saas_Steps_element) == "string")
    saas_Steps_element = document.getElementById(saas_Steps_element);
  if(saas_Steps_element == null)
    return;
  if(saas_Steps_element.removeEventListener)
    saas_Steps_element.removeEventListener(saas_Steps_eventName, saas_Steps_callback, false);
  else if(saas_Steps_element.detachEvent)
    saas_Steps_element.detachEvent("on" + saas_Steps_eventName, saas_Steps_callback);
}

function saas_Steps_cancelEvent(saas_Steps_e)
{
  saas_Steps_e = saas_Steps_e ? saas_Steps_e : window.event;
  if(saas_Steps_e.stopPropagation)
    saas_Steps_e.stopPropagation();
  if(saas_Steps_e.preventDefault)
    saas_Steps_e.preventDefault();
  saas_Steps_e.cancelBubble = true;
  saas_Steps_e.cancel = true;
  saas_Steps_e.returnValue = false;
  return false;
}

function saas_Steps_draggablePosition(saas_Steps_x, saas_Steps_y)
{
  this.saas_Steps_X = saas_Steps_x;
  this.saas_Steps_Y = saas_Steps_y;

  this.saas_Steps_Add = function(saas_Steps_val)
  {
    var saas_Steps_newPos = new saas_Steps_draggablePosition(this.saas_Steps_X, this.saas_Steps_Y);
    if(saas_Steps_val != null)
    {
      if(!isNaN(saas_Steps_val.saas_Steps_X))
        saas_Steps_newPos.saas_Steps_X += saas_Steps_val.saas_Steps_X;
      if(!isNaN(saas_Steps_val.saas_Steps_Y))
        saas_Steps_newPos.saas_Steps_Y += saas_Steps_val.saas_Steps_Y
    }
    return saas_Steps_newPos;
  }

  this.saas_Steps_Subtract = function(saas_Steps_val)
  {
    var saas_Steps_newPos = new saas_Steps_draggablePosition(this.saas_Steps_X, this.saas_Steps_Y);
    if(saas_Steps_val != null)
    {
      if(!isNaN(saas_Steps_val.saas_Steps_X))
        saas_Steps_newPos.saas_Steps_X -= saas_Steps_val.saas_Steps_X;
      if(!isNaN(saas_Steps_val.saas_Steps_Y))
        saas_Steps_newPos.saas_Steps_Y -= saas_Steps_val.saas_Steps_Y
    }
    return saas_Steps_newPos;
  }

  this.saas_Steps_Min = function(saas_Steps_val)
  {
    var saas_Steps_newPos = new saas_Steps_draggablePosition(this.saas_Steps_X, this.saas_Steps_Y)
    if(saas_Steps_val == null)
      return saas_Steps_newPos;

    if(!isNaN(saas_Steps_val.saas_Steps_X) && this.saas_Steps_X > saas_Steps_val.saas_Steps_X)
      saas_Steps_newPos.saas_Steps_X = saas_Steps_val.saas_Steps_X;
    if(!isNaN(saas_Steps_val.saas_Steps_Y) && this.saas_Steps_Y > saas_Steps_val.saas_Steps_Y)
      saas_Steps_newPos.saas_Steps_Y = saas_Steps_val.saas_Steps_Y;

    return saas_Steps_newPos;
  }

  this.saas_Steps_Max = function(saas_Steps_val)
  {
    var saas_Steps_newPos = new saas_Steps_draggablePosition(this.saas_Steps_X, this.saas_Steps_Y)
    if(saas_Steps_val == null)
      return saas_Steps_newPos;

    if(!isNaN(saas_Steps_val.saas_Steps_X) && this.saas_Steps_X < saas_Steps_val.saas_Steps_X)
      saas_Steps_newPos.saas_Steps_X = saas_Steps_val.saas_Steps_X;
    if(!isNaN(saas_Steps_val.saas_Steps_Y) && this.saas_Steps_Y < saas_Steps_val.saas_Steps_Y)
      saas_Steps_newPos.saas_Steps_Y = saas_Steps_val.saas_Steps_Y;

    return saas_Steps_newPos;
  }

  this.saas_Steps_Bound = function(saas_Steps_lower, saas_Steps_upper)
  {
    var saas_Steps_newPos = this.saas_Steps_Max(saas_Steps_lower);
    return saas_Steps_newPos.saas_Steps_Min(saas_Steps_upper);
  }

  this.saas_Steps_Check = function()
  {
    var saas_Steps_newPos = new saas_Steps_draggablePosition(this.saas_Steps_X, this.saas_Steps_Y);
    if(isNaN(saas_Steps_newPos.saas_Steps_X))
      saas_Steps_newPos.saas_Steps_X = 0;
    if(isNaN(saas_Steps_newPos.saas_Steps_Y))
      saas_Steps_newPos.saas_Steps_Y = 0;
    return saas_Steps_newPos;
  }

  this.saas_Steps_Apply = function(saas_Steps_element)
  {
    if(typeof(saas_Steps_element) == "string")
      saas_Steps_element = document.getElementById(saas_Steps_element);
    if(saas_Steps_element == null)
      return;
    if(!isNaN(this.saas_Steps_X))
      saas_Steps_element.style.left = this.saas_Steps_X + 'px';
    if(!isNaN(this.saas_Steps_Y))
      saas_Steps_element.style.top = this.saas_Steps_Y + 'px';
  }
}

function saas_Steps_absoluteCursorPostion(saas_Steps_eventObj)
{
  saas_Steps_eventObj = saas_Steps_eventObj ? saas_Steps_eventObj : window.event;
  
  if(isNaN(window.scrollX))
    return new saas_Steps_draggablePosition(saas_Steps_eventObj.clientX + document.documentElement.scrollLeft
                        + document.body.scrollLeft, 
                        saas_Steps_eventObj.clientY + document.documentElement.scrollTop
                        + document.body.scrollTop);
  else
    return new saas_Steps_draggablePosition(saas_Steps_eventObj.clientX + window.scrollX,
                        saas_Steps_eventObj.clientY + window.scrollY);
}

function saas_Steps_dragObject(saas_Steps_element, saas_Steps_attachElement, saas_Steps_lowerBound, saas_Steps_upperBound,
                    saas_Steps_startCallback, saas_Steps_moveCallback, saas_Steps_endCallback, saas_Steps_attachLater)
{
  if(typeof(saas_Steps_element) == "string")
    saas_Steps_element = document.getElementById(saas_Steps_element);

  if(saas_Steps_element == null)
    return;
  
  if(saas_Steps_lowerBound != null && saas_Steps_upperBound != null)
  {
    var saas_Steps_temp = saas_Steps_lowerBound.Min(saas_Steps_upperBound);
    saas_Steps_upperBound = saas_Steps_lowerBound.Max(saas_Steps_upperBound);
    saas_Steps_lowerBound = saas_Steps_temp;
  }

  var saas_Steps_cursorStartPos = null;
  var saas_Steps_elementStartPos = null;
  var saas_Steps_dragging = false;
  var saas_Steps_listening = false;
  var saas_Steps_disposed = false;
  
  function saas_Steps_dragStart(saas_Steps_eventObj)
  { 
    if(saas_Steps_dragging || !saas_Steps_listening || saas_Steps_disposed)
      return;

    saas_Steps_dragging = true;
    
    if(saas_Steps_startCallback != null)
      saas_Steps_startCallback(saas_Steps_eventObj, saas_Steps_element);
    
    saas_Steps_cursorStartPos = saas_Steps_absoluteCursorPostion(saas_Steps_eventObj);
    
    saas_Steps_elementStartPos = new saas_Steps_draggablePosition(parseInt(saas_Steps_element.style.left),
                                   parseInt(saas_Steps_element.style.top));
   
    saas_Steps_elementStartPos = saas_Steps_elementStartPos.saas_Steps_Check();
    
    saas_Steps_hookEvent(document, "mousemove", saas_Steps_dragGo);
    saas_Steps_hookEvent(document, "mouseup", saas_Steps_dragStopHook);
    
    return saas_Steps_cancelEvent(saas_Steps_eventObj);
  }
  
  function saas_Steps_dragGo(saas_Steps_eventObj)
  {
    if(!saas_Steps_dragging || saas_Steps_disposed)
      return;
    
    var saas_Steps_newPos = saas_Steps_absoluteCursorPostion(saas_Steps_eventObj);
    saas_Steps_newPos = saas_Steps_newPos.saas_Steps_Add(saas_Steps_elementStartPos).saas_Steps_Subtract(saas_Steps_cursorStartPos);
    saas_Steps_newPos = saas_Steps_newPos.saas_Steps_Bound(saas_Steps_lowerBound, saas_Steps_upperBound)
    saas_Steps_newPos.saas_Steps_Apply(saas_Steps_element);
    if(saas_Steps_moveCallback != null)
      saas_Steps_moveCallback(saas_Steps_newPos, saas_Steps_element);
        
    return saas_Steps_cancelEvent(saas_Steps_eventObj);
  }
  
  function saas_Steps_dragStopHook(saas_Steps_eventObj)
  {
    saas_Steps_dragStop();
    return saas_Steps_cancelEvent(saas_Steps_eventObj);
  }
  
  function saas_Steps_dragStop()
  {
    if(!saas_Steps_dragging || saas_Steps_disposed)
      return;

    saas_Steps_unhookEvent(document, "mousemove", saas_Steps_dragGo);
    saas_Steps_unhookEvent(document, "mouseup", saas_Steps_dragStopHook);
    saas_Steps_cursorStartPos = null;
    saas_Steps_elementStartPos = null;
    if(saas_Steps_endCallback != null)
      saas_Steps_endCallback(saas_Steps_element);
    saas_Steps_dragging = false;
  }
  
  this.saas_Steps_Dispose = function()
  {
    if(saas_Steps_disposed)
      return;

    this.saas_Steps_StopListening(true);
    saas_Steps_element = null;
    saas_Steps_attachElement = null
    saas_Steps_lowerBound = null;
    saas_Steps_upperBound = null;
    saas_Steps_startCallback = null;
    saas_Steps_moveCallback = null
    saas_Steps_endCallback = null;
    saas_Steps_disposed = true;
  }
  
  this.saas_Steps_StartListening = function()
  {
    if(saas_Steps_listening || saas_Steps_disposed)
      return;

    saas_Steps_listening = true;
    saas_Steps_hookEvent(saas_Steps_attachElement, "mousedown", saas_Steps_dragStart);
  }
  
  this.saas_Steps_StopListening = function(saas_Steps_stopCurrentDragging)
  {
    if(!saas_Steps_listening ||saas_Steps_disposed)
      return;

    saas_Steps_unhookEvent(saas_Steps_attachElement, "mousedown", saas_Steps_dragStart);
    saas_Steps_listening = false;
    
    if(saas_Steps_stopCurrentDragging && saas_Steps_dragging)
      saas_Steps_dragStop();
  }
  
  this.saas_Steps_IsDragging = function(){ return saas_Steps_dragging; }
  this.saas_Steps_IsListening = function() { return saas_Steps_listening; }
  this.saas_Steps_IsDisposed = function() { return saas_Steps_disposed; }
  
  if(typeof(saas_Steps_attachElement) == "string")
    saas_Steps_attachElement = document.getElementById(saas_Steps_attachElement);
  if(saas_Steps_attachElement == null)
    saas_Steps_attachElement = saas_Steps_element;
    
  if(!saas_Steps_attachLater)
    this.saas_Steps_StartListening();
}



function saas_Steps_start(saas_Steps_elementid)
{
var saas_Steps_DraggableObject = new saas_Steps_dragObject(saas_Steps_elementid);
}


