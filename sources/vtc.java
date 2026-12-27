// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vtc extends TLMethod {
    private int flags;
    public boolean high;
    public boolean low;
    public TLRPC.TL_autoDownloadSettings settings;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.saveAutoDownloadSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1995661875);
        int flag = TLObject.setFlag(this.flags, 1, this.low);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.high);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.settings.serializeToStream(outputSerializedData);
    }
}
