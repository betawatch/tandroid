// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vrd extends urd {
    @Override // urd, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.balance = zbi.b(inputSerializedData.readInt64(z));
        if (TLObject.hasFlag(this.flags, 2)) {
            this.subscriptions = Vector.deserialize(inputSerializedData, new ppd((byte) 15), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.subscriptions_next_offset = inputSerializedData.readString(z);
        }
        byte b = 16;
        if (TLObject.hasFlag(this.flags, 16)) {
            this.subscriptions_missing_balance = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.history = Vector.deserialize(inputSerializedData, new ppd(b), z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }
}
