// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zl0 implements n84 {
    public final /* synthetic */ byte a;
    public final xoa b;

    public zl0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new xoa(35152, 2, "image/png");
                break;
            default:
                this.b = new xoa(16973, 2, "image/bmp");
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
        xoa xoaVar = this.b;
        switch (b) {
        }
        return xoaVar.b(o84Var, w11Var);
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        byte b = this.a;
        xoa xoaVar = this.b;
        switch (b) {
        }
        return xoaVar.c(o84Var);
    }

    @Override // n84
    public final void d(long j, long j2) {
        byte b = this.a;
        xoa xoaVar = this.b;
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
        xoa xoaVar = this.b;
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
