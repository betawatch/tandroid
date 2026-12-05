// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu1 implements tj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yu1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // tj7
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                bw1 bw1Var = ((lv1) obj2).a;
                if (i > 0 && bw1Var.getParentActivity() != null && bw1Var.fragmentView != null) {
                    c41.b0(bw1Var).m(e97.K3(document) ? b41.H : b41.J, i, 0, 0, bw1Var.Da).j();
                    break;
                }
                break;
            default:
                ((int[]) obj2)[0] = i;
                ((xd2) obj).run();
                break;
        }
    }
}
