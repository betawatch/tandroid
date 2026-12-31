// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class wjc extends TLObject {
    public boolean bottom;
    public int cachedHeight;
    public int cachedWidth;
    public ylc caption;
    public boolean first;
    public int groupId;
    public int level;
    public int mid;
    public int quoteLevels;
    public urc text;
    public TLRPC.PhotoSize thumb;
    public TLObject thumbObject;

    public static wjc TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        wjc wjcVar;
        switch (i) {
            case -2143067670:
                wjcVar = new zjc();
                break;
            case -1879401953:
                wjcVar = new rlc();
                break;
            case -1702174239:
                wjcVar = new hlc();
                break;
            case -1538310410:
                wjcVar = new elc();
                break;
            case -1468953147:
                wjcVar = new pkc();
                break;
            case -1254983893:
                wjcVar = new zkc();
                break;
            case -1162877472:
                wjcVar = new bkc();
                break;
            case -1157691601:
                wjcVar = new wkc();
                break;
            case -1085412734:
                wjcVar = new slc();
                break;
            case -1076861716:
                wjcVar = new vkc();
                break;
            case -1066346178:
                wjcVar = new llc();
                break;
            case -840826671:
                wjcVar = new skc((byte) 1);
                break;
            case -837994576:
                wjcVar = new yjc();
                break;
            case -650782469:
                wjcVar = new skc((byte) 0);
                break;
            case -640214938:
                wjcVar = new xlc();
                break;
            case -618614392:
                wjcVar = new nkc();
                break;
            case -608277398:
                wjcVar = new alc();
                break;
            case dlc.constructor /* -454524911 */:
                wjcVar = new dlc();
                break;
            case -372860542:
                wjcVar = new klc();
                break;
            case -283684427:
                wjcVar = new ikc();
                break;
            case -248793375:
                wjcVar = new qlc();
                break;
            case -229005301:
                wjcVar = new qkc();
                break;
            case 52401552:
                wjcVar = new olc();
                break;
            case 145955919:
                wjcVar = new kkc();
                break;
            case 158018284:
                wjcVar = new xkc();
                break;
            case 242108356:
                wjcVar = new fkc();
                break;
            case 319588707:
                wjcVar = new plc();
                break;
            case 324435594:
                wjcVar = new vlc();
                break;
            case 370236054:
                nlc nlcVar = new nlc();
                nlcVar.articles = new ArrayList<>();
                wjcVar = nlcVar;
                break;
            case 391759200:
                wjcVar = new jlc();
                break;
            case 504660880:
                wjcVar = new clc();
                break;
            case 534181569:
                wjcVar = new glc();
                break;
            case 638843030:
                wjcVar = new ekc();
                break;
            case 641563686:
                wjcVar = new gkc();
                break;
            case 690781161:
                wjcVar = new rkc();
                break;
            case 834148991:
                wjcVar = new akc();
                break;
            case 864221827:
                ukc ukcVar = new ukc();
                ukcVar.blocks = new ArrayList<>();
                wjcVar = ukcVar;
                break;
            case 955923363:
                wjcVar = new okc();
                break;
            case 972174080:
                wjcVar = new lkc();
                break;
            case TL_iv.pageBlockList_layer82.constructor /* 978896884 */:
                wjcVar = new TL_iv.pageBlockList_layer82();
                break;
            case 1009361890:
                wjcVar = new tlc();
                break;
            case 1029399794:
                wjcVar = new ckc();
                break;
            case 1182402406:
                wjcVar = new ilc();
                break;
            case 1216809369:
                wjcVar = new tkc();
                break;
            case 1329878739:
                wjcVar = new mlc();
                break;
            case 1464557951:
                wjcVar = new xjc();
                break;
            case 1493699616:
                wjcVar = new flc();
                break;
            case 1705048653:
                wjcVar = new jkc();
                break;
            case 1724999435:
                wjcVar = new dkc();
                break;
            case 1743204781:
                wjcVar = new ykc();
                break;
            case 1747599785:
                wjcVar = new blc();
                break;
            case 1835270936:
                wjcVar = new hkc();
                break;
            case 1890305021:
                wjcVar = new ulc();
                break;
            case 1987480557:
                wjcVar = new mkc();
                break;
            case 2089805750:
                wjcVar = new wlc();
                break;
            default:
                wjcVar = null;
                break;
        }
        return (wjc) TLObject.TLdeserialize("PageBlock", wjcVar, inputSerializedData, i, z);
    }
}
