// default package

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class znd {
    public static final cod b;
    public final cod a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new rnd() : i >= 30 ? new qnd() : i >= 29 ? new pnd() : new ond()).b().a.a().a.b().a.c();
    }

    public znd(cod codVar) {
        this.a = codVar;
    }

    public cod a() {
        return this.a;
    }

    public cod b() {
        return this.a;
    }

    public cod c() {
        return this.a;
    }

    public ru3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof znd)) {
            return false;
        }
        znd zndVar = (znd) obj;
        return o() == zndVar.o() && n() == zndVar.n() && Objects.equals(k(), zndVar.k()) && Objects.equals(i(), zndVar.i()) && Objects.equals(e(), zndVar.e());
    }

    public u16 f(int i) {
        return u16.e;
    }

    public u16 g(int i) {
        if ((i & 8) == 0) {
            return u16.e;
        }
        nn6.k("Unable to query the maximum insets for IME");
        return null;
    }

    public u16 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public u16 i() {
        return u16.e;
    }

    public u16 j() {
        return k();
    }

    public u16 k() {
        return u16.e;
    }

    public u16 l() {
        return k();
    }

    public cod m(int i, int i2, int i3, int i4) {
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

    public void q(u16[] u16VarArr) {
    }

    public void r(cod codVar) {
    }

    public void s(u16 u16Var) {
    }

    public void t(int i) {
    }
}
