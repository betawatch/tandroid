// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum xpc implements TLEnum {
    a(-1534675103),
    b(1124062251),
    c(536913176),
    d(1343122938),
    e(1777096355),
    f(399722706),
    h(1030105979),
    n(-778378131),
    r(961092808),
    s(-1777000467),
    w(-8759525),
    x(749010424),
    y(-1137792208),
    H(110621716);

    private final int constructor;

    xpc(int i) {
        this.constructor = i;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return loa.d(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
