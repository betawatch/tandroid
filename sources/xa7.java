// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xa7 implements jb7, kb7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xa7(pb7 pb7Var, int i, byte b) {
        this.a = b;
        this.b = pb7Var;
        this.c = i;
    }

    @Override // kb7
    public final void a(cw8 cw8Var, v87 v87Var, List list) {
        byte b = this.a;
        int i = this.c;
        pb7 pb7Var = this.b;
        switch (b) {
            case 1:
                cw8Var.Z(pb7Var.f(v87Var, cw8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    cw8Var.r0(list, pb7Var.f(v87Var, cw8Var, i), pb7Var.f(v87Var, cw8Var, i + 1));
                    break;
                } else {
                    cw8Var.A0(pb7Var.f(v87Var, cw8Var, i), (g57) list.get(0));
                    break;
                }
            default:
                cw8Var.Z(pb7Var.f(v87Var, cw8Var, i), list);
                break;
        }
    }

    @Override // jb7
    public final void g(cw8 cw8Var, v87 v87Var) {
        byte b = this.a;
        int i = this.c;
        pb7 pb7Var = this.b;
        switch (b) {
            case 0:
                cw8Var.W(pb7Var.f(v87Var, cw8Var, i));
                break;
            default:
                cw8Var.O(pb7Var.f(v87Var, cw8Var, i));
                break;
        }
    }
}
