// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class x6d {
    public static final a7d b;
    public final a7d a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new p6d() : i >= 30 ? new o6d() : i >= 29 ? new n6d() : new m6d()).b().a.a().a.b().a.c();
    }

    public x6d(a7d a7dVar) {
        this.a = a7dVar;
    }

    public a7d a() {
        return this.a;
    }

    public a7d b() {
        return this.a;
    }

    public a7d c() {
        return this.a;
    }

    public pp3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x6d)) {
            return false;
        }
        x6d x6dVar = (x6d) obj;
        return o() == x6dVar.o() && n() == x6dVar.n() && Objects.equals(k(), x6dVar.k()) && Objects.equals(i(), x6dVar.i()) && Objects.equals(e(), x6dVar.e());
    }

    public os5 f(int i) {
        return os5.e;
    }

    public os5 g(int i) {
        if ((i & 8) == 0) {
            return os5.e;
        }
        wd6.i("Unable to query the maximum insets for IME");
        return null;
    }

    public os5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public os5 i() {
        return os5.e;
    }

    public os5 j() {
        return k();
    }

    public os5 k() {
        return os5.e;
    }

    public os5 l() {
        return k();
    }

    public a7d m(int i, int i2, int i3, int i4) {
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

    public void q(os5[] os5VarArr) {
    }

    public void r(a7d a7dVar) {
    }

    public void s(os5 os5Var) {
    }

    public void t(int i) {
    }
}
