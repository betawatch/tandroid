// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yx implements pg3 {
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

    @Override // pg3
    public final void a(oqb oqbVar, oqb oqbVar2, int i) {
        String.valueOf(this.a);
        t44 t44Var = i == 1 ? new t44((byte) 0) : new t44((byte) 3);
        zm6 zm6Var = (zm6) oqbVar.f;
        while (zm6Var != null && zm6Var != oqbVar2) {
            zm6 zm6Var2 = (zm6) zm6Var.f;
            t44Var.b(zm6Var);
            zm6Var = zm6Var2;
        }
        t44Var.g();
        zm6 zm6Var3 = (zm6) oqbVar.f;
        t44Var.f = zm6Var3;
        if (zm6Var3 != null) {
            zm6Var3.e = t44Var;
        }
        t44Var.e = oqbVar;
        oqbVar.f = t44Var;
        zm6 zm6Var4 = (zm6) oqbVar.b;
        t44Var.b = zm6Var4;
        if (((zm6) t44Var.f) == null) {
            zm6Var4.d = t44Var;
        }
    }

    @Override // pg3
    public final char b() {
        return this.a;
    }

    @Override // pg3
    public final int c() {
        return 1;
    }

    @Override // pg3
    public final int d(og3 og3Var, og3 og3Var2) {
        if (og3Var.d || og3Var2.c) {
            int i = og3Var2.h;
            if (i % 3 != 0 && (og3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (og3Var.g < 2 || og3Var2.g < 2) ? 1 : 2;
    }

    @Override // pg3
    public final char e() {
        return this.a;
    }

    public yx(char c) {
        this.a = c;
    }
}
