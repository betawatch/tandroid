// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wnd extends und {
    public ArrayList<xvb> topics = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.messages";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.messages = Vector.deserialize(inputSerializedData, new ffb((byte) 12), z);
        this.topics = Vector.deserialize(inputSerializedData, new lhd((byte) 29), z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(494135274);
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.topics);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
