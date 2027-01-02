// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class yvb extends xvb {
    public boolean title_missing;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "forumTopic";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.my = TLObject.hasFlag(readInt32, 2);
        this.closed = TLObject.hasFlag(this.flags, 4);
        this.pinned = TLObject.hasFlag(this.flags, 8);
        this.isShort = TLObject.hasFlag(this.flags, 32);
        this.hidden = TLObject.hasFlag(this.flags, 64);
        this.title_missing = TLObject.hasFlag(this.flags, 128);
        this.id = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.title = inputSerializedData.readString(z);
        this.icon_color = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon_emoji_id = inputSerializedData.readInt64(z);
        }
        this.top_message = inputSerializedData.readInt32(z);
        this.read_inbox_max_id = inputSerializedData.readInt32(z);
        this.read_outbox_max_id = inputSerializedData.readInt32(z);
        this.unread_count = inputSerializedData.readInt32(z);
        this.unread_mentions_count = inputSerializedData.readInt32(z);
        this.unread_reactions_count = inputSerializedData.readInt32(z);
        this.unread_poll_votes_count = inputSerializedData.readInt32(z);
        this.from_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.draft = ysb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (this.peer == null) {
            this.peer = this.from_id;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-52766699);
        int flag = TLObject.setFlag(this.flags, 2, this.my);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.closed);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.pinned);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.isShort);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 64, this.hidden);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 128, this.title_missing);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 16, this.draft != null);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeInt32(this.date);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeInt32(this.icon_color);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.icon_emoji_id);
        }
        outputSerializedData.writeInt32(this.top_message);
        outputSerializedData.writeInt32(this.read_inbox_max_id);
        outputSerializedData.writeInt32(this.read_outbox_max_id);
        outputSerializedData.writeInt32(this.unread_count);
        outputSerializedData.writeInt32(this.unread_mentions_count);
        outputSerializedData.writeInt32(this.unread_reactions_count);
        outputSerializedData.writeInt32(this.unread_poll_votes_count);
        this.from_id.serializeToStream(outputSerializedData);
        this.notify_settings.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.draft.serializeToStream(outputSerializedData);
        }
    }
}
