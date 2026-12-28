// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public enum xkc implements TLEnum {
    a(-1422681088),
    b(-1564412267),
    c(1296815210),
    d(-748329831),
    e(1925597525),
    f(-1624780178),
    h(-1181952362),
    n(-461960914);

    private final int constructor;

    xkc(int i) {
        this.constructor = i;
    }

    public static xkc a(InputSerializedData inputSerializedData, int i, boolean z) {
        xkc xkcVar;
        switch (i) {
            case -1624780178:
                xkcVar = f;
                break;
            case -1564412267:
                xkcVar = b;
                break;
            case -1422681088:
                xkcVar = a;
                break;
            case -1181952362:
                xkcVar = h;
                break;
            case -748329831:
                xkcVar = d;
                break;
            case -461960914:
                xkcVar = n;
                break;
            case 1296815210:
                xkcVar = c;
                break;
            case 1925597525:
                xkcVar = e;
                break;
            default:
                xkcVar = null;
                break;
        }
        if (xkcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ProfileTab", i, z);
        }
        return xkcVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
