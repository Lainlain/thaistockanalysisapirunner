package b4j.example;


import anywheresoftware.b4a.BA;

public class main extends Object{
public static main mostCurrent = new main();

public static BA ba;
static {
		ba = new  anywheresoftware.b4a.StandardBA("b4j.example", "b4j.example.main", null);
		ba.loadHtSubs(main.class);
        if (ba.getClass().getName().endsWith("ShellBA")) {
			
			ba.raiseEvent2(null, true, "SHELL", false);
			ba.raiseEvent2(null, true, "CREATE", true, "b4j.example.main", ba);
		}
	}
    public static Class<?> getObject() {
		return main.class;
	}

 
    public static void main(String[] args) throws Exception{
        try {
            anywheresoftware.b4a.keywords.Common.LogDebug("Program started.");
            initializeProcessGlobals();
            ba.raiseEvent(null, "appstart", (Object)args);
        } catch (Throwable t) {
			BA.printException(t, true);
		
        } finally {
            anywheresoftware.b4a.keywords.Common.LogDebug("Program terminated (StartMessageLoop was not called).");
        }
    }
public static anywheresoftware.b4a.keywords.Common __c = null;
public static String _jdata = "";
public static anywheresoftware.b4a.objects.Timer _livetimer = null;
public static String _server = "";
public static String _lserver = "";
public static String _site = "";
public static anywheresoftware.b4a.objects.collections.List _datelist = null;
public static anywheresoftware.b4a.objects.collections.List _idlist = null;
public static anywheresoftware.b4a.objects.collections.List _topicslist = null;
public static anywheresoftware.b4a.objects.collections.List _mainlist = null;
public static String _setlotto = "";
public static long _setlottotime = 0L;
public static b4j.example.main._tiemandset _ts = null;
public static String _stockserver = "";
public static anywheresoftware.b4a.objects.Timer _timer = null;
public static b4j.example.calculate _calculate = null;
public static b4j.example.httputils2service _httputils2service = null;
public static class _tiemandset{
public boolean IsInitialized;
public boolean isOpen;
public boolean isMorning;
public void Initialize() {
IsInitialized = true;
isOpen = false;
isMorning = false;
}
@Override
		public String toString() {
			return BA.TypeToString(this, false);
		}}
public static String  _appstart(String[] _args) throws Exception{
 //BA.debugLineNum = 26;BA.debugLine="Sub AppStart (Args() As String)";
 //BA.debugLineNum = 27;BA.debugLine="DateTime.SetTimeZone(6.5)";
anywheresoftware.b4a.keywords.Common.DateTime.SetTimeZone(6.5);
 //BA.debugLineNum = 28;BA.debugLine="DateTime.DateFormat = \"yyyy-MM-dd\"";
anywheresoftware.b4a.keywords.Common.DateTime.setDateFormat("yyyy-MM-dd");
 //BA.debugLineNum = 29;BA.debugLine="Log(\"Hello world!!!\")";
anywheresoftware.b4a.keywords.Common.LogImpl("865539","Hello world!!!",0);
 //BA.debugLineNum = 30;BA.debugLine="timer.Initialize(\"timer\",1000)";
_timer.Initialize(ba,"timer",(long) (1000));
 //BA.debugLineNum = 31;BA.debugLine="timer.Enabled = True";
_timer.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 32;BA.debugLine="StartMessageLoop";
anywheresoftware.b4a.keywords.Common.StartMessageLoop(ba);
 //BA.debugLineNum = 33;BA.debugLine="End Sub";
return "";
}
public static String  _dlp(String _link) throws Exception{
b4j.example.httpjob _j = null;
 //BA.debugLineNum = 536;BA.debugLine="Sub dlp (link As String)";
 //BA.debugLineNum = 537;BA.debugLine="Dim j As HttpJob";
_j = new b4j.example.httpjob();
 //BA.debugLineNum = 538;BA.debugLine="j.Initialize(\"dlp\",Me)";
_j._initialize /*String*/ (ba,"dlp",main.getObject());
 //BA.debugLineNum = 539;BA.debugLine="j.Download(link)";
_j._download /*String*/ (_link);
 //BA.debugLineNum = 541;BA.debugLine="End Sub";
return "";
}
public static String  _download() throws Exception{
b4j.example.httpjob _j = null;
 //BA.debugLineNum = 96;BA.debugLine="Sub download";
 //BA.debugLineNum = 97;BA.debugLine="Dim j As HttpJob";
_j = new b4j.example.httpjob();
 //BA.debugLineNum = 98;BA.debugLine="j.Initialize(\"getter\",Me)";
_j._initialize /*String*/ (ba,"getter",main.getObject());
 //BA.debugLineNum = 99;BA.debugLine="j.Download(site)";
_j._download /*String*/ (_site);
 //BA.debugLineNum = 100;BA.debugLine="End Sub";
return "";
}
public static String  _downloaddata(String _datauri,anywheresoftware.b4a.objects.collections.Map _m) throws Exception{
b4j.example.httpjob _j = null;
 //BA.debugLineNum = 88;BA.debugLine="Sub downloaddata (datauri As String,m As Map)";
 //BA.debugLineNum = 89;BA.debugLine="Dim j As HttpJob";
_j = new b4j.example.httpjob();
 //BA.debugLineNum = 90;BA.debugLine="j.Initialize(\"datagetter\",Me)";
_j._initialize /*String*/ (ba,"datagetter",main.getObject());
 //BA.debugLineNum = 91;BA.debugLine="j.Download(datauri)";
_j._download /*String*/ (_datauri);
 //BA.debugLineNum = 93;BA.debugLine="j.Tag=m";
_j._tag /*Object*/  = (Object)(_m.getObject());
 //BA.debugLineNum = 94;BA.debugLine="End Sub";
return "";
}
public static void  _jobdone(b4j.example.httpjob _job) throws Exception{
ResumableSub_JobDone rsub = new ResumableSub_JobDone(null,_job);
rsub.resume(ba, null);
}
public static class ResumableSub_JobDone extends BA.ResumableSub {
public ResumableSub_JobDone(b4j.example.main parent,b4j.example.httpjob _job) {
this.parent = parent;
this._job = _job;
}
b4j.example.main parent;
b4j.example.httpjob _job;
uk.co.gingerscrack.jSoup.jSoup _jsoup = null;
anywheresoftware.b4a.objects.collections.List _ls = null;
String _table = "";
anywheresoftware.b4a.objects.collections.List _pretopicslist = null;
int _i = 0;
String _tp = "";
int _a = 0;
anywheresoftware.b4a.objects.collections.Map _m = null;
String _thdate = "";
b4j.example.httpjob _j = null;
float _set = 0f;
anywheresoftware.b4a.objects.collections.List _l = null;
anywheresoftware.b4a.objects.collections.List _data = null;
anywheresoftware.b4a.objects.collections.Map _mp = null;
String _dat = "";
anywheresoftware.b4a.objects.collections.List _dl = null;
float _add = 0f;
String _ss = "";
double _r = 0;
String _addstr = "";
double _rs = 0;
anywheresoftware.b4j.objects.collections.JSONParser.JSONGenerator _jdlp = null;
anywheresoftware.b4a.objects.collections.Map _mm = null;
String _dlpp = "";
anywheresoftware.b4j.objects.collections.JSONParser _jsdlpp = null;
anywheresoftware.b4a.objects.collections.Map _mddlpp = null;
anywheresoftware.b4j.objects.collections.JSONParser _jsondlp = null;
anywheresoftware.b4a.objects.collections.List _lp = null;
anywheresoftware.b4j.objects.collections.JSONParser.JSONGenerator _rtjson = null;
String _presult = "";
anywheresoftware.b4a.objects.collections.Map _mp1 = null;
anywheresoftware.b4a.objects.collections.List _ids = null;
anywheresoftware.b4a.objects.collections.List _flist = null;
anywheresoftware.b4a.objects.collections.List _slist = null;
String _id = "";
String _nm = "";
String _ftext = "";
String _stext = "";
int _b = 0;
anywheresoftware.b4a.objects.collections.Map _postm = null;
anywheresoftware.b4a.objects.collections.Map _mdata = null;
anywheresoftware.b4j.objects.collections.JSONParser.JSONGenerator _finalpostjson = null;
int step15;
int limit15;
int step22;
int limit22;
anywheresoftware.b4a.BA.IterableList group142;
int index142;
int groupLen142;
int step146;
int limit146;
anywheresoftware.b4a.BA.IterableList group153;
int index153;
int groupLen153;
int step157;
int limit157;
int step165;
int limit165;
int step169;
int limit169;
anywheresoftware.b4a.BA.IterableList group184;
int index184;
int groupLen184;
int step188;
int limit188;
anywheresoftware.b4a.BA.IterableList group194;
int index194;
int groupLen194;
int step198;
int limit198;
int step206;
int limit206;
int step210;
int limit210;

@Override
public void resume(BA ba, Object[] result) throws Exception{

    while (true) {
try {

        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 //BA.debugLineNum = 104;BA.debugLine="Try";
if (true) break;

case 1:
//try
this.state = 190;
this.catchState = 189;
this.state = 3;
if (true) break;

case 3:
//C
this.state = 4;
this.catchState = 189;
 //BA.debugLineNum = 105;BA.debugLine="If job.Success Then";
if (true) break;

case 4:
//if
this.state = 187;
if (_job._success /*boolean*/ ) { 
this.state = 6;
}if (true) break;

case 6:
//C
this.state = 7;
 //BA.debugLineNum = 106;BA.debugLine="Select job.JobName";
if (true) break;

case 7:
//select
this.state = 186;
switch (BA.switchObjectToInt(_job._jobname /*String*/ ,"getter","datagetter","dlp","poststockdata")) {
case 0: {
this.state = 9;
if (true) break;
}
case 1: {
this.state = 32;
if (true) break;
}
case 2: {
this.state = 71;
if (true) break;
}
case 3: {
this.state = 185;
if (true) break;
}
}
if (true) break;

case 9:
//C
this.state = 10;
 //BA.debugLineNum = 109;BA.debugLine="Sleep(3000)";
anywheresoftware.b4a.keywords.Common.Sleep(ba,this,(int) (3000));
this.state = 191;
return;
case 191:
//C
this.state = 10;
;
 //BA.debugLineNum = 110;BA.debugLine="timer.Enabled=True";
parent._timer.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 112;BA.debugLine="Dim jsoup As jSoup";
_jsoup = new uk.co.gingerscrack.jSoup.jSoup();
 //BA.debugLineNum = 114;BA.debugLine="Dim ls As List =jsoup.getElementsByTag(job.Ge";
_ls = new anywheresoftware.b4a.objects.collections.List();
_ls = _jsoup.getElementsByTag(_job._getstring /*String*/ (),"tbody");
 //BA.debugLineNum = 115;BA.debugLine="If ls.Size>0 Then";
if (true) break;

case 10:
//if
this.state = 30;
if (_ls.getSize()>0) { 
this.state = 12;
}else {
this.state = 29;
}if (true) break;

case 12:
//C
this.state = 13;
 //BA.debugLineNum = 116;BA.debugLine="Dim table As String = ls.Get(1)";
_table = BA.ObjectToString(_ls.Get((int) (1)));
 //BA.debugLineNum = 118;BA.debugLine="dateList = jsoup.selectorElementText(table,\"";
parent._datelist = _jsoup.selectorElementText(_table,"span");
 //BA.debugLineNum = 119;BA.debugLine="Dim preTopicsList As List = jsoup.selectorEl";
_pretopicslist = new anywheresoftware.b4a.objects.collections.List();
_pretopicslist = _jsoup.selectorElementAttr(_table,"a","href");
 //BA.debugLineNum = 121;BA.debugLine="idlist.Initialize";
parent._idlist.Initialize();
 //BA.debugLineNum = 123;BA.debugLine="TopicsList.Initialize";
parent._topicslist.Initialize();
 //BA.debugLineNum = 124;BA.debugLine="For i = 0 To preTopicsList.Size -1";
if (true) break;

case 13:
//for
this.state = 20;
step15 = 1;
limit15 = (int) (_pretopicslist.getSize()-1);
_i = (int) (0) ;
this.state = 192;
if (true) break;

case 192:
//C
this.state = 20;
if ((step15 > 0 && _i <= limit15) || (step15 < 0 && _i >= limit15)) this.state = 15;
if (true) break;

case 193:
//C
this.state = 192;
_i = ((int)(0 + _i + step15)) ;
if (true) break;

case 15:
//C
this.state = 16;
 //BA.debugLineNum = 125;BA.debugLine="Dim tp  As String = preTopicsList.Get(i)";
_tp = BA.ObjectToString(_pretopicslist.Get(_i));
 //BA.debugLineNum = 126;BA.debugLine="If tp.Contains(\"#\") = False And tp.Contains";
if (true) break;

case 16:
//if
this.state = 19;
if (_tp.contains("#")==anywheresoftware.b4a.keywords.Common.False && _tp.contains("topic")) { 
this.state = 18;
}if (true) break;

case 18:
//C
this.state = 19;
 //BA.debugLineNum = 127;BA.debugLine="idlist.Add(tp.SubString2(tp.IndexOf(\"=\")+1";
parent._idlist.Add((Object)(_tp.substring((int) (_tp.indexOf("=")+1),_tp.length()).replace(".0","")));
 //BA.debugLineNum = 128;BA.debugLine="TopicsList.Add(tp)";
parent._topicslist.Add((Object)(_tp));
 if (true) break;

case 19:
//C
this.state = 193;
;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 132;BA.debugLine="For a = 0 To Min(TopicsList.Size - 1, dateLi";

case 20:
//for
this.state = 27;
step22 = 1;
limit22 = (int) (anywheresoftware.b4a.keywords.Common.Min(parent._topicslist.getSize()-1,parent._datelist.getSize()-1));
_a = (int) (0) ;
this.state = 194;
if (true) break;

case 194:
//C
this.state = 27;
if ((step22 > 0 && _a <= limit22) || (step22 < 0 && _a >= limit22)) this.state = 22;
if (true) break;

case 195:
//C
this.state = 194;
_a = ((int)(0 + _a + step22)) ;
if (true) break;

case 22:
//C
this.state = 23;
 //BA.debugLineNum = 133;BA.debugLine="Dim m As Map";
_m = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 134;BA.debugLine="m.Initialize";
_m.Initialize();
 //BA.debugLineNum = 136;BA.debugLine="Dim thdate As String = dateList.Get(a)";
_thdate = BA.ObjectToString(parent._datelist.Get(_a));
 //BA.debugLineNum = 137;BA.debugLine="thdate = thdate.Replace(\" (ช่อง 9)\", \"\")";
_thdate = _thdate.replace(" (ช่อง 9)","");
 //BA.debugLineNum = 138;BA.debugLine="m.Put(\"thaidate\", thdate)";
_m.Put((Object)("thaidate"),(Object)(_thdate));
 //BA.debugLineNum = 139;BA.debugLine="m.Put(\"date\", ThaiToEngDate(thdate))";
_m.Put((Object)("date"),(Object)(_thaitoengdate(_thdate)));
 //BA.debugLineNum = 140;BA.debugLine="m.Put(\"id\", idlist.Get(a))";
_m.Put((Object)("id"),parent._idlist.Get(_a));
 //BA.debugLineNum = 142;BA.debugLine="Log(m.Get(\"date\"))";
anywheresoftware.b4a.keywords.Common.LogImpl("8524327",BA.ObjectToString(_m.Get((Object)("date"))),0);
 //BA.debugLineNum = 145;BA.debugLine="If m.Get(\"date\")=DateTime.Date(DateTime.Now";
if (true) break;

case 23:
//if
this.state = 26;
if ((_m.Get((Object)("date"))).equals((Object)(anywheresoftware.b4a.keywords.Common.DateTime.Date(anywheresoftware.b4a.keywords.Common.DateTime.getNow())))) { 
this.state = 25;
}if (true) break;

case 25:
//C
this.state = 26;
 //BA.debugLineNum = 146;BA.debugLine="downloaddata(TopicsList.Get(a), m)";
_downloaddata(BA.ObjectToString(parent._topicslist.Get(_a)),_m);
 //BA.debugLineNum = 147;BA.debugLine="Sleep(4000)";
anywheresoftware.b4a.keywords.Common.Sleep(ba,this,(int) (4000));
this.state = 196;
return;
case 196:
//C
this.state = 26;
;
 //BA.debugLineNum = 148;BA.debugLine="Exit";
this.state = 27;
if (true) break;
 if (true) break;

case 26:
//C
this.state = 195;
;
 if (true) break;
if (true) break;

case 27:
//C
this.state = 30;
;
 if (true) break;

case 29:
//C
this.state = 30;
 //BA.debugLineNum = 155;BA.debugLine="Return";
if (true) return ;
 if (true) break;

case 30:
//C
this.state = 186;
;
 //BA.debugLineNum = 157;BA.debugLine="timer.Enabled=True";
parent._timer.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 if (true) break;

case 32:
//C
this.state = 33;
 //BA.debugLineNum = 159;BA.debugLine="Dim j As HttpJob = Sender";
_j = (b4j.example.httpjob)(anywheresoftware.b4a.keywords.Common.Sender(ba));
 //BA.debugLineNum = 160;BA.debugLine="Dim m As Map = j.Tag";
_m = new anywheresoftware.b4a.objects.collections.Map();
_m = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_j._tag /*Object*/ ));
 //BA.debugLineNum = 161;BA.debugLine="Dim jsoup As jSoup";
_jsoup = new uk.co.gingerscrack.jSoup.jSoup();
 //BA.debugLineNum = 162;BA.debugLine="Dim ls As List = jsoup.getElementsByClass(job";
_ls = new anywheresoftware.b4a.objects.collections.List();
_ls = _jsoup.getElementsByClass(_job._getstring /*String*/ (),"postarea");
 //BA.debugLineNum = 163;BA.debugLine="Dim set As Float";
_set = 0f;
 //BA.debugLineNum = 164;BA.debugLine="If ls.Size >0 Then";
if (true) break;

case 33:
//if
this.state = 69;
if (_ls.getSize()>0) { 
this.state = 35;
}if (true) break;

case 35:
//C
this.state = 36;
 //BA.debugLineNum = 165;BA.debugLine="Dim l As List";
_l = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 166;BA.debugLine="l.Initialize";
_l.Initialize();
 //BA.debugLineNum = 167;BA.debugLine="Dim data As List";
_data = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 168;BA.debugLine="data.Initialize";
_data.Initialize();
 //BA.debugLineNum = 169;BA.debugLine="Select ts.isMorning";
if (true) break;

case 36:
//select
this.state = 53;
switch (BA.switchObjectToInt(parent._ts.isMorning /*boolean*/ ,anywheresoftware.b4a.keywords.Common.True,anywheresoftware.b4a.keywords.Common.False)) {
case 0: {
this.state = 38;
if (true) break;
}
case 1: {
this.state = 46;
if (true) break;
}
}
if (true) break;

case 38:
//C
this.state = 39;
 //BA.debugLineNum = 171;BA.debugLine="If ts.isOpen=True Then";
if (true) break;

case 39:
//if
this.state = 44;
if (parent._ts.isOpen /*boolean*/ ==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 41;
}else {
this.state = 43;
}if (true) break;

case 41:
//C
this.state = 44;
 //BA.debugLineNum = 172;BA.debugLine="data = 	jsoup.selectorElementText(ls.Get(0";
_data = _jsoup.selectorElementText(BA.ObjectToString(_ls.Get((int) (0))),"span");
 if (true) break;

case 43:
//C
this.state = 44;
 //BA.debugLineNum = 174;BA.debugLine="data = 	jsoup.selectorElementText(ls.Get(1";
_data = _jsoup.selectorElementText(BA.ObjectToString(_ls.Get((int) (1))),"span");
 if (true) break;

case 44:
//C
this.state = 53;
;
 if (true) break;

case 46:
//C
this.state = 47;
 //BA.debugLineNum = 178;BA.debugLine="If ts.isOpen=True Then";
if (true) break;

case 47:
//if
this.state = 52;
if (parent._ts.isOpen /*boolean*/ ==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 49;
}else {
this.state = 51;
}if (true) break;

case 49:
//C
this.state = 52;
 //BA.debugLineNum = 179;BA.debugLine="data = 	jsoup.selectorElementText(ls.Get(";
_data = _jsoup.selectorElementText(BA.ObjectToString(_ls.Get((int) (2))),"span");
 if (true) break;

case 51:
//C
this.state = 52;
 //BA.debugLineNum = 181;BA.debugLine="data = 	jsoup.selectorElementText(ls.Get(";
_data = _jsoup.selectorElementText(BA.ObjectToString(_ls.Get((int) (3))),"span");
 if (true) break;

case 52:
//C
this.state = 53;
;
 if (true) break;

case 53:
//C
this.state = 54;
;
 //BA.debugLineNum = 186;BA.debugLine="Log(data.Size)";
anywheresoftware.b4a.keywords.Common.LogImpl("8524371",BA.NumberToString(_data.getSize()),0);
 //BA.debugLineNum = 187;BA.debugLine="Log(\"===========\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524372","===========",0);
 //BA.debugLineNum = 189;BA.debugLine="Dim mp As Map";
_mp = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 190;BA.debugLine="mp.Initialize";
_mp.Initialize();
 //BA.debugLineNum = 191;BA.debugLine="If data.Size >0 Then";
if (true) break;

case 54:
//if
this.state = 68;
if (_data.getSize()>0) { 
this.state = 56;
}if (true) break;

case 56:
//C
this.state = 57;
 //BA.debugLineNum = 192;BA.debugLine="m.Put(\"title\",data.Get(0))";
_m.Put((Object)("title"),_data.Get((int) (0)));
 //BA.debugLineNum = 193;BA.debugLine="Dim dat As String = data.Get(2)";
_dat = BA.ObjectToString(_data.Get((int) (2)));
 //BA.debugLineNum = 194;BA.debugLine="Log(\"----------\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524379","----------",0);
 //BA.debugLineNum = 195;BA.debugLine="Dim dl As List =Regex.Split(\" \",dat)";
_dl = new anywheresoftware.b4a.objects.collections.List();
_dl = anywheresoftware.b4a.keywords.Common.ArrayToList(anywheresoftware.b4a.keywords.Common.Regex.Split(" ",_dat));
 //BA.debugLineNum = 196;BA.debugLine="set= dl.Get(0)";
_set = (float)(BA.ObjectToNumber(_dl.Get((int) (0))));
 //BA.debugLineNum = 199;BA.debugLine="Dim add As Float = dl.get(1) & dl.Get(2)";
_add = (float)(Double.parseDouble(BA.ObjectToString(_dl.Get((int) (1)))+BA.ObjectToString(_dl.Get((int) (2)))));
 //BA.debugLineNum = 200;BA.debugLine="Log(\"----\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524385","----",0);
 //BA.debugLineNum = 201;BA.debugLine="Log(\"xxxxxxxxxxx\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524386","xxxxxxxxxxx",0);
 //BA.debugLineNum = 203;BA.debugLine="Log(\"-----------\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524388","-----------",0);
 //BA.debugLineNum = 207;BA.debugLine="Log(\"xxxxxxxxxxxxxxxxxxx\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524392","xxxxxxxxxxxxxxxxxxx",0);
 //BA.debugLineNum = 208;BA.debugLine="Log(set)";
anywheresoftware.b4a.keywords.Common.LogImpl("8524393",BA.NumberToString(_set),0);
 //BA.debugLineNum = 209;BA.debugLine="Dim ss As String = set";
_ss = BA.NumberToString(_set);
 //BA.debugLineNum = 211;BA.debugLine="If ss <> \"0000. 00\" Then";
if (true) break;

case 57:
//if
this.state = 67;
if ((_ss).equals("0000. 00") == false) { 
this.state = 59;
}if (true) break;

case 59:
//C
this.state = 60;
 //BA.debugLineNum = 212;BA.debugLine="Dim r As Double =ss.SubString2(ss.IndexOf(";
_r = (double)(Double.parseDouble(_ss.substring((int) (_ss.indexOf(".")-1),(int) (_ss.indexOf(".")+2))));
 //BA.debugLineNum = 213;BA.debugLine="Dim addstr As String = add";
_addstr = BA.NumberToString(_add);
 //BA.debugLineNum = 214;BA.debugLine="Dim rs As Double = addstr.SubString2(addst";
_rs = (double)(Double.parseDouble(_addstr.substring((int) (_addstr.indexOf(".")-1),(int) (_addstr.indexOf(".")+2))));
 //BA.debugLineNum = 215;BA.debugLine="m.Put(\"fnum\",Calculate.AdjustDouble(r))";
_m.Put((Object)("fnum"),(Object)(parent._calculate._adjustdouble /*String*/ (_r)));
 //BA.debugLineNum = 216;BA.debugLine="m.Put(\"snum\",Calculate.AdjustDouble(rs))";
_m.Put((Object)("snum"),(Object)(parent._calculate._adjustdouble /*String*/ (_rs)));
 //BA.debugLineNum = 217;BA.debugLine="m.Put(\"set\",set)";
_m.Put((Object)("set"),(Object)(_set));
 //BA.debugLineNum = 218;BA.debugLine="m.Put(\"change\",add)";
_m.Put((Object)("change"),(Object)(_add));
 //BA.debugLineNum = 219;BA.debugLine="Log(add)";
anywheresoftware.b4a.keywords.Common.LogImpl("8524404",BA.NumberToString(_add),0);
 //BA.debugLineNum = 220;BA.debugLine="If ts.isMorning=True Then";
if (true) break;

case 60:
//if
this.state = 63;
if (parent._ts.isMorning /*boolean*/ ==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 62;
}if (true) break;

case 62:
//C
this.state = 63;
 //BA.debugLineNum = 221;BA.debugLine="Log(\"morning\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524406","morning",0);
 //BA.debugLineNum = 222;BA.debugLine="setlottotime = DateTime.TimeParse(\"12:05:";
parent._setlottotime = anywheresoftware.b4a.keywords.Common.DateTime.TimeParse("12:05:30");
 //BA.debugLineNum = 224;BA.debugLine="Dim jdlp As JSONGenerator";
_jdlp = new anywheresoftware.b4j.objects.collections.JSONParser.JSONGenerator();
 //BA.debugLineNum = 225;BA.debugLine="jdlp.Initialize(m)";
_jdlp.Initialize(_m);
 //BA.debugLineNum = 226;BA.debugLine="Calculate.jobtag = jdlp.ToString";
parent._calculate._jobtag /*String*/  = _jdlp.ToString();
 //BA.debugLineNum = 227;BA.debugLine="dlp(\"https://shwemyanmar2d.us/?q=SELECT *";
_dlp("https://shwemyanmar2d.us/?q=SELECT * FROM dailyresults ORDER BY date DESC");
 if (true) break;
;
 //BA.debugLineNum = 230;BA.debugLine="If ts.isMorning=False Then";

case 63:
//if
this.state = 66;
if (parent._ts.isMorning /*boolean*/ ==anywheresoftware.b4a.keywords.Common.False) { 
this.state = 65;
}if (true) break;

case 65:
//C
this.state = 66;
 //BA.debugLineNum = 231;BA.debugLine="Log(\"evening\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524416","evening",0);
 //BA.debugLineNum = 233;BA.debugLine="setlottotime = DateTime.TimeParse(\"14:03:";
parent._setlottotime = anywheresoftware.b4a.keywords.Common.DateTime.TimeParse("14:03:00");
 //BA.debugLineNum = 234;BA.debugLine="Dim mm As Map  = m";
_mm = new anywheresoftware.b4a.objects.collections.Map();
_mm = _m;
 //BA.debugLineNum = 235;BA.debugLine="Dim jdlp As JSONGenerator";
_jdlp = new anywheresoftware.b4j.objects.collections.JSONParser.JSONGenerator();
 //BA.debugLineNum = 236;BA.debugLine="jdlp.Initialize(mm)";
_jdlp.Initialize(_mm);
 //BA.debugLineNum = 237;BA.debugLine="Calculate.jobtag = jdlp.ToString";
parent._calculate._jobtag /*String*/  = _jdlp.ToString();
 //BA.debugLineNum = 238;BA.debugLine="dlp(\"https://shwemyanmar2d.us/live.php\")";
_dlp("https://shwemyanmar2d.us/live.php");
 if (true) break;

case 66:
//C
this.state = 67;
;
 if (true) break;

case 67:
//C
this.state = 68;
;
 if (true) break;

case 68:
//C
this.state = 69;
;
 if (true) break;

case 69:
//C
this.state = 186;
;
 if (true) break;

case 71:
//C
this.state = 72;
 //BA.debugLineNum = 250;BA.debugLine="Log(\"dmp\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524435","dmp",0);
 //BA.debugLineNum = 251;BA.debugLine="Log(job.GetString)";
anywheresoftware.b4a.keywords.Common.LogImpl("8524436",_job._getstring /*String*/ (),0);
 //BA.debugLineNum = 253;BA.debugLine="Dim  dlpp As String = Calculate.jobtag";
_dlpp = parent._calculate._jobtag /*String*/ ;
 //BA.debugLineNum = 255;BA.debugLine="Dim jsdlpp As JSONParser";
_jsdlpp = new anywheresoftware.b4j.objects.collections.JSONParser();
 //BA.debugLineNum = 256;BA.debugLine="jsdlpp.Initialize(dlpp)";
_jsdlpp.Initialize(_dlpp);
 //BA.debugLineNum = 257;BA.debugLine="Dim mddlpp As Map = jsdlpp.NextObject";
_mddlpp = new anywheresoftware.b4a.objects.collections.Map();
_mddlpp = _jsdlpp.NextObject();
 //BA.debugLineNum = 259;BA.debugLine="Dim jsondlp As JSONParser";
_jsondlp = new anywheresoftware.b4j.objects.collections.JSONParser();
 //BA.debugLineNum = 260;BA.debugLine="jsondlp.Initialize(job.GetString)";
_jsondlp.Initialize(_job._getstring /*String*/ ());
 //BA.debugLineNum = 261;BA.debugLine="Log(\"=========\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524446","=========",0);
 //BA.debugLineNum = 262;BA.debugLine="Dim lp As List = jsondlp.NextArray";
_lp = new anywheresoftware.b4a.objects.collections.List();
_lp = _jsondlp.NextArray();
 //BA.debugLineNum = 263;BA.debugLine="If lp.Size >0 Then";
if (true) break;

case 72:
//if
this.state = 183;
if (_lp.getSize()>0) { 
this.state = 74;
}if (true) break;

case 74:
//C
this.state = 75;
 //BA.debugLineNum = 265;BA.debugLine="Dim rtjson As JSONGenerator";
_rtjson = new anywheresoftware.b4j.objects.collections.JSONParser.JSONGenerator();
 //BA.debugLineNum = 267;BA.debugLine="Dim presult As String";
_presult = "";
 //BA.debugLineNum = 268;BA.debugLine="If ts.isMorning=True Then";
if (true) break;

case 75:
//if
this.state = 155;
if (parent._ts.isMorning /*boolean*/ ==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 77;
}else {
this.state = 119;
}if (true) break;

case 77:
//C
this.state = 78;
 //BA.debugLineNum = 269;BA.debugLine="Log(\"==============\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524454","==============",0);
 //BA.debugLineNum = 270;BA.debugLine="Dim mp As Map = lp.Get(0)";
_mp = new anywheresoftware.b4a.objects.collections.Map();
_mp = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_lp.Get((int) (0))));
 //BA.debugLineNum = 271;BA.debugLine="presult= mp.Get(\"430\")";
_presult = BA.ObjectToString(_mp.Get((Object)("430")));
 //BA.debugLineNum = 272;BA.debugLine="If presult.Contains(\"--\") Then";
if (true) break;

case 78:
//if
this.state = 81;
if (_presult.contains("--")) { 
this.state = 80;
}if (true) break;

case 80:
//C
this.state = 81;
 //BA.debugLineNum = 273;BA.debugLine="Dim mp1  As Map = lp.Get(1)";
_mp1 = new anywheresoftware.b4a.objects.collections.Map();
_mp1 = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_lp.Get((int) (1))));
 //BA.debugLineNum = 274;BA.debugLine="presult =mp1. Get(\"430\")";
_presult = BA.ObjectToString(_mp1.Get((Object)("430")));
 if (true) break;

case 81:
//C
this.state = 82;
;
 //BA.debugLineNum = 277;BA.debugLine="Log(lp)";
anywheresoftware.b4a.keywords.Common.LogImpl("8524462",BA.ObjectToString(_lp),0);
 //BA.debugLineNum = 278;BA.debugLine="Log(mp1)";
anywheresoftware.b4a.keywords.Common.LogImpl("8524463",BA.ObjectToString(_mp1),0);
 //BA.debugLineNum = 280;BA.debugLine="Log(\"><<><><>><><><><><><>><><><>\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524465","><<><><>><><><><><><>><><><>",0);
 //BA.debugLineNum = 283;BA.debugLine="Dim ids As List = Calculate.GenerateThreeGr";
_ids = new anywheresoftware.b4a.objects.collections.List();
_ids = parent._calculate._generatethreegradeidsfromsingledigit /*anywheresoftware.b4a.objects.collections.List*/ (parent._calculate._digitsummod10 /*int*/ ((int)(Double.parseDouble(_presult))));
 //BA.debugLineNum = 285;BA.debugLine="Dim flist As List";
_flist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 286;BA.debugLine="flist.Initialize";
_flist.Initialize();
 //BA.debugLineNum = 287;BA.debugLine="Dim slist As List";
_slist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 288;BA.debugLine="slist.Initialize";
_slist.Initialize();
 //BA.debugLineNum = 290;BA.debugLine="For Each id As String In ids";
if (true) break;

case 82:
//for
this.state = 95;
group142 = _ids;
index142 = 0;
groupLen142 = group142.getSize();
this.state = 197;
if (true) break;

case 197:
//C
this.state = 95;
if (index142 < groupLen142) {
this.state = 84;
_id = BA.ObjectToString(group142.Get(index142));}
if (true) break;

case 198:
//C
this.state = 197;
index142++;
if (true) break;

case 84:
//C
this.state = 85;
 //BA.debugLineNum = 293;BA.debugLine="If id.Contains(Calculate.MostFrequentDigit";
if (true) break;

case 85:
//if
this.state = 94;
if (_id.contains(BA.NumberToString(parent._calculate._mostfrequentdigit /*int*/ (BA.ObjectToString(_mddlpp.Get((Object)("fnum"))))))) { 
this.state = 87;
}else {
this.state = 89;
}if (true) break;

case 87:
//C
this.state = 94;
 if (true) break;

case 89:
//C
this.state = 90;
 //BA.debugLineNum = 295;BA.debugLine="Dim ls As List = Calculate.CombineDigitWi";
_ls = new anywheresoftware.b4a.objects.collections.List();
_ls = parent._calculate._combinedigitwithlist /*anywheresoftware.b4a.objects.collections.List*/ (parent._calculate._mostfrequentdigit /*int*/ (BA.ObjectToString(_mddlpp.Get((Object)("fnum")))),_id);
 //BA.debugLineNum = 296;BA.debugLine="For i = 0 To ls.Size -1";
if (true) break;

case 90:
//for
this.state = 93;
step146 = 1;
limit146 = (int) (_ls.getSize()-1);
_i = (int) (0) ;
this.state = 199;
if (true) break;

case 199:
//C
this.state = 93;
if ((step146 > 0 && _i <= limit146) || (step146 < 0 && _i >= limit146)) this.state = 92;
if (true) break;

case 200:
//C
this.state = 199;
_i = ((int)(0 + _i + step146)) ;
if (true) break;

case 92:
//C
this.state = 200;
 //BA.debugLineNum = 297;BA.debugLine="Dim nm As String = ls.Get(i)";
_nm = BA.ObjectToString(_ls.Get(_i));
 //BA.debugLineNum = 299;BA.debugLine="flist.Add(nm)";
_flist.Add((Object)(_nm));
 if (true) break;
if (true) break;

case 93:
//C
this.state = 94;
;
 if (true) break;

case 94:
//C
this.state = 198;
;
 if (true) break;
if (true) break;

case 95:
//C
this.state = 96;
;
 //BA.debugLineNum = 305;BA.debugLine="Log(\"xxxxxxxxxxxxxx============\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8524490","xxxxxxxxxxxxxx============",0);
 //BA.debugLineNum = 307;BA.debugLine="For Each id As String In ids";
if (true) break;

case 96:
//for
this.state = 109;
group153 = _ids;
index153 = 0;
groupLen153 = group153.getSize();
this.state = 201;
if (true) break;

case 201:
//C
this.state = 109;
if (index153 < groupLen153) {
this.state = 98;
_id = BA.ObjectToString(group153.Get(index153));}
if (true) break;

case 202:
//C
this.state = 201;
index153++;
if (true) break;

case 98:
//C
this.state = 99;
 //BA.debugLineNum = 308;BA.debugLine="If id.Contains(Calculate.MostFrequentDigit";
if (true) break;

case 99:
//if
this.state = 108;
if (_id.contains(BA.NumberToString(parent._calculate._mostfrequentdigit /*int*/ (BA.ObjectToString(_mddlpp.Get((Object)("snum"))))))) { 
this.state = 101;
}else {
this.state = 103;
}if (true) break;

case 101:
//C
this.state = 108;
 if (true) break;

case 103:
//C
this.state = 104;
 //BA.debugLineNum = 310;BA.debugLine="Dim ls As List = Calculate.CombineDigitWi";
_ls = new anywheresoftware.b4a.objects.collections.List();
_ls = parent._calculate._combinedigitwithlist /*anywheresoftware.b4a.objects.collections.List*/ (parent._calculate._mostfrequentdigit /*int*/ (BA.ObjectToString(_mddlpp.Get((Object)("snum")))),_id);
 //BA.debugLineNum = 311;BA.debugLine="For i = 0 To ls.Size -1";
if (true) break;

case 104:
//for
this.state = 107;
step157 = 1;
limit157 = (int) (_ls.getSize()-1);
_i = (int) (0) ;
this.state = 203;
if (true) break;

case 203:
//C
this.state = 107;
if ((step157 > 0 && _i <= limit157) || (step157 < 0 && _i >= limit157)) this.state = 106;
if (true) break;

case 204:
//C
this.state = 203;
_i = ((int)(0 + _i + step157)) ;
if (true) break;

case 106:
//C
this.state = 204;
 //BA.debugLineNum = 312;BA.debugLine="Dim nm As String = ls.Get(i)";
_nm = BA.ObjectToString(_ls.Get(_i));
 //BA.debugLineNum = 314;BA.debugLine="slist.Add(nm)";
_slist.Add((Object)(_nm));
 if (true) break;
if (true) break;

case 107:
//C
this.state = 108;
;
 if (true) break;

case 108:
//C
this.state = 202;
;
 if (true) break;
if (true) break;

case 109:
//C
this.state = 110;
;
 //BA.debugLineNum = 319;BA.debugLine="Dim ftext As String";
_ftext = "";
 //BA.debugLineNum = 320;BA.debugLine="Dim stext As String";
_stext = "";
 //BA.debugLineNum = 322;BA.debugLine="For b = 0 To flist.Size -1";
if (true) break;

case 110:
//for
this.state = 113;
step165 = 1;
limit165 = (int) (_flist.getSize()-1);
_b = (int) (0) ;
this.state = 205;
if (true) break;

case 205:
//C
this.state = 113;
if ((step165 > 0 && _b <= limit165) || (step165 < 0 && _b >= limit165)) this.state = 112;
if (true) break;

case 206:
//C
this.state = 205;
_b = ((int)(0 + _b + step165)) ;
if (true) break;

case 112:
//C
this.state = 206;
 //BA.debugLineNum = 323;BA.debugLine="ftext =ftext & \"   \"& \"++\"&flist.Get(b)&\"";
_ftext = _ftext+"   "+"++"+BA.ObjectToString(_flist.Get(_b))+" ";
 if (true) break;
if (true) break;

case 113:
//C
this.state = 114;
;
 //BA.debugLineNum = 325;BA.debugLine="ftext = \"<strong>\"& ftext &\"</strong><br><b";
_ftext = "<strong>"+_ftext+"</strong><br><br>";
 //BA.debugLineNum = 326;BA.debugLine="For a = 0 To slist.Size -1";
if (true) break;

case 114:
//for
this.state = 117;
step169 = 1;
limit169 = (int) (_slist.getSize()-1);
_a = (int) (0) ;
this.state = 207;
if (true) break;

case 207:
//C
this.state = 117;
if ((step169 > 0 && _a <= limit169) || (step169 < 0 && _a >= limit169)) this.state = 116;
if (true) break;

case 208:
//C
this.state = 207;
_a = ((int)(0 + _a + step169)) ;
if (true) break;

case 116:
//C
this.state = 208;
 //BA.debugLineNum = 327;BA.debugLine="stext =stext & \"   \"& \"++\"&slist.Get(a) &\"";
_stext = _stext+"   "+"++"+BA.ObjectToString(_slist.Get(_a))+" ";
 if (true) break;
if (true) break;

case 117:
//C
this.state = 155;
;
 //BA.debugLineNum = 329;BA.debugLine="stext = \"<strong>\"& stext &\"</strong><br>\"";
_stext = "<strong>"+_stext+"</strong><br>";
 //BA.debugLineNum = 330;BA.debugLine="mddlpp.Put(\"text1\",ftext)";
_mddlpp.Put((Object)("text1"),(Object)(_ftext));
 //BA.debugLineNum = 331;BA.debugLine="mddlpp.Put(\"text2\",stext)";
_mddlpp.Put((Object)("text2"),(Object)(_stext));
 //BA.debugLineNum = 333;BA.debugLine="rtjson.Initialize(mddlpp)";
_rtjson.Initialize(_mddlpp);
 if (true) break;

case 119:
//C
this.state = 120;
 //BA.debugLineNum = 387;BA.debugLine="Dim mp As Map = lp.Get(0)";
_mp = new anywheresoftware.b4a.objects.collections.Map();
_mp = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_lp.Get((int) (0))));
 //BA.debugLineNum = 388;BA.debugLine="presult= mp.Get(\"1200\")";
_presult = BA.ObjectToString(_mp.Get((Object)("1200")));
 //BA.debugLineNum = 389;BA.debugLine="Dim ids As List = Calculate.GenerateThreeGr";
_ids = new anywheresoftware.b4a.objects.collections.List();
_ids = parent._calculate._generatethreegradeidsfromsingledigit /*anywheresoftware.b4a.objects.collections.List*/ (parent._calculate._digitsummod10 /*int*/ ((int)(Double.parseDouble(_presult))));
 //BA.debugLineNum = 390;BA.debugLine="Dim flist As List";
_flist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 391;BA.debugLine="flist.Initialize";
_flist.Initialize();
 //BA.debugLineNum = 392;BA.debugLine="Dim slist As List";
_slist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 393;BA.debugLine="slist.Initialize";
_slist.Initialize();
 //BA.debugLineNum = 394;BA.debugLine="For Each id As String In ids";
if (true) break;

case 120:
//for
this.state = 133;
group184 = _ids;
index184 = 0;
groupLen184 = group184.getSize();
this.state = 209;
if (true) break;

case 209:
//C
this.state = 133;
if (index184 < groupLen184) {
this.state = 122;
_id = BA.ObjectToString(group184.Get(index184));}
if (true) break;

case 210:
//C
this.state = 209;
index184++;
if (true) break;

case 122:
//C
this.state = 123;
 //BA.debugLineNum = 397;BA.debugLine="If id.Contains(Calculate.MostFrequentDigit";
if (true) break;

case 123:
//if
this.state = 132;
if (_id.contains(BA.NumberToString(parent._calculate._mostfrequentdigit /*int*/ (BA.ObjectToString(_mddlpp.Get((Object)("fnum"))))))) { 
this.state = 125;
}else {
this.state = 127;
}if (true) break;

case 125:
//C
this.state = 132;
 if (true) break;

case 127:
//C
this.state = 128;
 //BA.debugLineNum = 399;BA.debugLine="Dim ls As List = Calculate.CombineDigitWi";
_ls = new anywheresoftware.b4a.objects.collections.List();
_ls = parent._calculate._combinedigitwithlist /*anywheresoftware.b4a.objects.collections.List*/ (parent._calculate._mostfrequentdigit /*int*/ (BA.ObjectToString(_mddlpp.Get((Object)("fnum")))),_id);
 //BA.debugLineNum = 400;BA.debugLine="For i = 0 To ls.Size -1";
if (true) break;

case 128:
//for
this.state = 131;
step188 = 1;
limit188 = (int) (_ls.getSize()-1);
_i = (int) (0) ;
this.state = 211;
if (true) break;

case 211:
//C
this.state = 131;
if ((step188 > 0 && _i <= limit188) || (step188 < 0 && _i >= limit188)) this.state = 130;
if (true) break;

case 212:
//C
this.state = 211;
_i = ((int)(0 + _i + step188)) ;
if (true) break;

case 130:
//C
this.state = 212;
 //BA.debugLineNum = 401;BA.debugLine="Dim nm As String = ls.Get(i)";
_nm = BA.ObjectToString(_ls.Get(_i));
 //BA.debugLineNum = 403;BA.debugLine="flist.Add(nm)";
_flist.Add((Object)(_nm));
 if (true) break;
if (true) break;

case 131:
//C
this.state = 132;
;
 if (true) break;

case 132:
//C
this.state = 210;
;
 if (true) break;
if (true) break;
;
 //BA.debugLineNum = 410;BA.debugLine="For Each id As String In ids";

case 133:
//for
this.state = 146;
group194 = _ids;
index194 = 0;
groupLen194 = group194.getSize();
this.state = 213;
if (true) break;

case 213:
//C
this.state = 146;
if (index194 < groupLen194) {
this.state = 135;
_id = BA.ObjectToString(group194.Get(index194));}
if (true) break;

case 214:
//C
this.state = 213;
index194++;
if (true) break;

case 135:
//C
this.state = 136;
 //BA.debugLineNum = 412;BA.debugLine="If id.Contains(Calculate.MostFrequentDigit";
if (true) break;

case 136:
//if
this.state = 145;
if (_id.contains(BA.NumberToString(parent._calculate._mostfrequentdigit /*int*/ (BA.ObjectToString(_mddlpp.Get((Object)("snum"))))))) { 
this.state = 138;
}else {
this.state = 140;
}if (true) break;

case 138:
//C
this.state = 145;
 if (true) break;

case 140:
//C
this.state = 141;
 //BA.debugLineNum = 414;BA.debugLine="Dim ls As List = Calculate.CombineDigitWi";
_ls = new anywheresoftware.b4a.objects.collections.List();
_ls = parent._calculate._combinedigitwithlist /*anywheresoftware.b4a.objects.collections.List*/ (parent._calculate._mostfrequentdigit /*int*/ (BA.ObjectToString(_mddlpp.Get((Object)("snum")))),_id);
 //BA.debugLineNum = 415;BA.debugLine="For i = 0 To ls.Size -1";
if (true) break;

case 141:
//for
this.state = 144;
step198 = 1;
limit198 = (int) (_ls.getSize()-1);
_i = (int) (0) ;
this.state = 215;
if (true) break;

case 215:
//C
this.state = 144;
if ((step198 > 0 && _i <= limit198) || (step198 < 0 && _i >= limit198)) this.state = 143;
if (true) break;

case 216:
//C
this.state = 215;
_i = ((int)(0 + _i + step198)) ;
if (true) break;

case 143:
//C
this.state = 216;
 //BA.debugLineNum = 416;BA.debugLine="Dim nm As String = ls.Get(i)";
_nm = BA.ObjectToString(_ls.Get(_i));
 //BA.debugLineNum = 418;BA.debugLine="slist.Add(nm)";
_slist.Add((Object)(_nm));
 if (true) break;
if (true) break;

case 144:
//C
this.state = 145;
;
 if (true) break;

case 145:
//C
this.state = 214;
;
 if (true) break;
if (true) break;

case 146:
//C
this.state = 147;
;
 //BA.debugLineNum = 424;BA.debugLine="Dim ftext As String";
_ftext = "";
 //BA.debugLineNum = 425;BA.debugLine="Dim stext As String";
_stext = "";
 //BA.debugLineNum = 427;BA.debugLine="For b = 0 To flist.Size -1";
if (true) break;

case 147:
//for
this.state = 150;
step206 = 1;
limit206 = (int) (_flist.getSize()-1);
_b = (int) (0) ;
this.state = 217;
if (true) break;

case 217:
//C
this.state = 150;
if ((step206 > 0 && _b <= limit206) || (step206 < 0 && _b >= limit206)) this.state = 149;
if (true) break;

case 218:
//C
this.state = 217;
_b = ((int)(0 + _b + step206)) ;
if (true) break;

case 149:
//C
this.state = 218;
 //BA.debugLineNum = 428;BA.debugLine="ftext =ftext & \" \"& \"++\"&flist.Get(b)&\" \"";
_ftext = _ftext+" "+"++"+BA.ObjectToString(_flist.Get(_b))+" ";
 if (true) break;
if (true) break;

case 150:
//C
this.state = 151;
;
 //BA.debugLineNum = 430;BA.debugLine="ftext = \"<strong>\"& ftext &\"<br><br>\"";
_ftext = "<strong>"+_ftext+"<br><br>";
 //BA.debugLineNum = 431;BA.debugLine="For a = 0 To slist.Size -1";
if (true) break;

case 151:
//for
this.state = 154;
step210 = 1;
limit210 = (int) (_slist.getSize()-1);
_a = (int) (0) ;
this.state = 219;
if (true) break;

case 219:
//C
this.state = 154;
if ((step210 > 0 && _a <= limit210) || (step210 < 0 && _a >= limit210)) this.state = 153;
if (true) break;

case 220:
//C
this.state = 219;
_a = ((int)(0 + _a + step210)) ;
if (true) break;

case 153:
//C
this.state = 220;
 //BA.debugLineNum = 432;BA.debugLine="Log(stext)";
anywheresoftware.b4a.keywords.Common.LogImpl("8524617",_stext,0);
 //BA.debugLineNum = 433;BA.debugLine="stext =stext & \" \"& \"++\"&slist.Get(a) &\" \"";
_stext = _stext+" "+"++"+BA.ObjectToString(_slist.Get(_a))+" ";
 if (true) break;
if (true) break;

case 154:
//C
this.state = 155;
;
 //BA.debugLineNum = 435;BA.debugLine="stext = \"\"& stext &\"</strong><br>\"";
_stext = ""+_stext+"</strong><br>";
 //BA.debugLineNum = 436;BA.debugLine="mddlpp.Put(\"text1\",ftext)";
_mddlpp.Put((Object)("text1"),(Object)(_ftext));
 //BA.debugLineNum = 437;BA.debugLine="mddlpp.Put(\"text2\",stext)";
_mddlpp.Put((Object)("text2"),(Object)(_stext));
 //BA.debugLineNum = 439;BA.debugLine="rtjson.Initialize(mddlpp)";
_rtjson.Initialize(_mddlpp);
 if (true) break;

case 155:
//C
this.state = 156;
;
 //BA.debugLineNum = 448;BA.debugLine="Dim postm As Map";
_postm = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 449;BA.debugLine="postm.Initialize";
_postm.Initialize();
 //BA.debugLineNum = 450;BA.debugLine="postm.Put(\"date\",mddlpp.Get(\"date\"))";
_postm.Put((Object)("date"),_mddlpp.Get((Object)("date")));
 //BA.debugLineNum = 451;BA.debugLine="Dim mdata As Map";
_mdata = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 452;BA.debugLine="mdata.Initialize";
_mdata.Initialize();
 //BA.debugLineNum = 453;BA.debugLine="mdata.Put(\"index\",mddlpp.Get(\"set\"))";
_mdata.Put((Object)("index"),_mddlpp.Get((Object)("set")));
 //BA.debugLineNum = 454;BA.debugLine="mdata.Put(\"change\",mddlpp.Get(\"change\"))";
_mdata.Put((Object)("change"),_mddlpp.Get((Object)("change")));
 //BA.debugLineNum = 455;BA.debugLine="If ts.isOpen= True Then";
if (true) break;

case 156:
//if
this.state = 159;
if (parent._ts.isOpen /*boolean*/ ==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 158;
}if (true) break;

case 158:
//C
this.state = 159;
 //BA.debugLineNum = 456;BA.debugLine="mdata.Put(\"highlights\",mddlpp.Get(\"text1\")&";
_mdata.Put((Object)("highlights"),(Object)(BA.ObjectToString(_mddlpp.Get((Object)("text1")))+BA.ObjectToString(_mddlpp.Get((Object)("text2")))));
 if (true) break;
;
 //BA.debugLineNum = 459;BA.debugLine="Select ts.isMorning";

case 159:
//select
this.state = 176;
switch (BA.switchObjectToInt(parent._ts.isMorning /*boolean*/ ,anywheresoftware.b4a.keywords.Common.True,anywheresoftware.b4a.keywords.Common.False)) {
case 0: {
this.state = 161;
if (true) break;
}
case 1: {
this.state = 169;
if (true) break;
}
}
if (true) break;

case 161:
//C
this.state = 162;
 //BA.debugLineNum = 461;BA.debugLine="If ts.isOpen = True Then";
if (true) break;

case 162:
//if
this.state = 167;
if (parent._ts.isOpen /*boolean*/ ==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 164;
}else {
this.state = 166;
}if (true) break;

case 164:
//C
this.state = 167;
 //BA.debugLineNum = 462;BA.debugLine="postm.Put(\"morning_open\",mdata)";
_postm.Put((Object)("morning_open"),(Object)(_mdata.getObject()));
 if (true) break;

case 166:
//C
this.state = 167;
 //BA.debugLineNum = 464;BA.debugLine="postm.Put(\"morning_close\",mdata)";
_postm.Put((Object)("morning_close"),(Object)(_mdata.getObject()));
 if (true) break;

case 167:
//C
this.state = 176;
;
 if (true) break;

case 169:
//C
this.state = 170;
 //BA.debugLineNum = 467;BA.debugLine="If ts.isOpen = True Then";
if (true) break;

case 170:
//if
this.state = 175;
if (parent._ts.isOpen /*boolean*/ ==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 172;
}else {
this.state = 174;
}if (true) break;

case 172:
//C
this.state = 175;
 //BA.debugLineNum = 468;BA.debugLine="postm.Put(\"afternoon_open\",mdata)";
_postm.Put((Object)("afternoon_open"),(Object)(_mdata.getObject()));
 if (true) break;

case 174:
//C
this.state = 175;
 //BA.debugLineNum = 470;BA.debugLine="postm.Put(\"afternoon_close\",mdata)";
_postm.Put((Object)("afternoon_close"),(Object)(_mdata.getObject()));
 if (true) break;

case 175:
//C
this.state = 176;
;
 if (true) break;

case 176:
//C
this.state = 177;
;
 //BA.debugLineNum = 474;BA.debugLine="Dim finalpostjson As JSONGenerator";
_finalpostjson = new anywheresoftware.b4j.objects.collections.JSONParser.JSONGenerator();
 //BA.debugLineNum = 475;BA.debugLine="finalpostjson.Initialize(postm)";
_finalpostjson.Initialize(_postm);
 //BA.debugLineNum = 477;BA.debugLine="Log(finalpostjson.ToString)";
anywheresoftware.b4a.keywords.Common.LogImpl("8524662",_finalpostjson.ToString(),0);
 //BA.debugLineNum = 478;BA.debugLine="If ts.isOpen=True Then";
if (true) break;

case 177:
//if
this.state = 182;
if (parent._ts.isOpen /*boolean*/ ==anywheresoftware.b4a.keywords.Common.True) { 
this.state = 179;
}else {
this.state = 181;
}if (true) break;

case 179:
//C
this.state = 182;
 //BA.debugLineNum = 479;BA.debugLine="PoststockData(finalpostjson.ToString)";
_poststockdata(_finalpostjson.ToString());
 if (true) break;

case 181:
//C
this.state = 182;
 //BA.debugLineNum = 481;BA.debugLine="postCloseData(finalpostjson.ToString)";
_postclosedata(_finalpostjson.ToString());
 if (true) break;

case 182:
//C
this.state = 183;
;
 if (true) break;

case 183:
//C
this.state = 186;
;
 if (true) break;

case 185:
//C
this.state = 186;
 //BA.debugLineNum = 485;BA.debugLine="timer.Enabled=True";
parent._timer.setEnabled(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 487;BA.debugLine="Log(job.GetString)";
anywheresoftware.b4a.keywords.Common.LogImpl("8524672",_job._getstring /*String*/ (),0);
 if (true) break;

case 186:
//C
this.state = 187;
;
 if (true) break;

case 187:
//C
this.state = 190;
;
 if (true) break;

case 189:
//C
this.state = 190;
this.catchState = 0;
 //BA.debugLineNum = 491;BA.debugLine="Log(LastException)";
anywheresoftware.b4a.keywords.Common.LogImpl("8524676",BA.ObjectToString(anywheresoftware.b4a.keywords.Common.LastException(ba)),0);
 if (true) break;
if (true) break;

case 190:
//C
this.state = -1;
this.catchState = 0;
;
 //BA.debugLineNum = 493;BA.debugLine="End Sub";
if (true) break;
}} 
       catch (Exception e0) {
			
if (catchState == 0)
    throw e0;
else {
    state = catchState;
ba.setLastException(e0);}
            }
        }
    }
}
public static String  _postclosedata(String _data) throws Exception{
b4j.example.httpjob _j = null;
 //BA.debugLineNum = 77;BA.debugLine="Sub postCloseData(data As String)";
 //BA.debugLineNum = 78;BA.debugLine="Dim j As HttpJob";
_j = new b4j.example.httpjob();
 //BA.debugLineNum = 79;BA.debugLine="j.Initialize(\"poststockdata\",Me)";
_j._initialize /*String*/ (ba,"poststockdata",main.getObject());
 //BA.debugLineNum = 80;BA.debugLine="j.PostString(stockserver&\"api/market-data-close\",";
_j._poststring /*String*/ (_stockserver+"api/market-data-close",_data);
 //BA.debugLineNum = 81;BA.debugLine="End Sub";
return "";
}
public static String  _poststockdata(String _data) throws Exception{
b4j.example.httpjob _j = null;
 //BA.debugLineNum = 70;BA.debugLine="Sub PoststockData (data As String)";
 //BA.debugLineNum = 71;BA.debugLine="Dim j As HttpJob";
_j = new b4j.example.httpjob();
 //BA.debugLineNum = 72;BA.debugLine="j.Initialize(\"poststockdata\",Me)";
_j._initialize /*String*/ (ba,"poststockdata",main.getObject());
 //BA.debugLineNum = 73;BA.debugLine="j.PostString(stockserver&\"api/market-data-analysi";
_j._poststring /*String*/ (_stockserver+"api/market-data-analysis",_data);
 //BA.debugLineNum = 74;BA.debugLine="End Sub";
return "";
}

private static boolean processGlobalsRun;
public static void initializeProcessGlobals() {
    
    if (main.processGlobalsRun == false) {
	    main.processGlobalsRun = true;
		try {
		        main._process_globals();
calculate._process_globals();
httputils2service._process_globals();
		
        } catch (Exception e) {
			throw new RuntimeException(e);
		}
    }
}public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 7;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 8;BA.debugLine="Dim jdata As String";
_jdata = "";
 //BA.debugLineNum = 9;BA.debugLine="Dim livetimer As Timer";
_livetimer = new anywheresoftware.b4a.objects.Timer();
 //BA.debugLineNum = 10;BA.debugLine="Dim server As String = \"http://app.shwemyanmar2d.";
_server = "http://app.shwemyanmar2d.us/";
 //BA.debugLineNum = 11;BA.debugLine="Dim lserver  As String = \"http://localhost:1411\"";
_lserver = "http://localhost:1411";
 //BA.debugLineNum = 12;BA.debugLine="Dim site As String = \"https://www.lottosociety.co";
_site = "https://www.lottosociety.com/index.php?board=4.0";
 //BA.debugLineNum = 13;BA.debugLine="Dim dateList As List";
_datelist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 14;BA.debugLine="Dim idlist As List";
_idlist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 15;BA.debugLine="Dim TopicsList As List";
_topicslist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 16;BA.debugLine="Dim mainlist As List";
_mainlist = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 17;BA.debugLine="Dim setlotto As String";
_setlotto = "";
 //BA.debugLineNum = 18;BA.debugLine="Dim setlottotime As Long";
_setlottotime = 0L;
 //BA.debugLineNum = 19;BA.debugLine="Type tiemandset(isOpen As Boolean,isMorning As Bo";
;
 //BA.debugLineNum = 20;BA.debugLine="Dim ts As tiemandset";
_ts = new b4j.example.main._tiemandset();
 //BA.debugLineNum = 21;BA.debugLine="Dim stockserver As String = \"https://thaistockana";
_stockserver = "https://thaistockanalysis.com/";
 //BA.debugLineNum = 23;BA.debugLine="Dim timer As Timer";
_timer = new anywheresoftware.b4a.objects.Timer();
 //BA.debugLineNum = 24;BA.debugLine="End Sub";
return "";
}
public static String  _selectparttime(long _dt) throws Exception{
 //BA.debugLineNum = 35;BA.debugLine="Sub selectParttime(dt As Long)";
 //BA.debugLineNum = 36;BA.debugLine="Log(\"check time\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8131073","check time",0);
 //BA.debugLineNum = 37;BA.debugLine="If dt > DateTime.TimeParse(\"9:32:00\") And dt < Da";
if (_dt>anywheresoftware.b4a.keywords.Common.DateTime.TimeParse("9:32:00") && _dt<anywheresoftware.b4a.keywords.Common.DateTime.TimeParse("9:32:03")) { 
 //BA.debugLineNum = 38;BA.debugLine="ts.isMorning=True";
_ts.isMorning /*boolean*/  = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 39;BA.debugLine="ts.isOpen = True";
_ts.isOpen /*boolean*/  = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 40;BA.debugLine="download";
_download();
 //BA.debugLineNum = 41;BA.debugLine="Log(\"morning Open\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8131078","morning Open",0);
 //BA.debugLineNum = 42;BA.debugLine="timer.Enabled=False";
_timer.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 }else if(_dt>anywheresoftware.b4a.keywords.Common.DateTime.TimeParse("12:03:00") && _dt<anywheresoftware.b4a.keywords.Common.DateTime.TimeParse("12:03:03")) { 
 //BA.debugLineNum = 44;BA.debugLine="Log(\"morning Close\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8131081","morning Close",0);
 //BA.debugLineNum = 45;BA.debugLine="Log(\"mN Close\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8131082","mN Close",0);
 //BA.debugLineNum = 46;BA.debugLine="ts.isMorning=True";
_ts.isMorning /*boolean*/  = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 47;BA.debugLine="ts.isOpen=False";
_ts.isOpen /*boolean*/  = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 49;BA.debugLine="download";
_download();
 //BA.debugLineNum = 50;BA.debugLine="timer.Enabled=False";
_timer.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 }else if(_dt>anywheresoftware.b4a.keywords.Common.DateTime.TimeParse("13:33:00") && _dt<anywheresoftware.b4a.keywords.Common.DateTime.TimeParse("13:33:03")) { 
 //BA.debugLineNum = 53;BA.debugLine="ts.isMorning=False";
_ts.isMorning /*boolean*/  = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 54;BA.debugLine="ts.isOpen=True";
_ts.isOpen /*boolean*/  = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 55;BA.debugLine="download";
_download();
 //BA.debugLineNum = 56;BA.debugLine="Log(\"Afternoon_Open\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8131093","Afternoon_Open",0);
 //BA.debugLineNum = 58;BA.debugLine="timer.Enabled =False";
_timer.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 }else if(_dt>anywheresoftware.b4a.keywords.Common.DateTime.TimeParse("16:13:00") && _dt<anywheresoftware.b4a.keywords.Common.DateTime.TimeParse("16:13:03")) { 
 //BA.debugLineNum = 61;BA.debugLine="ts.isMorning=False";
_ts.isMorning /*boolean*/  = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 62;BA.debugLine="ts.isOpen=False";
_ts.isOpen /*boolean*/  = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 63;BA.debugLine="download";
_download();
 //BA.debugLineNum = 64;BA.debugLine="Log(\"Afternoon Close\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8131101","Afternoon Close",0);
 //BA.debugLineNum = 65;BA.debugLine="timer.Enabled=False";
_timer.setEnabled(anywheresoftware.b4a.keywords.Common.False);
 };
 //BA.debugLineNum = 67;BA.debugLine="End Sub";
return "";
}
public static String  _thaitoengdate(String _thaitext) throws Exception{
anywheresoftware.b4a.objects.collections.Map _months = null;
anywheresoftware.b4a.keywords.Regex.MatcherWrapper _m = null;
int _day = 0;
String _monthname = "";
int _yearthai = 0;
int _month = 0;
int _year = 0;
 //BA.debugLineNum = 496;BA.debugLine="Sub ThaiToEngDate(thaiText As String) As String";
 //BA.debugLineNum = 497;BA.debugLine="Dim months As Map";
_months = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 498;BA.debugLine="months.Initialize";
_months.Initialize();
 //BA.debugLineNum = 499;BA.debugLine="months.Put(\"มกราคม\", 1)";
_months.Put((Object)("มกราคม"),(Object)(1));
 //BA.debugLineNum = 500;BA.debugLine="months.Put(\"กุมภาพันธ์\", 2)";
_months.Put((Object)("กุมภาพันธ์"),(Object)(2));
 //BA.debugLineNum = 501;BA.debugLine="months.Put(\"มีนาคม\", 3)";
_months.Put((Object)("มีนาคม"),(Object)(3));
 //BA.debugLineNum = 502;BA.debugLine="months.Put(\"เมษายน\", 4)";
_months.Put((Object)("เมษายน"),(Object)(4));
 //BA.debugLineNum = 503;BA.debugLine="months.Put(\"พฤษภาคม\", 5)";
_months.Put((Object)("พฤษภาคม"),(Object)(5));
 //BA.debugLineNum = 504;BA.debugLine="months.Put(\"มิถุนายน\", 6)";
_months.Put((Object)("มิถุนายน"),(Object)(6));
 //BA.debugLineNum = 505;BA.debugLine="months.Put(\"กรกฎาคม\", 7)";
_months.Put((Object)("กรกฎาคม"),(Object)(7));
 //BA.debugLineNum = 506;BA.debugLine="months.Put(\"สิงหาคม\", 8)";
_months.Put((Object)("สิงหาคม"),(Object)(8));
 //BA.debugLineNum = 507;BA.debugLine="months.Put(\"กันยายน\", 9)";
_months.Put((Object)("กันยายน"),(Object)(9));
 //BA.debugLineNum = 508;BA.debugLine="months.Put(\"ตุลาคม\", 10)";
_months.Put((Object)("ตุลาคม"),(Object)(10));
 //BA.debugLineNum = 509;BA.debugLine="months.Put(\"พฤศจิกายน\", 11)";
_months.Put((Object)("พฤศจิกายน"),(Object)(11));
 //BA.debugLineNum = 510;BA.debugLine="months.Put(\"ธันวาคม\", 12)";
_months.Put((Object)("ธันวาคม"),(Object)(12));
 //BA.debugLineNum = 512;BA.debugLine="thaiText = thaiText.Replace(\"กรกฏาคม\", \"กรกฎาคม\")";
_thaitext = _thaitext.replace("กรกฏาคม","กรกฎาคม");
 //BA.debugLineNum = 513;BA.debugLine="thaiText = thaiText.Replace(\"พฤศจกายน\", \"พฤศจิกาย";
_thaitext = _thaitext.replace("พฤศจกายน","พฤศจิกายน");
 //BA.debugLineNum = 514;BA.debugLine="thaiText = thaiText.Replace(\"เมษายนยน\", \"เมษายน\")";
_thaitext = _thaitext.replace("เมษายนยน","เมษายน");
 //BA.debugLineNum = 516;BA.debugLine="Dim m As Matcher = Regex.Matcher(\"(\\d{1,2})\\s([ก-";
_m = new anywheresoftware.b4a.keywords.Regex.MatcherWrapper();
_m = anywheresoftware.b4a.keywords.Common.Regex.Matcher("(\\d{1,2})\\s([ก-๙]+)\\s(\\d{4})",_thaitext);
 //BA.debugLineNum = 517;BA.debugLine="If m.Find Then";
if (_m.Find()) { 
 //BA.debugLineNum = 518;BA.debugLine="Dim day As Int = m.Group(1)";
_day = (int)(Double.parseDouble(_m.Group((int) (1))));
 //BA.debugLineNum = 519;BA.debugLine="Dim monthName As String = m.Group(2)";
_monthname = _m.Group((int) (2));
 //BA.debugLineNum = 520;BA.debugLine="Dim yearThai As Int = m.Group(3)";
_yearthai = (int)(Double.parseDouble(_m.Group((int) (3))));
 //BA.debugLineNum = 522;BA.debugLine="If months.ContainsKey(monthName) Then";
if (_months.ContainsKey((Object)(_monthname))) { 
 //BA.debugLineNum = 523;BA.debugLine="Dim month As Int = months.Get(monthName)";
_month = (int)(BA.ObjectToNumber(_months.Get((Object)(_monthname))));
 //BA.debugLineNum = 524;BA.debugLine="Dim year As Int = yearThai - 543 ' Thai year to";
_year = (int) (_yearthai-543);
 //BA.debugLineNum = 527;BA.debugLine="Return NumberFormat2(year, 1, 0, 0, False) & \"-";
if (true) return anywheresoftware.b4a.keywords.Common.NumberFormat2(_year,(int) (1),(int) (0),(int) (0),anywheresoftware.b4a.keywords.Common.False)+"-"+anywheresoftware.b4a.keywords.Common.NumberFormat2(_month,(int) (2),(int) (0),(int) (0),anywheresoftware.b4a.keywords.Common.False)+"-"+anywheresoftware.b4a.keywords.Common.NumberFormat2(_day,(int) (2),(int) (0),(int) (0),anywheresoftware.b4a.keywords.Common.False);
 };
 };
 //BA.debugLineNum = 533;BA.debugLine="Return \"Invalid Date\"";
if (true) return "Invalid Date";
 //BA.debugLineNum = 534;BA.debugLine="End Sub";
return "";
}
public static String  _timer_tick() throws Exception{
 //BA.debugLineNum = 83;BA.debugLine="Sub timer_tick";
 //BA.debugLineNum = 84;BA.debugLine="Log(\"checking\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8327681","checking",0);
 //BA.debugLineNum = 85;BA.debugLine="selectParttime(DateTime.Now)";
_selectparttime(anywheresoftware.b4a.keywords.Common.DateTime.getNow());
 //BA.debugLineNum = 86;BA.debugLine="End Sub";
return "";
}
}
