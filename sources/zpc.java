// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class zpc extends TLObject {
    public long tag_long_id;

    public static zpc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject dqcVar;
        switch (i) {
            case -1992950669:
                dqcVar = new dqc();
                break;
            case 455247544:
                dqcVar = new eqc();
                break;
            case 1379771627:
                dqcVar = new gqc();
                break;
            case 2046153753:
                dqcVar = new fqc();
                break;
            default:
                dqcVar = null;
                break;
        }
        return (zpc) TLObject.TLdeserialize("Reaction", dqcVar, inputSerializedData, i, z);
    }
}
