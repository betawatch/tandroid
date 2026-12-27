// default package

import android.os.Looper;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class xw7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final h9a b = new h9a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final t04 j;

    public xw7() {
        Object obj = k;
        this.f = obj;
        this.j = new t04(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        wt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        ujd.b(cz6.n("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(rm6 rm6Var) {
        if (rm6Var.b) {
            if (!rm6Var.e()) {
                rm6Var.a(false);
                return;
            }
            int i = rm6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            rm6Var.c = i2;
            rm6Var.a.U0(this.e);
        }
    }

    public final void c(rm6 rm6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (rm6Var != null) {
                b(rm6Var);
                rm6Var = null;
            } else {
                h9a h9aVar = this.b;
                f9a f9aVar = new f9a(h9aVar);
                h9aVar.c.put(f9aVar, Boolean.FALSE);
                while (f9aVar.hasNext()) {
                    b((rm6) ((Map.Entry) f9aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(dg6 dg6Var, i68 i68Var) {
        Object obj;
        a("observe");
        if (dg6Var.m().b != uf6.a) {
            qm6 qm6Var = new qm6(this, dg6Var, i68Var);
            h9a h9aVar = this.b;
            e9a c = h9aVar.c(i68Var);
            if (c != null) {
                obj = c.b;
            } else {
                e9a e9aVar = new e9a(i68Var, qm6Var);
                h9aVar.d++;
                e9a e9aVar2 = h9aVar.b;
                if (e9aVar2 == null) {
                    h9aVar.a = e9aVar;
                    h9aVar.b = e9aVar;
                } else {
                    e9aVar2.c = e9aVar;
                    e9aVar.d = e9aVar2;
                    h9aVar.b = e9aVar;
                }
                obj = null;
            }
            rm6 rm6Var = (rm6) obj;
            if (rm6Var == null) {
                dg6Var.m().a(qm6Var);
            } else {
                if (rm6Var.d(dg6Var)) {
                    return;
                }
                no6.j("Cannot add the same observer with different lifecycles");
            }
        }
    }

    public final void g(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            wt.a().b(this.j);
        }
    }

    public void h(i68 i68Var) {
        a("removeObserver");
        rm6 rm6Var = (rm6) this.b.g(i68Var);
        if (rm6Var == null) {
            return;
        }
        rm6Var.c();
        rm6Var.a(false);
    }

    public final void i(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public void e() {
    }

    public void f() {
    }
}
