// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wqc extends rqc {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "replyKeyboardHide";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.selective = TLObject.hasFlag(readInt32, 4);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1606526075);
        int flag = TLObject.setFlag(this.flags, 4, this.selective);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
