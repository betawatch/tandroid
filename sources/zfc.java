// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zfc extends yfc {
    @Override // yfc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.comments = TLObject.hasFlag(readInt32, 1);
        this.replies = inputSerializedData.readInt32(z);
        this.replies_pts = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.recent_repliers = Vector.deserialize(inputSerializedData, new m07((byte) 26), z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.channel_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.max_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.read_max_id = inputSerializedData.readInt32(z);
        }
    }
}
