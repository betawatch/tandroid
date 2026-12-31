// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xle extends TLMethod {
    public Long allow_paid_stars;
    private int flags;
    public boolean future;
    public boolean past;
    public Long random_id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return g8d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.activateStealthMode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-177486381);
        int flag = TLObject.setFlag(this.flags, 1, this.past);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.future);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.allow_paid_stars != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.random_id != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.allow_paid_stars.longValue());
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.random_id.longValue());
        }
    }
}
