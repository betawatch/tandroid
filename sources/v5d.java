// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v5d implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w5d b;

    public /* synthetic */ v5d(w5d w5dVar, byte b) {
        this.a = b;
        this.b = w5dVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        w5d w5dVar = this.b;
        y5d y5dVar = (y5d) obj;
        switch (b) {
            case 0:
                w5dVar.l = null;
                w5dVar.i = true;
                TLRPC.TL_webPage tL_webPage = w5dVar.j;
                if (tL_webPage != null) {
                    y5d.o(tL_webPage);
                }
                w5dVar.j = y5dVar.c;
                w5dVar.c();
                break;
            default:
                w5dVar.l = null;
                w5dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = w5dVar.j;
                if (tL_webPage2 != null) {
                    y5d.o(tL_webPage2);
                }
                w5dVar.j = y5dVar.c;
                w5dVar.c();
                break;
        }
    }
}
