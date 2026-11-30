// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zl0 implements p84 {
    public final /* synthetic */ byte a;
    public final eqa b;

    public zl0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new eqa(35152, 2, "image/png");
                break;
            default:
                this.b = new eqa(16973, 2, "image/bmp");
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
        eqa eqaVar = this.b;
        switch (b) {
        }
        return eqaVar.b(q84Var, w11Var);
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        byte b = this.a;
        eqa eqaVar = this.b;
        switch (b) {
        }
        return eqaVar.c(q84Var);
    }

    @Override // p84
    public final void d(long j, long j2) {
        byte b = this.a;
        eqa eqaVar = this.b;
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
        eqa eqaVar = this.b;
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
