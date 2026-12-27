// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vo0 implements mf4 {
    public final /* synthetic */ byte a;
    public final q5b b;

    public vo0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new q5b(35152, 2, "image/png");
                break;
            default:
                this.b = new q5b(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // mf4
    public final mf4 a() {
        byte b = this.a;
        return this;
    }

    @Override // mf4
    public final int b(nf4 nf4Var, q41 q41Var) {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
        }
        return q5bVar.b(nf4Var, q41Var);
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
        }
        return q5bVar.c(nf4Var);
    }

    @Override // mf4
    public final void d(long j, long j2) {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                q5bVar.d(j, j2);
                break;
            default:
                q5bVar.d(j, j2);
                break;
        }
    }

    @Override // mf4
    public final List e() {
        byte b = this.a;
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                q5bVar.f(of4Var);
                break;
            default:
                q5bVar.f(of4Var);
                break;
        }
    }

    @Override // mf4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
