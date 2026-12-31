// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public enum y4c implements TLEnum {
    a(941870144),
    b(-786326563),
    c(-698740276),
    d(-1107622874),
    e(-1529000952),
    f(-1111124044),
    h(-88417185),
    n(55761658),
    r(-610373422),
    s(1461304012),
    w(1304334886),
    x(-512548031),
    y(1335282456),
    H(-1360618136);

    private final int constructor;

    y4c(int i) {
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
