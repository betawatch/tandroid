// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wac extends b9c {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionInviteToGroupCall";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = j0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1345295095);
        this.call.serializeToStream(outputSerializedData);
        Vector.serializeLong(outputSerializedData, this.users);
    }
}
