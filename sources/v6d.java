// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v6d implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x6d b;

    public /* synthetic */ v6d(x6d x6dVar, byte b) {
        this.a = b;
        this.b = x6dVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        x6d x6dVar = this.b;
        z6d z6dVar = (z6d) obj;
        switch (b) {
            case 0:
                x6dVar.l = null;
                x6dVar.i = true;
                TLRPC.TL_webPage tL_webPage = x6dVar.j;
                if (tL_webPage != null) {
                    z6d.o(tL_webPage);
                }
                x6dVar.j = z6dVar.c;
                x6dVar.c();
                break;
            default:
                x6dVar.l = null;
                x6dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = x6dVar.j;
                if (tL_webPage2 != null) {
                    z6d.o(tL_webPage2);
                }
                x6dVar.j = z6dVar.c;
                x6dVar.c();
                break;
        }
    }
}
