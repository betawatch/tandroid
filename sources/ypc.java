// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ypc extends TLObject {
    public int count;
    public String shortcut;
    public int shortcut_id;
    public int top_message;

    public static ypc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ypc) TLObject.TLdeserialize("quickReply", 110563371 != i ? null : new ypc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "quickReply";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.shortcut_id = inputSerializedData.readInt32(z);
        this.shortcut = inputSerializedData.readString(z);
        this.top_message = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(110563371);
        outputSerializedData.writeInt32(this.shortcut_id);
        outputSerializedData.writeString(this.shortcut);
        outputSerializedData.writeInt32(this.top_message);
        outputSerializedData.writeInt32(this.count);
    }
}
