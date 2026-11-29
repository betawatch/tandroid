// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zm0 implements h94 {
    public final /* synthetic */ byte a;
    public final fpa b;

    public zm0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new fpa(35152, 2, "image/png");
                break;
            default:
                this.b = new fpa(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // h94
    public final h94 a() {
        byte b = this.a;
        return this;
    }

    @Override // h94
    public final int b(i94 i94Var, v21 v21Var) {
        byte b = this.a;
        fpa fpaVar = this.b;
        switch (b) {
        }
        return fpaVar.b(i94Var, v21Var);
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        byte b = this.a;
        fpa fpaVar = this.b;
        switch (b) {
        }
        return fpaVar.c(i94Var);
    }

    @Override // h94
    public final void d(long j, long j2) {
        byte b = this.a;
        fpa fpaVar = this.b;
        switch (b) {
            case 0:
                fpaVar.d(j, j2);
                break;
            default:
                fpaVar.d(j, j2);
                break;
        }
    }

    @Override // h94
    public final List e() {
        byte b = this.a;
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        byte b = this.a;
        fpa fpaVar = this.b;
        switch (b) {
            case 0:
                fpaVar.f(j94Var);
                break;
            default:
                fpaVar.f(j94Var);
                break;
        }
    }

    @Override // h94
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
