// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vc0 implements n84 {
    public final /* synthetic */ byte a;
    public final b08 b;
    public final xoa c;

    public vc0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new b08(4);
                this.c = new xoa(-1, -1, "image/webp");
                break;
            default:
                this.b = new b08(4);
                this.c = new xoa(-1, -1, "image/avif");
                break;
        }
    }

    @Override // n84
    public final n84 a() {
        byte b = this.a;
        return this;
    }

    @Override // n84
    public final int b(o84 o84Var, w11 w11Var) {
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
        }
        return xoaVar.b(o84Var, w11Var);
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        byte b = this.a;
        b08 b08Var = this.b;
        switch (b) {
            case 0:
                lb3 lb3Var = (lb3) o84Var;
                lb3Var.a(4, false);
                b08Var.K(4);
                lb3Var.d(b08Var.a, 0, 4, false);
                if (b08Var.C() == 1718909296) {
                    b08Var.K(4);
                    lb3Var.d(b08Var.a, 0, 4, false);
                    if (b08Var.C() == 1635150182) {
                    }
                }
                break;
            default:
                b08Var.K(4);
                lb3 lb3Var2 = (lb3) o84Var;
                lb3Var2.d(b08Var.a, 0, 4, false);
                if (b08Var.C() == 1380533830) {
                    lb3Var2.a(4, false);
                    b08Var.K(4);
                    lb3Var2.d(b08Var.a, 0, 4, false);
                    if (b08Var.C() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // n84
    public final void d(long j, long j2) {
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                xoaVar.d(j, j2);
                break;
            default:
                xoaVar.d(j, j2);
                break;
        }
    }

    @Override // n84
    public final List e() {
        byte b = this.a;
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                xoaVar.f(p84Var);
                break;
            default:
                xoaVar.f(p84Var);
                break;
        }
    }

    @Override // n84
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
