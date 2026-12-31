// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zvb extends tvb {
    @Override // tvb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-1025);
        this.flags = readInt32;
        this.no_webpage = TLObject.hasFlag(readInt32, 2);
        this.invert_media = TLObject.hasFlag(this.flags, 64);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_to = l5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.media = v2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 128)) {
            this.effect = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.suggested_post = b1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.rich_message = trc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
