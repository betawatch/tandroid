// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xy implements bi3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xy(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // bi3
    public final void a(nie nieVar, nie nieVar2, int i) {
        String.valueOf(this.a);
        v54 v54Var = i == 1 ? new v54((byte) 0) : new v54((byte) 3);
        rq6 rq6Var = (rq6) nieVar.f;
        while (rq6Var != null && rq6Var != nieVar2) {
            rq6 rq6Var2 = (rq6) rq6Var.f;
            v54Var.b(rq6Var);
            rq6Var = rq6Var2;
        }
        v54Var.g();
        rq6 rq6Var3 = (rq6) nieVar.f;
        v54Var.f = rq6Var3;
        if (rq6Var3 != null) {
            rq6Var3.e = v54Var;
        }
        v54Var.e = nieVar;
        nieVar.f = v54Var;
        rq6 rq6Var4 = (rq6) nieVar.b;
        v54Var.b = rq6Var4;
        if (((rq6) v54Var.f) == null) {
            rq6Var4.d = v54Var;
        }
    }

    @Override // bi3
    public final char b() {
        return this.a;
    }

    @Override // bi3
    public final int c() {
        return 1;
    }

    @Override // bi3
    public final int d(ai3 ai3Var, ai3 ai3Var2) {
        if (ai3Var.d || ai3Var2.c) {
            int i = ai3Var2.h;
            if (i % 3 != 0 && (ai3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (ai3Var.g < 2 || ai3Var2.g < 2) ? 1 : 2;
    }

    @Override // bi3
    public final char e() {
        return this.a;
    }

    public xy(char c) {
        this.a = c;
    }
}
