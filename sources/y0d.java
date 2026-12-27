// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class y0d extends TLMethod {
    public boolean delete_history;
    public boolean delete_message;
    private int flags;
    public int msg_id;
    public boolean report_spam;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.blockFromReplies";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(698914348);
        int flag = TLObject.setFlag(this.flags, 1, this.delete_message);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.delete_history);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.report_spam);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
