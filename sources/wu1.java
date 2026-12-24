// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu1 implements xm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wu1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // xm7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                zv1 zv1Var = ((jv1) obj2).a;
                if (i > 0 && zv1Var.getParentActivity() != null && zv1Var.fragmentView != null) {
                    j41.b0(zv1Var).m(fc7.T3(document) ? i41.H : i41.J, i, 0, 0, zv1Var.Ia).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((le2) obj).run();
                break;
        }
    }
}
