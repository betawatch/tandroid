// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xx implements og3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xx(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // og3
    public final void a(nqb nqbVar, nqb nqbVar2, int i) {
        String.valueOf(this.a);
        s44 s44Var = i == 1 ? new s44((byte) 0) : new s44((byte) 3);
        xm6 xm6Var = (xm6) nqbVar.f;
        while (xm6Var != null && xm6Var != nqbVar2) {
            xm6 xm6Var2 = (xm6) xm6Var.f;
            s44Var.b(xm6Var);
            xm6Var = xm6Var2;
        }
        s44Var.g();
        xm6 xm6Var3 = (xm6) nqbVar.f;
        s44Var.f = xm6Var3;
        if (xm6Var3 != null) {
            xm6Var3.e = s44Var;
        }
        s44Var.e = nqbVar;
        nqbVar.f = s44Var;
        xm6 xm6Var4 = (xm6) nqbVar.b;
        s44Var.b = xm6Var4;
        if (((xm6) s44Var.f) == null) {
            xm6Var4.d = s44Var;
        }
    }

    @Override // og3
    public final char b() {
        return this.a;
    }

    @Override // og3
    public final int c() {
        return 1;
    }

    @Override // og3
    public final int d(ng3 ng3Var, ng3 ng3Var2) {
        if (ng3Var.d || ng3Var2.c) {
            int i = ng3Var2.h;
            if (i % 3 != 0 && (ng3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (ng3Var.g < 2 || ng3Var2.g < 2) ? 1 : 2;
    }

    @Override // og3
    public final char e() {
        return this.a;
    }

    public xx(char c) {
        this.a = c;
    }
}
