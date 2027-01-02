// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class xmc extends TLObject {
    public long access_hash;
    public long admin_id;
    public boolean conference_supported;
    public ArrayList<nnc> connections = new ArrayList<>();
    public vpb custom_parameters;
    public int date;
    public byte[] g_a_hash;
    public byte[] g_a_or_b;
    public byte[] g_b;
    public long id;
    public long key_fingerprint;
    public boolean p2p_allowed;
    public long participant_id;
    public dnc protocol;
    public int receive_date;
    public boolean video;

    public static xmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject mncVar;
        switch (i) {
            case -1770029977:
                mncVar = new mnc();
                break;
            case -987599081:
                mncVar = new lnc();
                break;
            case 347139340:
                mncVar = new knc();
                break;
            case 810769141:
                mncVar = new gnc();
                break;
            case 912311057:
                mncVar = new hnc();
                break;
            case 1355435489:
                mncVar = new inc();
                break;
            case 1399245077:
                mncVar = new jnc();
                break;
            default:
                mncVar = null;
                break;
        }
        return (xmc) TLObject.TLdeserialize("PhoneCall", mncVar, inputSerializedData, i, z);
    }
}
