// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb7 implements nm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vb7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.g3(new xo6(obj, (Object) document, (byte) 23));
                break;
            case 1:
                bm.g3(new u99((ea9) obj, document));
                break;
            default:
                bm.g3(new c7b(obj, (Object) document, (byte) 8));
                break;
        }
    }
}
