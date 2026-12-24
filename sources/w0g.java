// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class w0g {
    public final /* synthetic */ we1 a;

    public w0g(we1 we1Var) {
        this.a = we1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((w0g) it.next()).a();
        }
    }

    public final void b(int i) {
        we1 we1Var = this.a;
        we1.g(we1Var, i);
        we1Var.d(i);
        Iterator it = new HashSet(we1Var.d).iterator();
        while (it.hasNext()) {
            ((w0g) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((w0g) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((w0g) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((w0g) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((w0g) it.next()).f();
        }
    }
}
