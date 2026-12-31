// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z0d extends y0d {
    public final /* synthetic */ byte a;

    public /* synthetic */ z0d(byte b) {
        this.a = b;
    }

    @Override // y0d, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.flags = inputSerializedData.readInt32(z) & (-127);
                this.views_count = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.recent_viewers = Vector.deserializeLong(inputSerializedData, z);
                    break;
                }
                break;
            default:
                int readInt32 = (inputSerializedData.readInt32(z) & (-109)) | 16;
                this.flags = readInt32;
                this.has_viewers = TLObject.hasFlag(readInt32, 2);
                this.views_count = inputSerializedData.readInt32(z);
                this.reactions_count = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.recent_viewers = Vector.deserializeLong(inputSerializedData, z);
                    break;
                }
                break;
        }
    }
}
