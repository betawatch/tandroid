// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x99 extends gx6 implements u99 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public t99 l;
    public final /* synthetic */ z99 n;
    public int j = -1;
    public int m = -1;

    public x99(z99 z99Var, String str) {
        this.n = z99Var;
        this.f = str;
    }

    @Override // u99
    public final int a() {
        return this.m;
    }

    @Override // u99
    public final void b(t99 t99Var) {
        w99 w99Var = new w99(this);
        this.l = t99Var;
        int i = t99Var.e;
        t99Var.e = i + 1;
        int i2 = t99Var.d;
        t99Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        t99Var.b(11, i2, i, null, bundle);
        t99Var.n.put(i2, w99Var);
        this.m = i;
        if (this.i) {
            t99Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                t99Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                t99Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // u99
    public final void c() {
        t99 t99Var = this.l;
        if (t99Var != null) {
            int i = this.m;
            int i2 = t99Var.d;
            t99Var.d = i2 + 1;
            t99Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // hx6
    public final void d() {
        z99 z99Var = this.n;
        z99Var.w.remove(this);
        c();
        z99Var.r();
    }

    @Override // hx6
    public final void e() {
        this.i = true;
        t99 t99Var = this.l;
        if (t99Var != null) {
            t99Var.a(this.m);
        }
    }

    @Override // hx6
    public final void f(int i) {
        t99 t99Var = this.l;
        if (t99Var != null) {
            t99Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // hx6
    public final void g() {
        h(0);
    }

    @Override // hx6
    public final void h(int i) {
        this.i = false;
        t99 t99Var = this.l;
        if (t99Var != null) {
            int i2 = this.m;
            Bundle h = s98.h(i, "unselectReason");
            int i3 = t99Var.d;
            t99Var.d = i3 + 1;
            t99Var.b(6, i3, i2, null, h);
        }
    }

    @Override // hx6
    public final void i(int i) {
        t99 t99Var = this.l;
        if (t99Var != null) {
            t99Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // gx6
    public final String j() {
        return this.g;
    }

    @Override // gx6
    public final String k() {
        return this.h;
    }

    @Override // gx6
    public final void m(String str) {
        t99 t99Var = this.l;
        if (t99Var != null) {
            int i = this.m;
            t99Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = t99Var.d;
            t99Var.d = i2 + 1;
            t99Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // gx6
    public final void n(String str) {
        t99 t99Var = this.l;
        if (t99Var != null) {
            int i = this.m;
            t99Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = t99Var.d;
            t99Var.d = i2 + 1;
            t99Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // gx6
    public final void o(List list) {
        t99 t99Var = this.l;
        if (t99Var != null) {
            int i = this.m;
            t99Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = t99Var.d;
            t99Var.d = i2 + 1;
            t99Var.b(14, i2, i, null, bundle);
        }
    }
}
