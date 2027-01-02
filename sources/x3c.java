// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class x3c extends v3c {
    public byte[] poll_option;
    public int todo_item_id;
    public int top_msg_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputReplyToMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.reply_to_msg_id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.top_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.reply_to_peer_id = r2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.quote_text = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.quote_entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.quote_offset = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.monoforum_peer_id = r2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.todo_item_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.poll_option = inputSerializedData.readByteArray(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.quote_rich = Vector.deserialize(inputSerializedData, new bl9((byte) 0), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1975627120);
        int flag = TLObject.setFlag(this.flags, 2, this.reply_to_peer_id != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.quote_text != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.monoforum_peer_id != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.poll_option != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 256, this.quote_rich != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt32(this.reply_to_msg_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.top_msg_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.reply_to_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.quote_text);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.quote_entities);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.quote_offset);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.monoforum_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.todo_item_id);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeByteArray(this.poll_option);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            Vector.serialize(outputSerializedData, this.quote_rich);
        }
    }
}
