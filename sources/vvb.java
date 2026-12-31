// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vvb extends uvb {
    public final /* synthetic */ byte a;

    public /* synthetic */ vvb(byte b) {
        this.a = b;
    }

    @Override // uvb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-3);
                this.flags = readInt32;
                if (TLObject.hasFlag(readInt32, 1)) {
                    this.date = inputSerializedData.readInt32(z);
                    break;
                }
                break;
        }
    }

    private final void a(InputSerializedData inputSerializedData, boolean z) {
    }
}
