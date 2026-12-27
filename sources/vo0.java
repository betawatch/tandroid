// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vo0 implements lf4 {
    public final /* synthetic */ byte a;
    public final r4b b;

    public vo0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new r4b(35152, 2, "image/png");
                break;
            default:
                this.b = new r4b(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // lf4
    public final lf4 a() {
        byte b = this.a;
        return this;
    }

    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
        }
        return r4bVar.b(mf4Var, p41Var);
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
        }
        return r4bVar.c(mf4Var);
    }

    @Override // lf4
    public final void d(long j, long j2) {
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
            case 0:
                r4bVar.d(j, j2);
                break;
            default:
                r4bVar.d(j, j2);
                break;
        }
    }

    @Override // lf4
    public final List e() {
        byte b = this.a;
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
            case 0:
                r4bVar.f(nf4Var);
                break;
            default:
                r4bVar.f(nf4Var);
                break;
        }
    }

    @Override // lf4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
