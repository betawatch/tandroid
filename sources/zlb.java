// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zlb extends rlb {
    @Override // rlb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 7;
        this.user_id = inputSerializedData.readInt32(z);
        inputSerializedData.readInt32(z);
        inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
        this.commands = Vector.deserialize(inputSerializedData, new nkb((byte) 2), z);
    }
}
