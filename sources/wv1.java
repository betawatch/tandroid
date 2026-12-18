// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv1 implements lr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wv1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lr7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                zw1 zw1Var = ((jw1) obj2).a;
                if (i > 0 && zw1Var.getParentActivity() != null && zw1Var.fragmentView != null) {
                    d51.b0(zw1Var).m(ug7.O3(document) ? c51.K : c51.M, i, 0, 0, zw1Var.Ka).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((of2) obj).run();
                break;
        }
    }
}
