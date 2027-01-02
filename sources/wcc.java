// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class wcc extends TLObject implements TLJsonBuilder.Serializable, TLJsonParser.Deserializable {
    public static final /* synthetic */ int a = 0;
    public boolean collapsed;
    public String language;
    public int length;
    public int offset;
    public String url;

    public static wcc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject mdcVar;
        switch (i) {
            case -2106619040:
                mdcVar = new mdc();
                break;
            case -1874147385:
                mdcVar = new kdc();
                break;
            case -1687559349:
                mdcVar = new qdc();
                break;
            case -1672577397:
                mdcVar = new wdc();
                break;
            case -1148011883:
                mdcVar = new xdc();
                break;
            case -1117713463:
                mdcVar = new bdc();
                break;
            case -1090087980:
                mdcVar = new tdc();
                break;
            case -960371289:
                mdcVar = new idc();
                break;
            case -925956616:
                mdcVar = new fdc();
                break;
            case -595914432:
                mdcVar = new odc();
                break;
            case -238245204:
                mdcVar = new zcc();
                break;
            case -100378723:
                mdcVar = new ndc();
                break;
            case -39075891:
                mdcVar = new vdc();
                break;
            case 34469328:
                mdcVar = new adc();
                break;
            case 106086853:
                mdcVar = new gdc();
                break;
            case 546203849:
                mdcVar = new xcc();
                break;
            case 681706865:
                mdcVar = new edc();
                break;
            case 852137487:
                mdcVar = new sdc();
                break;
            case 892193368:
                mdcVar = new pdc();
                break;
            case 1280209983:
                mdcVar = new ddc();
                break;
            case 1692693954:
                mdcVar = new jdc();
                break;
            case 1827637959:
                mdcVar = new cdc();
                break;
            case 1859134776:
                mdcVar = new ydc();
                break;
            case 1868782349:
                mdcVar = new ldc();
                break;
            case 1903653142:
                mdcVar = new hdc();
                break;
            case 1938967520:
                mdcVar = new rdc();
                break;
            case 1981704948:
                mdcVar = new ycc();
                break;
            case 1990644519:
                mdcVar = new udc();
                break;
            default:
                mdcVar = null;
                break;
        }
        return (wcc) TLObject.TLdeserialize("MessageEntity", mdcVar, inputSerializedData, i, z);
    }
}
