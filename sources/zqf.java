// default package

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zqf {
    public final /* synthetic */ od1 a;

    public zqf(od1 od1Var) {
        this.a = od1Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((zqf) it.next()).a();
        }
    }

    public final void b(int i) {
        od1 od1Var = this.a;
        od1.g(od1Var, i);
        od1Var.d(i);
        Iterator it = new HashSet(od1Var.d).iterator();
        while (it.hasNext()) {
            ((zqf) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((zqf) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((zqf) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((zqf) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((zqf) it.next()).f();
        }
    }
}
