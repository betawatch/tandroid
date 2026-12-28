// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class zec extends ibc {
    public boolean closed;
    public boolean hidden;
    public long icon_emoji_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionTopicEdit";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.icon_emoji_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.closed = inputSerializedData.readBool(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.hidden = inputSerializedData.readBool(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1064024032);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.icon_emoji_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeBool(this.closed);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeBool(this.hidden);
        }
    }
}
