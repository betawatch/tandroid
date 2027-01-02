// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public enum vfb implements TLEnum {
    a(1527845466),
    b(-1012849566),
    c(-69724536),
    d(-1212997976),
    e(1834973166);

    public final int constructor;

    vfb(int i) {
        this.constructor = i;
    }

    public static vfb a(InputSerializedData inputSerializedData, int i, boolean z) {
        vfb vfbVar;
        switch (i) {
            case -1212997976:
                vfbVar = d;
                break;
            case -1012849566:
                vfbVar = b;
                break;
            case -69724536:
                vfbVar = c;
                break;
            case 1527845466:
                vfbVar = a;
                break;
            case 1834973166:
                vfbVar = e;
                break;
            default:
                vfbVar = null;
                break;
        }
        if (vfbVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "BaseTheme", i, z);
        }
        return vfbVar;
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
