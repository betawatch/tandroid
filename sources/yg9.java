// default package

import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yg9 extends h17 implements ug9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public tg9 f;
    public int g;
    public final /* synthetic */ zg9 h;

    public yg9(zg9 zg9Var, String str, String str2) {
        this.h = zg9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // ug9
    public final int a() {
        return this.g;
    }

    @Override // ug9
    public final void b(tg9 tg9Var) {
        this.f = tg9Var;
        int i = tg9Var.e;
        tg9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = tg9Var.d;
        tg9Var.d = i2 + 1;
        tg9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            tg9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                tg9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                tg9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // ug9
    public final void c() {
        tg9 tg9Var = this.f;
        if (tg9Var != null) {
            int i = this.g;
            int i2 = tg9Var.d;
            tg9Var.d = i2 + 1;
            tg9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // h17
    public final void d() {
        zg9 zg9Var = this.h;
        zg9Var.w.remove(this);
        c();
        zg9Var.r();
    }

    @Override // h17
    public final void e() {
        this.c = true;
        tg9 tg9Var = this.f;
        if (tg9Var != null) {
            tg9Var.a(this.g);
        }
    }

    @Override // h17
    public final void f(int i) {
        tg9 tg9Var = this.f;
        if (tg9Var != null) {
            tg9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // h17
    public final void g() {
        h(0);
    }

    @Override // h17
    public final void h(int i) {
        this.c = false;
        tg9 tg9Var = this.f;
        if (tg9Var != null) {
            int i2 = this.g;
            Bundle j = xz6.j(i, "unselectReason");
            int i3 = tg9Var.d;
            tg9Var.d = i3 + 1;
            tg9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // h17
    public final void i(int i) {
        tg9 tg9Var = this.f;
        if (tg9Var != null) {
            tg9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
