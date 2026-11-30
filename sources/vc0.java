// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vc0 implements p84 {
    public final /* synthetic */ byte a;
    public final i18 b;
    public final eqa c;

    public vc0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new i18(4);
                this.c = new eqa(-1, -1, "image/webp");
                break;
            default:
                this.b = new i18(4);
                this.c = new eqa(-1, -1, "image/avif");
                break;
        }
    }

    @Override // p84
    public final p84 a() {
        byte b = this.a;
        return this;
    }

    @Override // p84
    public final int b(q84 q84Var, w11 w11Var) {
        byte b = this.a;
        eqa eqaVar = this.c;
        switch (b) {
        }
        return eqaVar.b(q84Var, w11Var);
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        byte b = this.a;
        i18 i18Var = this.b;
        switch (b) {
            case 0:
                ob3 ob3Var = (ob3) q84Var;
                ob3Var.a(4, false);
                i18Var.K(4);
                ob3Var.d(i18Var.a, 0, 4, false);
                if (i18Var.C() == 1718909296) {
                    i18Var.K(4);
                    ob3Var.d(i18Var.a, 0, 4, false);
                    if (i18Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                i18Var.K(4);
                ob3 ob3Var2 = (ob3) q84Var;
                ob3Var2.d(i18Var.a, 0, 4, false);
                if (i18Var.C() == 1380533830) {
                    ob3Var2.a(4, false);
                    i18Var.K(4);
                    ob3Var2.d(i18Var.a, 0, 4, false);
                    if (i18Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // p84
    public final void d(long j, long j2) {
        byte b = this.a;
        eqa eqaVar = this.c;
        switch (b) {
            case 0:
                eqaVar.d(j, j2);
                break;
            default:
                eqaVar.d(j, j2);
                break;
        }
    }

    @Override // p84
    public final List e() {
        byte b = this.a;
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        byte b = this.a;
        eqa eqaVar = this.c;
        switch (b) {
            case 0:
                eqaVar.f(r84Var);
                break;
            default:
                eqaVar.f(r84Var);
                break;
        }
    }

    @Override // p84
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
