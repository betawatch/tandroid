// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ws4 {
    public final ap4 a;
    public final rda b;
    public final gr4 c;
    public boolean d = false;
    public int e = -1;

    public ws4(ap4 ap4Var, rda rdaVar, ClassLoader classLoader, ds4 ds4Var, Bundle bundle) {
        this.a = ap4Var;
        this.b = rdaVar;
        vs4 vs4Var = (vs4) bundle.getParcelable("state");
        gr4 a = ds4Var.a(vs4Var.a);
        a.e = vs4Var.b;
        a.E = vs4Var.c;
        a.G = vs4Var.d;
        a.H = true;
        a.O = vs4Var.e;
        a.P = vs4Var.f;
        a.Q = vs4Var.h;
        a.T = vs4Var.n;
        a.x = vs4Var.r;
        a.S = vs4Var.s;
        a.R = vs4Var.w;
        a.d0 = c66.values()[vs4Var.x];
        a.n = vs4Var.y;
        a.r = vs4Var.E;
        a.Y = vs4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (js4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + gr4Var);
        }
        Bundle bundle = gr4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        gr4Var.M.R();
        gr4Var.a = 3;
        gr4Var.V = false;
        gr4Var.w();
        if (!gr4Var.V) {
            kk4.f(gr4Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (js4.K(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + gr4Var);
        }
        gr4Var.b = null;
        ks4 ks4Var = gr4Var.M;
        ks4Var.H = false;
        ks4Var.I = false;
        ks4Var.O.g = false;
        ks4Var.u(4);
        this.a.b(gr4Var, false);
    }

    public final void b() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + gr4Var);
        }
        gr4 gr4Var2 = gr4Var.h;
        ws4 ws4Var = null;
        rda rdaVar = this.b;
        if (gr4Var2 != null) {
            ws4 ws4Var2 = (ws4) ((HashMap) rdaVar.b).get(gr4Var2.e);
            if (ws4Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(gr4Var);
                gr4 gr4Var3 = gr4Var.h;
                sb.append(" declared target fragment ");
                sb.append(gr4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            gr4Var.n = gr4Var.h.e;
            gr4Var.h = null;
            ws4Var = ws4Var2;
        } else {
            String str = gr4Var.n;
            if (str != null && (ws4Var = (ws4) ((HashMap) rdaVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(gr4Var);
                sb2.append(" declared target fragment ");
                qmb.g(m00.k(sb2, gr4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (ws4Var != null) {
            ws4Var.j();
        }
        js4 js4Var = gr4Var.K;
        gr4Var.L = js4Var.w;
        gr4Var.N = js4Var.y;
        ap4 ap4Var = this.a;
        ap4Var.K(gr4Var, false);
        ArrayList arrayList = gr4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dr4) obj).a();
        }
        arrayList.clear();
        gr4Var.M.b(gr4Var.L, gr4Var.h(), gr4Var);
        gr4Var.a = 0;
        gr4Var.V = false;
        gr4Var.y(gr4Var.L.b);
        if (!gr4Var.V) {
            kk4.f(gr4Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = gr4Var.K.p.iterator();
        while (it.hasNext()) {
            ((ns4) it.next()).a();
        }
        ks4 ks4Var = gr4Var.M;
        ks4Var.H = false;
        ks4Var.I = false;
        ks4Var.O.g = false;
        ks4Var.u(0);
        ap4Var.x(gr4Var, false);
    }

    public final int c() {
        zd3 zd3Var;
        gr4 gr4Var = this.c;
        if (gr4Var.K == null) {
            return gr4Var.a;
        }
        int i = this.e;
        int ordinal = gr4Var.d0.ordinal();
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        if (gr4Var.E) {
            boolean z = gr4Var.F;
            int i2 = this.e;
            i = z ? Math.max(i2, 2) : i2 < 4 ? Math.min(i, gr4Var.a) : Math.min(i, 1);
        }
        if (gr4Var.G && gr4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!gr4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = gr4Var.W;
        if (viewGroup != null) {
            gr4Var.p().I().getClass();
            Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
            if (tag instanceof zd3) {
                zd3Var = (zd3) tag;
            } else {
                zd3Var = new zd3(viewGroup);
                viewGroup.setTag(R.id.special_effects_controller_view_tag, zd3Var);
            }
            Iterator it = zd3Var.b.iterator();
            if (it.hasNext()) {
                throw null;
            }
            Iterator it2 = zd3Var.c.iterator();
            if (it2.hasNext()) {
                throw null;
            }
        }
        if (gr4Var.x) {
            i = gr4Var.v() ? Math.min(i, 1) : Math.min(i, -1);
        }
        if (gr4Var.X && gr4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (gr4Var.y) {
            i = Math.max(i, 3);
        }
        if (js4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + gr4Var);
        }
        return i;
    }

    public final void d() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + gr4Var);
        }
        Bundle bundle = gr4Var.b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (gr4Var.b0) {
            gr4Var.a = 1;
            gr4Var.L();
            return;
        }
        ap4 ap4Var = this.a;
        ap4Var.L(gr4Var, false);
        gr4Var.M.R();
        gr4Var.a = 1;
        gr4Var.V = false;
        gr4Var.e0.a(new er4());
        gr4Var.z(bundle2);
        gr4Var.b0 = true;
        if (!gr4Var.V) {
            kk4.f(gr4Var, " did not call through to super.onCreate()");
        } else {
            gr4Var.e0.e(b66.ON_CREATE);
            ap4Var.B(gr4Var, false);
        }
    }

    public final void e() {
        String str;
        gr4 gr4Var = this.c;
        if (gr4Var.E) {
            return;
        }
        if (js4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + gr4Var);
        }
        Bundle bundle = gr4Var.b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater D = gr4Var.D(bundle2);
        ViewGroup viewGroup2 = gr4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = gr4Var.P;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + gr4Var + " for a container view with no id");
                }
                viewGroup = (ViewGroup) gr4Var.K.x.b(i);
                if (viewGroup == null) {
                    if (!gr4Var.H && !gr4Var.G) {
                        try {
                            str = gr4Var.K().getResources().getResourceName(gr4Var.P);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(gr4Var.P) + " (" + str + ") for fragment " + gr4Var);
                    }
                } else if (!(viewGroup instanceof kr4)) {
                    xs4 xs4Var = ys4.a;
                    ys4.b(new os4(gr4Var, "Attempting to add fragment " + gr4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    ys4.a(gr4Var).getClass();
                }
            }
        }
        gr4Var.W = viewGroup;
        gr4Var.J(D, viewGroup, bundle2);
        gr4Var.a = 2;
    }

    public final void f() {
        gr4 l;
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + gr4Var);
        }
        boolean z = true;
        int i = 0;
        boolean z2 = gr4Var.x && !gr4Var.v();
        rda rdaVar = this.b;
        if (z2) {
            rdaVar.H(gr4Var.e, null);
        } else {
            ms4 ms4Var = (ms4) rdaVar.d;
            if (!((ms4Var.b.containsKey(gr4Var.e) && ms4Var.e) ? ms4Var.f : true)) {
                String str = gr4Var.n;
                if (str != null && (l = rdaVar.l(str)) != null && l.T) {
                    gr4Var.h = l;
                }
                gr4Var.a = 0;
                return;
            }
        }
        ir4 ir4Var = gr4Var.L;
        if (ir4Var != null) {
            z = ((ms4) rdaVar.d).f;
        } else {
            Context context = ir4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z2 || z) {
            ((ms4) rdaVar.d).c(gr4Var, false);
        }
        gr4Var.M.l();
        gr4Var.e0.e(b66.ON_DESTROY);
        gr4Var.a = 0;
        gr4Var.V = false;
        gr4Var.b0 = false;
        gr4Var.A();
        if (!gr4Var.V) {
            kk4.f(gr4Var, " did not call through to super.onDestroy()");
            return;
        }
        this.a.E(gr4Var, false);
        ArrayList p = rdaVar.p();
        int size = p.size();
        while (i < size) {
            Object obj = p.get(i);
            i++;
            ws4 ws4Var = (ws4) obj;
            if (ws4Var != null) {
                gr4 gr4Var2 = ws4Var.c;
                if (gr4Var.e.equals(gr4Var2.n)) {
                    gr4Var2.h = gr4Var;
                    gr4Var2.n = null;
                }
            }
        }
        String str2 = gr4Var.n;
        if (str2 != null) {
            gr4Var.h = rdaVar.l(str2);
        }
        rdaVar.x(this);
    }

    public final void g() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + gr4Var);
        }
        gr4Var.M.u(1);
        gr4Var.a = 1;
        gr4Var.V = false;
        gr4Var.B();
        if (!gr4Var.V) {
            kk4.f(gr4Var, " did not call through to super.onDestroyView()");
            return;
        }
        jta jtaVar = ((zd6) new wm8(gr4Var.f(), zd6.d).r(zd6.class)).b;
        int i = jtaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((yd6) jtaVar.b[i2]).j();
        }
        gr4Var.I = false;
        this.a.R(gr4Var, false);
        gr4Var.W = null;
        gr4Var.f0.i(null);
        gr4Var.F = false;
    }

    public final void h() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + gr4Var);
        }
        gr4Var.a = -1;
        gr4Var.V = false;
        gr4Var.C();
        if (!gr4Var.V) {
            kk4.f(gr4Var, " did not call through to super.onDetach()");
            return;
        }
        ks4 ks4Var = gr4Var.M;
        if (!ks4Var.J) {
            ks4Var.l();
            gr4Var.M = new ks4();
        }
        this.a.G(gr4Var, false);
        gr4Var.a = -1;
        gr4Var.L = null;
        gr4Var.N = null;
        gr4Var.K = null;
        if (!gr4Var.x || gr4Var.v()) {
            ms4 ms4Var = (ms4) this.b.d;
            if (!((ms4Var.b.containsKey(gr4Var.e) && ms4Var.e) ? ms4Var.f : true)) {
                return;
            }
        }
        if (js4.K(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + gr4Var);
        }
        gr4Var.s();
    }

    public final void i() {
        gr4 gr4Var = this.c;
        if (gr4Var.E && gr4Var.F && !gr4Var.I) {
            if (js4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + gr4Var);
            }
            Bundle bundle = gr4Var.b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            gr4Var.J(gr4Var.D(bundle2), null, bundle2);
        }
    }

    public final void j() {
        rda rdaVar = this.b;
        boolean z = this.d;
        gr4 gr4Var = this.c;
        if (z) {
            if (js4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + gr4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = gr4Var.a;
                if (c == i) {
                    if (!z2 && i == -1 && gr4Var.x && !gr4Var.v()) {
                        if (js4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + gr4Var);
                        }
                        ((ms4) rdaVar.d).c(gr4Var, true);
                        rdaVar.x(this);
                        if (js4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + gr4Var);
                        }
                        gr4Var.s();
                    }
                    if (gr4Var.a0) {
                        js4 js4Var = gr4Var.K;
                        if (js4Var != null && gr4Var.w && js4.L(gr4Var)) {
                            js4Var.G = true;
                        }
                        gr4Var.a0 = false;
                        gr4Var.M.o();
                    }
                    return;
                }
                if (c <= i) {
                    switch (i - 1) {
                        case -1:
                            h();
                            break;
                        case 0:
                            f();
                            break;
                        case 1:
                            g();
                            gr4Var.a = 1;
                            break;
                        case 2:
                            gr4Var.F = false;
                            gr4Var.a = 2;
                            break;
                        case 3:
                            if (js4.K(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + gr4Var);
                            }
                            gr4Var.a = 3;
                            break;
                        case 4:
                            o();
                            break;
                        case 5:
                            gr4Var.a = 5;
                            break;
                        case 6:
                            k();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            gr4Var.a = 4;
                            break;
                        case 5:
                            n();
                            break;
                        case 6:
                            gr4Var.a = 6;
                            break;
                        case 7:
                            m();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + gr4Var);
        }
        gr4Var.M.u(5);
        gr4Var.e0.e(b66.ON_PAUSE);
        gr4Var.a = 6;
        gr4Var.V = false;
        gr4Var.E();
        if (gr4Var.V) {
            this.a.J(gr4Var, false);
        } else {
            kk4.f(gr4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        gr4 gr4Var = this.c;
        Bundle bundle = gr4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (gr4Var.b.getBundle("savedInstanceState") == null) {
                gr4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                gr4Var.c = gr4Var.b.getSparseParcelableArray("viewState");
                gr4Var.d = gr4Var.b.getBundle("viewRegistryState");
                vs4 vs4Var = (vs4) gr4Var.b.getParcelable("state");
                if (vs4Var != null) {
                    gr4Var.n = vs4Var.y;
                    gr4Var.r = vs4Var.E;
                    gr4Var.Y = vs4Var.F;
                }
                if (gr4Var.Y) {
                    return;
                }
                gr4Var.X = true;
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + gr4Var, e);
            }
        }
    }

    public final void m() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + gr4Var);
        }
        fr4 fr4Var = gr4Var.Z;
        View view = fr4Var == null ? null : fr4Var.i;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        gr4Var.j().i = null;
        gr4Var.M.R();
        gr4Var.M.A(true);
        gr4Var.a = 7;
        gr4Var.V = false;
        gr4Var.F();
        if (!gr4Var.V) {
            kk4.f(gr4Var, " did not call through to super.onResume()");
            return;
        }
        gr4Var.e0.e(b66.ON_RESUME);
        ks4 ks4Var = gr4Var.M;
        ks4Var.H = false;
        ks4Var.I = false;
        ks4Var.O.g = false;
        ks4Var.u(7);
        this.a.M(gr4Var, false);
        this.b.H(gr4Var.e, null);
        gr4Var.b = null;
        gr4Var.c = null;
        gr4Var.d = null;
    }

    public final void n() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + gr4Var);
        }
        gr4Var.M.R();
        gr4Var.M.A(true);
        gr4Var.a = 5;
        gr4Var.V = false;
        gr4Var.H();
        if (!gr4Var.V) {
            kk4.f(gr4Var, " did not call through to super.onStart()");
            return;
        }
        gr4Var.e0.e(b66.ON_START);
        ks4 ks4Var = gr4Var.M;
        ks4Var.H = false;
        ks4Var.I = false;
        ks4Var.O.g = false;
        ks4Var.u(5);
        this.a.O(gr4Var, false);
    }

    public final void o() {
        boolean K = js4.K(3);
        gr4 gr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + gr4Var);
        }
        ks4 ks4Var = gr4Var.M;
        ks4Var.I = true;
        ks4Var.O.g = true;
        ks4Var.u(4);
        gr4Var.e0.e(b66.ON_STOP);
        gr4Var.a = 4;
        gr4Var.V = false;
        gr4Var.I();
        if (gr4Var.V) {
            this.a.Q(gr4Var, false);
        } else {
            kk4.f(gr4Var, " did not call through to super.onStop()");
        }
    }

    public ws4(ap4 ap4Var, rda rdaVar, gr4 gr4Var) {
        this.a = ap4Var;
        this.b = rdaVar;
        this.c = gr4Var;
    }

    public ws4(ap4 ap4Var, rda rdaVar, gr4 gr4Var, Bundle bundle) {
        this.a = ap4Var;
        this.b = rdaVar;
        this.c = gr4Var;
        gr4Var.c = null;
        gr4Var.d = null;
        gr4Var.J = 0;
        gr4Var.F = false;
        gr4Var.w = false;
        gr4 gr4Var2 = gr4Var.h;
        gr4Var.n = gr4Var2 != null ? gr4Var2.e : null;
        gr4Var.h = null;
        gr4Var.b = bundle;
        gr4Var.f = bundle.getBundle("arguments");
    }
}
