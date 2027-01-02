// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ysc extends xsc {
    public ysb draft;
    private int flags;
    public boolean nopaid_messages_exception;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int unread_count;
    public boolean unread_mark;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "monoForumDialog";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.unread_mark = TLObject.hasFlag(readInt32, 8);
        this.nopaid_messages_exception = TLObject.hasFlag(this.flags, 16);
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_message = inputSerializedData.readInt32(z);
        this.read_inbox_max_id = inputSerializedData.readInt32(z);
        this.read_outbox_max_id = inputSerializedData.readInt32(z);
        this.unread_count = inputSerializedData.readInt32(z);
        this.unread_reactions_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.draft = ysb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1681948327);
        int flag = TLObject.setFlag(this.flags, 8, this.unread_mark);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.nopaid_messages_exception);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.draft != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.top_message);
        outputSerializedData.writeInt32(this.read_inbox_max_id);
        outputSerializedData.writeInt32(this.read_outbox_max_id);
        outputSerializedData.writeInt32(this.unread_count);
        outputSerializedData.writeInt32(this.unread_reactions_count);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.draft.serializeToStream(outputSerializedData);
        }
    }
}
