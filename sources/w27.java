// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class w27 implements i37, j37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o37 b;
    public final /* synthetic */ int c;

    public /* synthetic */ w27(o37 o37Var, int i, byte b) {
        this.a = b;
        this.b = o37Var;
        this.c = i;
    }

    @Override // j37
    public final void c(tl8 tl8Var, t07 t07Var, List list) {
        byte b = this.a;
        int i = this.c;
        o37 o37Var = this.b;
        switch (b) {
            case 1:
                tl8Var.Z(o37Var.f(t07Var, tl8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    tl8Var.r0(list, o37Var.f(t07Var, tl8Var, i), o37Var.f(t07Var, tl8Var, i + 1));
                    break;
                } else {
                    tl8Var.A0(o37Var.f(t07Var, tl8Var, i), (bx6) list.get(0));
                    break;
                }
            default:
                tl8Var.Z(o37Var.f(t07Var, tl8Var, i), list);
                break;
        }
    }

    @Override // i37
    public final void e(tl8 tl8Var, t07 t07Var) {
        byte b = this.a;
        int i = this.c;
        o37 o37Var = this.b;
        switch (b) {
            case 0:
                tl8Var.W(o37Var.f(t07Var, tl8Var, i));
                break;
            default:
                tl8Var.O(o37Var.f(t07Var, tl8Var, i));
                break;
        }
    }
}
