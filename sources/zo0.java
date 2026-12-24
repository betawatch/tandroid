// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zo0 implements tf4 {
    public final /* synthetic */ byte a;
    public final x5b b;

    public zo0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new x5b(35152, 2, "image/png");
                break;
            default:
                this.b = new x5b(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // tf4
    public final tf4 a() {
        byte b = this.a;
        return this;
    }

    @Override // tf4
    public final int b(uf4 uf4Var, w41 w41Var) {
        byte b = this.a;
        x5b x5bVar = this.b;
        switch (b) {
        }
        return x5bVar.b(uf4Var, w41Var);
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        byte b = this.a;
        x5b x5bVar = this.b;
        switch (b) {
        }
        return x5bVar.c(uf4Var);
    }

    @Override // tf4
    public final void d(long j, long j2) {
        byte b = this.a;
        x5b x5bVar = this.b;
        switch (b) {
            case 0:
                x5bVar.d(j, j2);
                break;
            default:
                x5bVar.d(j, j2);
                break;
        }
    }

    @Override // tf4
    public final List e() {
        byte b = this.a;
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        byte b = this.a;
        x5b x5bVar = this.b;
        switch (b) {
            case 0:
                x5bVar.f(vf4Var);
                break;
            default:
                x5bVar.f(vf4Var);
                break;
        }
    }

    @Override // tf4
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
