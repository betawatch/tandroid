// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt1 implements lg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zt1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lg7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                cv1 cv1Var = ((mu1) obj2).a;
                if (i > 0 && cv1Var.getParentActivity() != null && cv1Var.fragmentView != null) {
                    e31.b0(cv1Var).m(y57.J3(document) ? d31.H : d31.J, i, 0, 0, cv1Var.Ca).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((qc2) obj).run();
                break;
        }
    }
}
