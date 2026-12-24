// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class ygd {
    public static final bhd b;
    public final bhd a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new qgd() : i >= 30 ? new pgd() : i >= 29 ? new ogd() : new ngd()).b().a.a().a.b().a.c();
    }

    public ygd(bhd bhdVar) {
        this.a = bhdVar;
    }

    public bhd a() {
        return this.a;
    }

    public bhd b() {
        return this.a;
    }

    public bhd c() {
        return this.a;
    }

    public fs3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ygd)) {
            return false;
        }
        ygd ygdVar = (ygd) obj;
        return o() == ygdVar.o() && n() == ygdVar.n() && Objects.equals(k(), ygdVar.k()) && Objects.equals(i(), ygdVar.i()) && Objects.equals(e(), ygdVar.e());
    }

    public hx5 f(int i) {
        return hx5.e;
    }

    public hx5 g(int i) {
        if ((i & 8) == 0) {
            return hx5.e;
        }
        vi6.i("Unable to query the maximum insets for IME");
        return null;
    }

    public hx5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public hx5 i() {
        return hx5.e;
    }

    public hx5 j() {
        return k();
    }

    public hx5 k() {
        return hx5.e;
    }

    public hx5 l() {
        return k();
    }

    public bhd m(int i, int i2, int i3, int i4) {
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

    public void q(hx5[] hx5VarArr) {
    }

    public void r(bhd bhdVar) {
    }

    public void s(hx5 hx5Var) {
    }

    public void t(int i) {
    }
}
