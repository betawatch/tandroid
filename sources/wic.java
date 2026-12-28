// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class wic extends TLObject {
    public long access_hash;
    public long admin_id;
    public boolean conference_supported;
    public ArrayList<ljc> connections = new ArrayList<>();
    public vxb custom_parameters;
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
    public cjc protocol;
    public xic reason;
    public int receive_date;
    public boolean video;

    public static wic a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject kjcVar;
        switch (i) {
            case -1770029977:
                kjcVar = new kjc();
                break;
            case -987599081:
                kjcVar = new jjc();
                break;
            case 347139340:
                kjcVar = new ijc();
                break;
            case 810769141:
                kjcVar = new ejc();
                break;
            case 912311057:
                kjcVar = new fjc();
                break;
            case 1355435489:
                kjcVar = new gjc();
                break;
            case 1399245077:
                kjcVar = new hjc();
                break;
            default:
                kjcVar = null;
                break;
        }
        return (wic) TLObject.TLdeserialize("PhoneCall", kjcVar, inputSerializedData, i, z);
    }
}
