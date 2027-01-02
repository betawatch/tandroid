// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y99 extends hx6 implements u99 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public t99 f;
    public int g;
    public final /* synthetic */ z99 h;

    public y99(z99 z99Var, String str, String str2) {
        this.h = z99Var;
        this.a = str;
        this.b = str2;
    }

    @Override // u99
    public final int a() {
        return this.g;
    }

    @Override // u99
    public final void b(t99 t99Var) {
        this.f = t99Var;
        int i = t99Var.e;
        t99Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = t99Var.d;
        t99Var.d = i2 + 1;
        t99Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            t99Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                t99Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                t99Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // u99
    public final void c() {
        t99 t99Var = this.f;
        if (t99Var != null) {
            int i = this.g;
            int i2 = t99Var.d;
            t99Var.d = i2 + 1;
            t99Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // hx6
    public final void d() {
        z99 z99Var = this.h;
        z99Var.w.remove(this);
        c();
        z99Var.r();
    }

    @Override // hx6
    public final void e() {
        this.c = true;
        t99 t99Var = this.f;
        if (t99Var != null) {
            t99Var.a(this.g);
        }
    }

    @Override // hx6
    public final void f(int i) {
        t99 t99Var = this.f;
        if (t99Var != null) {
            t99Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // hx6
    public final void g() {
        h(0);
    }

    @Override // hx6
    public final void h(int i) {
        this.c = false;
        t99 t99Var = this.f;
        if (t99Var != null) {
            int i2 = this.g;
            Bundle h = s98.h(i, "unselectReason");
            int i3 = t99Var.d;
            t99Var.d = i3 + 1;
            t99Var.b(6, i3, i2, null, h);
        }
    }

    @Override // hx6
    public final void i(int i) {
        t99 t99Var = this.f;
        if (t99Var != null) {
            t99Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
