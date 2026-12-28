// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xy implements ai3 {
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

    @Override // ai3
    public final void a(rfe rfeVar, rfe rfeVar2, int i) {
        String.valueOf(this.a);
        u54 u54Var = i == 1 ? new u54((byte) 0) : new u54((byte) 3);
        wp6 wp6Var = (wp6) rfeVar.f;
        while (wp6Var != null && wp6Var != rfeVar2) {
            wp6 wp6Var2 = (wp6) wp6Var.f;
            u54Var.b(wp6Var);
            wp6Var = wp6Var2;
        }
        u54Var.g();
        wp6 wp6Var3 = (wp6) rfeVar.f;
        u54Var.f = wp6Var3;
        if (wp6Var3 != null) {
            wp6Var3.e = u54Var;
        }
        u54Var.e = rfeVar;
        rfeVar.f = u54Var;
        wp6 wp6Var4 = (wp6) rfeVar.b;
        u54Var.b = wp6Var4;
        if (((wp6) u54Var.f) == null) {
            wp6Var4.d = u54Var;
        }
    }

    @Override // ai3
    public final char b() {
        return this.a;
    }

    @Override // ai3
    public final int c() {
        return 1;
    }

    @Override // ai3
    public final int d(zh3 zh3Var, zh3 zh3Var2) {
        if (zh3Var.d || zh3Var2.c) {
            int i = zh3Var2.h;
            if (i % 3 != 0 && (zh3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (zh3Var.g < 2 || zh3Var2.g < 2) ? 1 : 2;
    }

    @Override // ai3
    public final char e() {
        return this.a;
    }

    public xy(char c) {
        this.a = c;
    }
}
