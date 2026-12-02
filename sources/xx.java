// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
    public final void a(oqb oqbVar, oqb oqbVar2, int i) {
        String.valueOf(this.a);
        s44 s44Var = i == 1 ? new s44((byte) 0) : new s44((byte) 3);
        ym6 ym6Var = (ym6) oqbVar.f;
        while (ym6Var != null && ym6Var != oqbVar2) {
            ym6 ym6Var2 = (ym6) ym6Var.f;
            s44Var.b(ym6Var);
            ym6Var = ym6Var2;
        }
        s44Var.g();
        ym6 ym6Var3 = (ym6) oqbVar.f;
        s44Var.f = ym6Var3;
        if (ym6Var3 != null) {
            ym6Var3.e = s44Var;
        }
        s44Var.e = oqbVar;
        oqbVar.f = s44Var;
        ym6 ym6Var4 = (ym6) oqbVar.b;
        s44Var.b = ym6Var4;
        if (((ym6) s44Var.f) == null) {
            ym6Var4.d = s44Var;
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
