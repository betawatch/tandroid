// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum v5c implements TLEnum {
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

    v5c(int i) {
        this.constructor = i;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
