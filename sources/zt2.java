// default package

import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class zt2 {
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

    public final void q(nu2 nu2Var, cu2 cu2Var) {
        String str = (String) this.c;
        if (str != null && !str.isEmpty()) {
            cu2Var.b = (String) this.c;
        }
        HashMap hashMap = nu2Var.a;
        String str2 = cu2Var.a;
        if (hashMap.containsKey(str2)) {
            xpb.d(j10.i("Config key registered twice: ", str2));
        } else if (nu2Var.b.add(cu2Var.e())) {
            hashMap.put(str2, cu2Var);
        } else {
            pb5.o(cu2Var.e(), "Config storage key used twice: ");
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
        xpb.d("Config key without a name");
        return null;
    }

    public final void t(String str) {
        this.c = str;
    }
}
