// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xcd extends wcd {
    public int hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.availableEffects";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.effects = Vector.deserialize(inputSerializedData, new u9d((byte) 18), z);
        this.documents = Vector.deserialize(inputSerializedData, new nfe((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1109696146);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.effects);
        Vector.serialize(outputSerializedData, this.documents);
    }
}
