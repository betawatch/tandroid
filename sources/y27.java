// default package

import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class y27 implements k37, l37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q37 b;
    public final /* synthetic */ int c;

    public /* synthetic */ y27(q37 q37Var, int i, byte b) {
        this.a = b;
        this.b = q37Var;
        this.c = i;
    }

    @Override // l37
    public final void c(ul8 ul8Var, u07 u07Var, List list) {
        byte b = this.a;
        int i = this.c;
        q37 q37Var = this.b;
        switch (b) {
            case 1:
                ul8Var.Z(q37Var.f(u07Var, ul8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    ul8Var.r0(list, q37Var.f(u07Var, ul8Var, i), q37Var.f(u07Var, ul8Var, i + 1));
                    break;
                } else {
                    ul8Var.A0(q37Var.f(u07Var, ul8Var, i), (dx6) list.get(0));
                    break;
                }
            default:
                ul8Var.Z(q37Var.f(u07Var, ul8Var, i), list);
                break;
        }
    }

    @Override // k37
    public final void e(ul8 ul8Var, u07 u07Var) {
        byte b = this.a;
        int i = this.c;
        q37 q37Var = this.b;
        switch (b) {
            case 0:
                ul8Var.W(q37Var.f(u07Var, ul8Var, i));
                break;
            default:
                ul8Var.O(q37Var.f(u07Var, ul8Var, i));
                break;
        }
    }
}
