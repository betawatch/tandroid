// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zn0 implements pe4 {
    public final /* synthetic */ byte a;
    public final b4b b;

    public zn0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new b4b(35152, 2, "image/png");
                break;
            default:
                this.b = new b4b(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // pe4
    public final pe4 a() {
        byte b = this.a;
        return this;
    }

    @Override // pe4
    public final int b(qe4 qe4Var, w31 w31Var) {
        byte b = this.a;
        b4b b4bVar = this.b;
        switch (b) {
        }
        return b4bVar.b(qe4Var, w31Var);
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        byte b = this.a;
        b4b b4bVar = this.b;
        switch (b) {
        }
        return b4bVar.c(qe4Var);
    }

    @Override // pe4
    public final void d(long j, long j2) {
        byte b = this.a;
        b4b b4bVar = this.b;
        switch (b) {
            case 0:
                b4bVar.d(j, j2);
                break;
            default:
                b4bVar.d(j, j2);
                break;
        }
    }

    @Override // pe4
    public final List e() {
        byte b = this.a;
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        byte b = this.a;
        b4b b4bVar = this.b;
        switch (b) {
            case 0:
                b4bVar.f(re4Var);
                break;
            default:
                b4bVar.f(re4Var);
                break;
        }
    }

    @Override // pe4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
