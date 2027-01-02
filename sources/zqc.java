// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public enum zqc implements TLEnum {
    a(-1376497949),
    /* JADX INFO: Fake field, exist only in values array */
    EF1(-1685456582),
    /* JADX INFO: Fake field, exist only in values array */
    EF2(-170010905),
    b(-606798099),
    c(177124030),
    /* JADX INFO: Fake field, exist only in values array */
    EF8(-1041980751),
    d(-1631091139),
    e(777640226),
    f(1490799288),
    h(505595789);

    public final int constructor;

    zqc(int i) {
        this.constructor = i;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return dja.b(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
