// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class znc extends TLObject {
    public long access_hash;
    public long admin_id;
    public boolean conference_supported;
    public ArrayList<poc> connections = new ArrayList<>();
    public nub custom_parameters;
    public int date;
    public byte[] g_a_hash;
    public byte[] g_a_or_b;
    public byte[] g_b;
    public long id;
    public long key_fingerprint;
    public boolean need_debug;
    public boolean need_rating;
    public boolean p2p_allowed;
    public long participant_id;
    public foc protocol;
    public aoc reason;
    public int receive_date;
    public boolean video;

    public static znc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject oocVar;
        switch (i) {
            case -1770029977:
                oocVar = new ooc();
                break;
            case -987599081:
                oocVar = new noc();
                break;
            case 347139340:
                oocVar = new moc();
                break;
            case 810769141:
                oocVar = new ioc();
                break;
            case 912311057:
                oocVar = new joc();
                break;
            case 1355435489:
                oocVar = new koc();
                break;
            case 1399245077:
                oocVar = new loc();
                break;
            default:
                oocVar = null;
                break;
        }
        return (znc) TLObject.TLdeserialize("PhoneCall", oocVar, inputSerializedData, i, z);
    }
}
