// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v8d implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w8d b;

    public /* synthetic */ v8d(w8d w8dVar, byte b) {
        this.a = b;
        this.b = w8dVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        w8d w8dVar = this.b;
        y8d y8dVar = (y8d) obj;
        switch (b) {
            case 0:
                w8dVar.l = null;
                w8dVar.i = true;
                TLRPC.TL_webPage tL_webPage = w8dVar.j;
                if (tL_webPage != null) {
                    y8d.o(tL_webPage);
                }
                w8dVar.j = y8dVar.c;
                w8dVar.c();
                break;
            default:
                w8dVar.l = null;
                w8dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = w8dVar.j;
                if (tL_webPage2 != null) {
                    y8d.o(tL_webPage2);
                }
                w8dVar.j = y8dVar.c;
                w8dVar.c();
                break;
        }
    }
}
