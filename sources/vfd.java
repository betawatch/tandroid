// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vfd extends ufd {
    public long hash;
    public ArrayList<TLRPC.Reaction> reactions;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.reactions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.reactions = Vector.deserialize(inputSerializedData, new xrb((byte) 4), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-352454890);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.reactions);
    }
}
