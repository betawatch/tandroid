// default package

import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class y7c {
    public boolean A;
    public se9 B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public HashMap H;
    public HashSet I;
    public int e;
    public int f;
    public int g;
    public int h;
    public se9 m;
    public se9 n;
    public se9 o;
    public int p;
    public se9 q;
    public se9 r;
    public int s;
    public int t;
    public int u;
    public se9 v;
    public x7c w;
    public boolean x;
    public se9 y;
    public int z;
    public int a = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int b = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int c = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int d = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public int j = ConnectionsManager.DEFAULT_DATACENTER_ID;
    public boolean k = true;
    public boolean l = true;

    public y7c() {
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        this.m = se9Var;
        this.n = se9Var;
        this.o = se9Var;
        this.p = 0;
        this.q = se9Var;
        this.r = se9Var;
        this.s = 0;
        this.t = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.u = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.v = se9Var;
        this.w = x7c.d;
        this.x = false;
        this.y = se9Var;
        this.z = 0;
        this.A = true;
        this.B = se9Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static se9 e(String[] strArr) {
        fs5 p = is5.p();
        for (String str : strArr) {
            str.getClass();
            p.c(gic.U(str));
        }
        return p.f();
    }

    public void a(w7c w7cVar) {
        this.H.put(w7cVar.a, w7cVar);
    }

    public z7c b() {
        return new z7c(this);
    }

    public y7c c() {
        this.H.clear();
        return this;
    }

    public final void d(z7c z7cVar) {
        this.a = z7cVar.a;
        this.b = z7cVar.b;
        this.c = z7cVar.c;
        this.d = z7cVar.d;
        this.e = z7cVar.e;
        this.f = z7cVar.f;
        this.g = z7cVar.g;
        this.h = z7cVar.h;
        this.i = z7cVar.i;
        this.j = z7cVar.j;
        this.k = z7cVar.k;
        this.l = z7cVar.l;
        this.n = z7cVar.n;
        this.m = z7cVar.m;
        this.o = z7cVar.o;
        this.p = z7cVar.p;
        this.q = z7cVar.q;
        this.s = z7cVar.s;
        this.r = z7cVar.r;
        this.t = z7cVar.t;
        this.u = z7cVar.u;
        this.v = z7cVar.v;
        this.w = z7cVar.w;
        this.x = z7cVar.x;
        this.y = z7cVar.y;
        this.z = z7cVar.A;
        this.A = z7cVar.B;
        this.B = z7cVar.z;
        this.C = z7cVar.C;
        this.D = z7cVar.D;
        this.E = z7cVar.E;
        this.F = z7cVar.F;
        this.G = z7cVar.G;
        this.I = new HashSet(z7cVar.I);
        this.H = new HashMap(z7cVar.H);
    }
}
