// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zmd extends TLObject {
    public int count;
    public ArrayList<cvb> invites;
    public ArrayList<w8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.exportedChatInvites";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.invites = Vector.deserialize(inputSerializedData, new kmd((byte) 2), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1111085620);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.invites);
        Vector.serialize(outputSerializedData, this.users);
    }
}
