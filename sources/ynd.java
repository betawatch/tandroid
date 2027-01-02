// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ynd extends und {
    public boolean inexact;
    public ArrayList<xvb> topics = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.messagesSlice";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.inexact = TLObject.hasFlag(readInt32, 2);
        this.count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_rate = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.offset_id_offset = inputSerializedData.readInt32(z);
        }
        byte b = 8;
        if (TLObject.hasFlag(this.flags, 8)) {
            this.search_flood = etc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.messages = Vector.deserialize(inputSerializedData, new ffb((byte) 12), z);
        this.topics = Vector.deserialize(inputSerializedData, new lhd((byte) 29), z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d(b), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1595959062);
        int flag = TLObject.setFlag(this.flags, 2, this.inexact);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.search_flood != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.count);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.next_rate);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.offset_id_offset);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.search_flood.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.topics);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
