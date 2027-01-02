// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class xhc extends TLObject {
    public static xhc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject zhcVar;
        switch (i) {
            case -2096391452:
                zhcVar = new zhc();
                break;
            case -1746354498:
                zhcVar = new yhc();
                break;
            case -9666487:
                zhcVar = new bic();
                break;
            case 1863070943:
                zhcVar = new aic();
                break;
            default:
                zhcVar = null;
                break;
        }
        return (xhc) TLObject.TLdeserialize("NotificationSound", zhcVar, inputSerializedData, i, z);
    }
}
