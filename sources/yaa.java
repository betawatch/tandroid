// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yaa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yaa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                pm.h3(new pu8((Object) this, tLObject, obj, jxbVar, (byte) 18));
                break;
            case 1:
                pm.h3(new s2a((Object) this, obj, (byte) 7));
                break;
            case 2:
                pm.h3(new yy8(this, jxbVar, (nfe) obj, (byte) 27));
                break;
            default:
                pm.h3(new pu8(this, jxbVar, (rle) obj, tLObject));
                break;
        }
    }
}
