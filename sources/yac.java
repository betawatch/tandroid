// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yac extends x9c {
    public long chat_id;
    public String rank;
    public long user_id;
    public int version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateChatParticipantRank";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt64(z);
        this.user_id = inputSerializedData.readInt64(z);
        this.rank = inputSerializedData.readString(z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1115461703);
        outputSerializedData.writeInt64(this.chat_id);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeString(this.rank);
        outputSerializedData.writeInt32(this.version);
    }
}
