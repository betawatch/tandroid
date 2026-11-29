// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu1 implements hh7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wu1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // hh7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                zv1 zv1Var = ((jv1) obj2).a;
                if (i > 0 && zv1Var.getParentActivity() != null && zv1Var.fragmentView != null) {
                    d41.b0(zv1Var).m(s67.J3(document) ? c41.H : c41.J, i, 0, 0, zv1Var.Ca).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((nd2) obj).run();
                break;
        }
    }
}
