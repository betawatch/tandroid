// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ylc extends TLObject {
    public long channel_id;
    public long chat_id;
    public long user_id;

    public static ylc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vmcVar;
        switch (i) {
            case -1649296275:
                vmcVar = new vmc();
                break;
            case -1566230754:
                vmcVar = new qmc();
                break;
            case -1160714821:
                vmcVar = new tmc();
                break;
            case -1109531342:
                vmcVar = new rmc();
                break;
            case 918946202:
                vmcVar = new smc();
                break;
            case 1498486562:
                vmcVar = new umc();
                break;
            default:
                vmcVar = null;
                break;
        }
        return (ylc) TLObject.TLdeserialize("Peer", vmcVar, inputSerializedData, i, z);
    }
}
