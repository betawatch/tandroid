// default package

import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ys2 {
    public int a = 1;
    public Object b;
    public Object c;

    public abstract int a(View view);

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l(View view);

    public abstract int m(View view);

    public final void n() {
        this.a = 2;
    }

    public final void o(String str) {
        this.b = str;
    }

    public abstract void p(int i);

    public final void q(mt2 mt2Var, bt2 bt2Var) {
        String str = (String) this.c;
        if (str != null && !str.isEmpty()) {
            bt2Var.b = (String) this.c;
        }
        HashMap hashMap = mt2Var.a;
        String str2 = bt2Var.a;
        if (hashMap.containsKey(str2)) {
            qmb.g(m00.i("Config key registered twice: ", str2));
        } else if (mt2Var.b.add(bt2Var.e())) {
            hashMap.put(str2, bt2Var);
        } else {
            b95.n(bt2Var.e(), "Config storage key used twice: ");
        }
    }

    public final void r(boolean z, Number number) {
        if (z) {
            return;
        }
        throw new IllegalStateException("Config key " + s() + ": default " + number + " is outside its range");
    }

    public final String s() {
        String str = (String) this.b;
        if (str != null && !str.isEmpty()) {
            return (String) this.b;
        }
        qmb.g("Config key without a name");
        return null;
    }

    public final void t(String str) {
        this.c = str;
    }
}
