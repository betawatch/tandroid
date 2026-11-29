// default package

import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wb9 extends yx6 implements sb9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public rb9 f;
    public int g;
    public final /* synthetic */ xb9 h;

    public wb9(xb9 xb9Var, String str, String str2) {
        this.h = xb9Var;
        this.a = str;
        this.b = str2;
    }

    @Override // sb9
    public final int a() {
        return this.g;
    }

    @Override // sb9
    public final void b(rb9 rb9Var) {
        this.f = rb9Var;
        int i = rb9Var.e;
        rb9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = rb9Var.d;
        rb9Var.d = i2 + 1;
        rb9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            rb9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                rb9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                rb9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // sb9
    public final void c() {
        rb9 rb9Var = this.f;
        if (rb9Var != null) {
            int i = this.g;
            int i2 = rb9Var.d;
            rb9Var.d = i2 + 1;
            rb9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // yx6
    public final void d() {
        xb9 xb9Var = this.h;
        xb9Var.w.remove(this);
        c();
        xb9Var.r();
    }

    @Override // yx6
    public final void e() {
        this.c = true;
        rb9 rb9Var = this.f;
        if (rb9Var != null) {
            rb9Var.a(this.g);
        }
    }

    @Override // yx6
    public final void f(int i) {
        rb9 rb9Var = this.f;
        if (rb9Var != null) {
            rb9Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // yx6
    public final void g() {
        h(0);
    }

    @Override // yx6
    public final void h(int i) {
        this.c = false;
        rb9 rb9Var = this.f;
        if (rb9Var != null) {
            int i2 = this.g;
            Bundle j = ow6.j(i, "unselectReason");
            int i3 = rb9Var.d;
            rb9Var.d = i3 + 1;
            rb9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // yx6
    public final void i(int i) {
        rb9 rb9Var = this.f;
        if (rb9Var != null) {
            rb9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
