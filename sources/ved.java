// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ved extends TLObject {
    public ArrayList<iqb> chats;
    public ArrayList<fec> entities;
    private int flags;
    public String message;
    public bnc peer;
    public ArrayList<s8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.resolvedBusinessChatLinks";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1708937439);
        outputSerializedData.writeInt32(this.flags);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
