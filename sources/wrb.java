// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wrb extends lrb {
    @Override // lrb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 8204;
        this.id = inputSerializedData.readInt32(z);
        this.participants = rsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.chat_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.notify_settings = knc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.exported_invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.bot_info = Vector.deserialize(inputSerializedData, new une((byte) 3), z);
    }
}
