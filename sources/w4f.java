// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w4f implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x4f b;

    public /* synthetic */ w4f(x4f x4fVar, byte b) {
        this.a = b;
        this.b = x4fVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        x4f x4fVar = this.b;
        z4f z4fVar = (z4f) obj;
        switch (b) {
            case 0:
                x4fVar.l = null;
                x4fVar.i = true;
                TLRPC.TL_webPage tL_webPage = x4fVar.j;
                if (tL_webPage != null) {
                    z4f.o(tL_webPage);
                }
                x4fVar.j = z4fVar.c;
                x4fVar.c();
                break;
            default:
                x4fVar.l = null;
                x4fVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = x4fVar.j;
                if (tL_webPage2 != null) {
                    z4f.o(tL_webPage2);
                }
                x4fVar.j = z4fVar.c;
                x4fVar.c();
                break;
        }
    }
}
