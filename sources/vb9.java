// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vb9 extends xx6 implements sb9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public rb9 l;
    public final /* synthetic */ xb9 n;
    public int j = -1;
    public int m = -1;

    public vb9(xb9 xb9Var, String str) {
        this.n = xb9Var;
        this.f = str;
    }

    @Override // sb9
    public final int a() {
        return this.m;
    }

    @Override // sb9
    public final void b(rb9 rb9Var) {
        ub9 ub9Var = new ub9(this);
        this.l = rb9Var;
        int i = rb9Var.e;
        rb9Var.e = i + 1;
        int i2 = rb9Var.d;
        rb9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        rb9Var.b(11, i2, i, null, bundle);
        rb9Var.n.put(i2, ub9Var);
        this.m = i;
        if (this.i) {
            rb9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                rb9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                rb9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // sb9
    public final void c() {
        rb9 rb9Var = this.l;
        if (rb9Var != null) {
            int i = this.m;
            int i2 = rb9Var.d;
            rb9Var.d = i2 + 1;
            rb9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // yx6
    public final void d() {
        xb9 xb9Var = this.n;
        xb9Var.w.remove(this);
        c();
        xb9Var.r();
    }

    @Override // yx6
    public final void e() {
        this.i = true;
        rb9 rb9Var = this.l;
        if (rb9Var != null) {
            rb9Var.a(this.m);
        }
    }

    @Override // yx6
    public final void f(int i) {
        rb9 rb9Var = this.l;
        if (rb9Var != null) {
            rb9Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // yx6
    public final void g() {
        h(0);
    }

    @Override // yx6
    public final void h(int i) {
        this.i = false;
        rb9 rb9Var = this.l;
        if (rb9Var != null) {
            int i2 = this.m;
            Bundle j = ow6.j(i, "unselectReason");
            int i3 = rb9Var.d;
            rb9Var.d = i3 + 1;
            rb9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // yx6
    public final void i(int i) {
        rb9 rb9Var = this.l;
        if (rb9Var != null) {
            rb9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // xx6
    public final String j() {
        return this.g;
    }

    @Override // xx6
    public final String k() {
        return this.h;
    }

    @Override // xx6
    public final void m(String str) {
        rb9 rb9Var = this.l;
        if (rb9Var != null) {
            int i = this.m;
            rb9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = rb9Var.d;
            rb9Var.d = i2 + 1;
            rb9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // xx6
    public final void n(String str) {
        rb9 rb9Var = this.l;
        if (rb9Var != null) {
            int i = this.m;
            rb9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = rb9Var.d;
            rb9Var.d = i2 + 1;
            rb9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // xx6
    public final void o(List list) {
        rb9 rb9Var = this.l;
        if (rb9Var != null) {
            int i = this.m;
            rb9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = rb9Var.d;
            rb9Var.d = i2 + 1;
            rb9Var.b(14, i2, i, null, bundle);
        }
    }
}
