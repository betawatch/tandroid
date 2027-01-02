// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zod extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int count;
    public ihc filter;
    private int flags;
    public boolean inexact;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.searchCounter";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject nhcVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.inexact = TLObject.hasFlag(readInt32, 2);
        int readInt322 = inputSerializedData.readInt32(z);
        switch (readInt322) {
            case -2134272152:
                nhcVar = new nhc();
                break;
            case -1777752804:
                nhcVar = new phc();
                break;
            case -1629621880:
                nhcVar = new khc();
                break;
            case -1614803355:
                nhcVar = new thc();
                break;
            case -1253451181:
                nhcVar = new jhc((byte) 6);
                break;
            case -1040652646:
                nhcVar = new jhc((byte) 4);
                break;
            case -530392189:
                nhcVar = new jhc((byte) 1);
                break;
            case -419271411:
                nhcVar = new jhc((byte) 3);
                break;
            case -97793782:
                nhcVar = new qhc();
                break;
            case -3644025:
                nhcVar = new lhc();
                break;
            case 464520273:
                nhcVar = new jhc((byte) 5);
                break;
            case 928101534:
                nhcVar = new mhc();
                break;
            case 975236280:
                nhcVar = new jhc((byte) 0);
                break;
            case 1358283666:
                nhcVar = new jhc((byte) 7);
                break;
            case 1458172132:
                nhcVar = new ohc();
                break;
            case 1474492012:
                nhcVar = new jhc((byte) 2);
                break;
            case 2054952868:
                nhcVar = new rhc();
                break;
            case 2129714567:
                nhcVar = new shc();
                break;
            default:
                nhcVar = null;
                break;
        }
        this.filter = (ihc) TLObject.TLdeserialize("MessagesFilter", nhcVar, inputSerializedData, readInt322, z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-398136321);
        int flag = TLObject.setFlag(this.flags, 2, this.inexact);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
    }
}
