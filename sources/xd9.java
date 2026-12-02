// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class xd9 extends cz6 implements ud9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public td9 l;
    public final /* synthetic */ zd9 n;
    public int j = -1;
    public int m = -1;

    public xd9(zd9 zd9Var, String str) {
        this.n = zd9Var;
        this.f = str;
    }

    @Override // ud9
    public final int a() {
        return this.m;
    }

    @Override // ud9
    public final void b(td9 td9Var) {
        wd9 wd9Var = new wd9(this);
        this.l = td9Var;
        int i = td9Var.e;
        td9Var.e = i + 1;
        int i2 = td9Var.d;
        td9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        td9Var.b(11, i2, i, null, bundle);
        td9Var.n.put(i2, wd9Var);
        this.m = i;
        if (this.i) {
            td9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                td9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                td9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // ud9
    public final void c() {
        td9 td9Var = this.l;
        if (td9Var != null) {
            int i = this.m;
            int i2 = td9Var.d;
            td9Var.d = i2 + 1;
            td9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // dz6
    public final void d() {
        zd9 zd9Var = this.n;
        zd9Var.w.remove(this);
        c();
        zd9Var.r();
    }

    @Override // dz6
    public final void e() {
        this.i = true;
        td9 td9Var = this.l;
        if (td9Var != null) {
            td9Var.a(this.m);
        }
    }

    @Override // dz6
    public final void f(int i) {
        td9 td9Var = this.l;
        if (td9Var != null) {
            td9Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // dz6
    public final void g() {
        h(0);
    }

    @Override // dz6
    public final void h(int i) {
        this.i = false;
        td9 td9Var = this.l;
        if (td9Var != null) {
            int i2 = this.m;
            Bundle j = rw6.j(i, "unselectReason");
            int i3 = td9Var.d;
            td9Var.d = i3 + 1;
            td9Var.b(6, i3, i2, null, j);
        }
    }

    @Override // dz6
    public final void i(int i) {
        td9 td9Var = this.l;
        if (td9Var != null) {
            td9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // cz6
    public final String j() {
        return this.g;
    }

    @Override // cz6
    public final String k() {
        return this.h;
    }

    @Override // cz6
    public final void m(String str) {
        td9 td9Var = this.l;
        if (td9Var != null) {
            int i = this.m;
            td9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = td9Var.d;
            td9Var.d = i2 + 1;
            td9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // cz6
    public final void n(String str) {
        td9 td9Var = this.l;
        if (td9Var != null) {
            int i = this.m;
            td9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = td9Var.d;
            td9Var.d = i2 + 1;
            td9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // cz6
    public final void o(List list) {
        td9 td9Var = this.l;
        if (td9Var != null) {
            int i = this.m;
            td9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = td9Var.d;
            td9Var.d = i2 + 1;
            td9Var.b(14, i2, i, null, bundle);
        }
    }
}
