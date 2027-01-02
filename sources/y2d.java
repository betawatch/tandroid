// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y2d extends e2d {
    public long channel_id;
    public boolean enabled;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateChannelViewForumAsMessages";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.enabled = inputSerializedData.readBool(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(129403168);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeBool(this.enabled);
    }
}
