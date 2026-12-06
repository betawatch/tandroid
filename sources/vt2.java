// default package

import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class vt2 {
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

    public final void q(ju2 ju2Var, yt2 yt2Var) {
        String str = (String) this.c;
        if (str != null && !str.isEmpty()) {
            yt2Var.b = (String) this.c;
        }
        HashMap hashMap = ju2Var.a;
        String str2 = yt2Var.a;
        if (hashMap.containsKey(str2)) {
            fpb.c(f10.i("Config key registered twice: ", str2));
        } else if (ju2Var.b.add(yt2Var.e())) {
            hashMap.put(str2, yt2Var);
        } else {
            ka5.o(yt2Var.e(), "Config storage key used twice: ");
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
        fpb.c("Config key without a name");
        return null;
    }

    public final void t(String str) {
        this.c = str;
    }
}
