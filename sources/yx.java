// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yx implements og3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yx(byte b) {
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
    public final void a(bsb bsbVar, bsb bsbVar2, int i) {
        String.valueOf(this.a);
        t44 t44Var = i == 1 ? new t44((byte) 0) : new t44((byte) 3);
        jn6 jn6Var = (jn6) bsbVar.f;
        while (jn6Var != null && jn6Var != bsbVar2) {
            jn6 jn6Var2 = (jn6) jn6Var.f;
            t44Var.b(jn6Var);
            jn6Var = jn6Var2;
        }
        t44Var.g();
        jn6 jn6Var3 = (jn6) bsbVar.f;
        t44Var.f = jn6Var3;
        if (jn6Var3 != null) {
            jn6Var3.e = t44Var;
        }
        t44Var.e = bsbVar;
        bsbVar.f = t44Var;
        jn6 jn6Var4 = (jn6) bsbVar.b;
        t44Var.b = jn6Var4;
        if (((jn6) t44Var.f) == null) {
            jn6Var4.d = t44Var;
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

    public yx(char c) {
        this.a = c;
    }
}
