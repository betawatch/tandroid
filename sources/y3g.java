// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class y3g {
    public static final b4g b;
    public final b4g a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new q3g() : i >= 30 ? new p3g() : i >= 29 ? new o3g() : new n3g()).b().a.a().a.b().a.c();
    }

    public y3g(b4g b4gVar) {
        this.a = b4gVar;
    }

    public b4g a() {
        return this.a;
    }

    public b4g b() {
        return this.a;
    }

    public b4g c() {
        return this.a;
    }

    public ss3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y3g)) {
            return false;
        }
        y3g y3gVar = (y3g) obj;
        return o() == y3gVar.o() && n() == y3gVar.n() && Objects.equals(k(), y3gVar.k()) && Objects.equals(i(), y3gVar.i()) && Objects.equals(e(), y3gVar.e());
    }

    public ex5 f(int i) {
        return ex5.e;
    }

    public ex5 g(int i) {
        if ((i & 8) == 0) {
            return ex5.e;
        }
        ej6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public ex5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public ex5 i() {
        return ex5.e;
    }

    public ex5 j() {
        return k();
    }

    public ex5 k() {
        return ex5.e;
    }

    public ex5 l() {
        return k();
    }

    public b4g m(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i) {
        return true;
    }

    public void d(View view) {
    }

    public void q(ex5[] ex5VarArr) {
    }

    public void r(b4g b4gVar) {
    }

    public void s(ex5 ex5Var) {
    }

    public void t(int i) {
    }
}
