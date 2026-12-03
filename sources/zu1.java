// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu1 implements ij7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zu1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ij7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                cw1 cw1Var = ((mv1) obj2).a;
                if (i > 0 && cw1Var.getParentActivity() != null && cw1Var.fragmentView != null) {
                    c41.b0(cw1Var).m(u87.K3(document) ? b41.H : b41.J, i, 0, 0, cw1Var.Da).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((yd2) obj).run();
                break;
        }
    }
}
