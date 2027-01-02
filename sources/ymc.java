// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ymc extends TLObject {
    public static ymc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject cncVar;
        switch (i) {
            case -2048646399:
                cncVar = new cnc();
                break;
            case -1615072777:
                cncVar = new bnc();
                break;
            case -527056480:
                cncVar = new anc((byte) 0);
                break;
            case -84416311:
                cncVar = new zmc();
                break;
            case 1471006352:
                cncVar = new anc((byte) 1);
                break;
            default:
                cncVar = null;
                break;
        }
        return (ymc) TLObject.TLdeserialize("PhoneCallDiscardReason", cncVar, inputSerializedData, i, z);
    }
}
