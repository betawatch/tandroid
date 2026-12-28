// default package

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class zt4 implements ComponentCallbacks, View.OnCreateContextMenuListener, da6, ref, dl5, a2a {
    public static final Object n0 = new Object();
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public bv4 N;
    public bu4 O;
    public zt4 Q;
    public int R;
    public int S;
    public String T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean Y;
    public ViewGroup Z;
    public boolean a0;
    public Bundle b;
    public SparseArray c;
    public yt4 c0;
    public Bundle d;
    public boolean d0;
    public boolean e0;
    public Bundle f;
    public String f0;
    public u96 g0;
    public zt4 h;
    public fa6 h0;
    public final hq7 i0;
    public b2a j0;
    public cz k0;
    public final ArrayList l0;
    public final wt4 m0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public cv4 P = new cv4();
    public final boolean X = true;
    public boolean b0 = true;

    public zt4() {
        new qu3(this, (byte) 10);
        this.g0 = u96.e;
        this.i0 = new hq7();
        this.l0 = new ArrayList();
        this.m0 = new wt4(this);
        r();
    }

    public void A() {
        this.Y = true;
    }

    public void B() {
        this.Y = true;
    }

    public void C() {
        this.Y = true;
    }

    public LayoutInflater D(Bundle bundle) {
        bu4 bu4Var = this.O;
        if (bu4Var == null) {
            vce.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        cu4 cu4Var = bu4Var.e;
        LayoutInflater cloneInContext = cu4Var.getLayoutInflater().cloneInContext(cu4Var);
        cloneInContext.setFactory2(this.P.f);
        return cloneInContext;
    }

    public void E() {
        this.Y = true;
    }

    public void F() {
        this.Y = true;
    }

    public abstract void H();

    public abstract void I();

    public void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.P.R();
        this.L = true;
        f();
    }

    public final Context K() {
        Context n = n();
        if (n != null) {
            return n;
        }
        fn4.e(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.P.X(bundle);
        cv4 cv4Var = this.P;
        cv4Var.H = false;
        cv4Var.I = false;
        cv4Var.O.g = false;
        cv4Var.u(1);
    }

    public final void M(int i, int i2, int i3, int i4) {
        if (this.c0 == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        j().b = i;
        j().c = i2;
        j().d = i3;
        j().e = i4;
    }

    public final void N(Bundle bundle) {
        bv4 bv4Var = this.N;
        if (bv4Var != null) {
            if (bv4Var == null ? false : bv4Var.P()) {
                vce.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // dl5
    public final oef c() {
        Application application = null;
        if (this.N == null) {
            vce.b("Can't access ViewModels from detached fragment");
            return null;
        }
        b2a b2aVar = this.j0;
        if (b2aVar != null) {
            return b2aVar;
        }
        Context applicationContext = K().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && bv4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        b2a b2aVar2 = new b2a(application, this, this.f);
        this.j0 = b2aVar2;
        return b2aVar2;
    }

    @Override // dl5
    public final fq7 d() {
        Application application;
        Context applicationContext = K().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && bv4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        fq7 fq7Var = new fq7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) fq7Var.a;
        if (application != null) {
            linkedHashMap.put(nef.e, application);
        }
        linkedHashMap.put(efg.a, this);
        linkedHashMap.put(efg.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(efg.c, bundle);
        }
        return fq7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // ref
    public final qef f() {
        if (this.N == null) {
            vce.b("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            vce.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.N.O.d;
        qef qefVar = (qef) hashMap.get(this.e);
        if (qefVar != null) {
            return qefVar;
        }
        qef qefVar2 = new qef();
        hashMap.put(this.e, qefVar2);
        return qefVar2;
    }

    @Override // a2a
    public final aq g() {
        return (aq) this.k0.d;
    }

    public amh h() {
        return new bj3(this);
    }

    public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.R));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.S));
        printWriter.print(" mTag=");
        printWriter.println(this.T);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.M);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.w);
        printWriter.print(" mRemoving=");
        printWriter.print(this.x);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.H);
        printWriter.print(" mInLayout=");
        printWriter.println(this.I);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.U);
        printWriter.print(" mDetached=");
        printWriter.print(this.V);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.X);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.W);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.b0);
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.N);
        }
        if (this.O != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.O);
        }
        if (this.Q != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.Q);
        }
        if (this.f != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f);
        }
        if (this.b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.b);
        }
        if (this.c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.c);
        }
        if (this.d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.d);
        }
        zt4 zt4Var = this.h;
        if (zt4Var == null) {
            bv4 bv4Var = this.N;
            zt4Var = (bv4Var == null || (str2 = this.n) == null) ? null : bv4Var.c.m(str2);
        }
        if (zt4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(zt4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        yt4 yt4Var = this.c0;
        printWriter.println(yt4Var == null ? false : yt4Var.a);
        yt4 yt4Var2 = this.c0;
        if ((yt4Var2 == null ? 0 : yt4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            yt4 yt4Var3 = this.c0;
            printWriter.println(yt4Var3 == null ? 0 : yt4Var3.b);
        }
        yt4 yt4Var4 = this.c0;
        if ((yt4Var4 == null ? 0 : yt4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            yt4 yt4Var5 = this.c0;
            printWriter.println(yt4Var5 == null ? 0 : yt4Var5.c);
        }
        yt4 yt4Var6 = this.c0;
        if ((yt4Var6 == null ? 0 : yt4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            yt4 yt4Var7 = this.c0;
            printWriter.println(yt4Var7 == null ? 0 : yt4Var7.d);
        }
        yt4 yt4Var8 = this.c0;
        if ((yt4Var8 == null ? 0 : yt4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            yt4 yt4Var9 = this.c0;
            printWriter.println(yt4Var9 != null ? yt4Var9.e : 0);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z);
        }
        if (n() != null) {
            new jf4(this, f()).H(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.P + ":");
        this.P.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final yt4 j() {
        yt4 yt4Var = this.c0;
        if (yt4Var != null) {
            return yt4Var;
        }
        yt4 yt4Var2 = new yt4();
        Object obj = n0;
        yt4Var2.f = obj;
        yt4Var2.g = obj;
        yt4Var2.h = obj;
        yt4Var2.i = null;
        this.c0 = yt4Var2;
        return yt4Var2;
    }

    public final cu4 k() {
        bu4 bu4Var = this.O;
        if (bu4Var == null) {
            return null;
        }
        return (cu4) bu4Var.a;
    }

    public final bv4 l() {
        if (this.O != null) {
            return this.P;
        }
        fn4.e(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // da6
    public final fa6 m() {
        return this.h0;
    }

    public final Context n() {
        bu4 bu4Var = this.O;
        if (bu4Var == null) {
            return null;
        }
        return bu4Var.b;
    }

    public final int o() {
        u96 u96Var = this.g0;
        return (u96Var == u96.b || this.Q == null) ? u96Var.ordinal() : Math.min(u96Var.ordinal(), this.Q.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        cu4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            fn4.e(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.Y = true;
    }

    public final bv4 p() {
        bv4 bv4Var = this.N;
        if (bv4Var != null) {
            return bv4Var;
        }
        fn4.e(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.h0 = new fa6(this);
        this.k0 = new cz(this);
        this.j0 = null;
        ArrayList arrayList = this.l0;
        wt4 wt4Var = this.m0;
        if (arrayList.contains(wt4Var)) {
            return;
        }
        if (this.a >= 0) {
            wt4Var.a();
        } else {
            arrayList.add(wt4Var);
        }
    }

    public final void s() {
        r();
        this.f0 = this.e;
        this.e = UUID.randomUUID().toString();
        this.w = false;
        this.x = false;
        this.H = false;
        this.I = false;
        this.K = false;
        this.M = 0;
        this.N = null;
        this.P = new cv4();
        this.O = null;
        this.R = 0;
        this.S = 0;
        this.T = null;
        this.U = false;
        this.V = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.O == null) {
            fn4.e(this, " not attached to Activity", "Fragment ");
            return;
        }
        bv4 p = p();
        if (p.C != null) {
            String str = this.e;
            xu4 xu4Var = new xu4();
            xu4Var.a = str;
            xu4Var.b = i;
            p.F.addLast(xu4Var);
            p.C.a(intent);
            return;
        }
        bu4 bu4Var = p.w;
        bu4Var.getClass();
        intent.getClass();
        if (i == -1) {
            bu4Var.b.startActivity(intent, null);
        } else {
            vce.b("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public final boolean t() {
        return this.O != null && this.w;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.e);
        if (this.R != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.R));
        }
        if (this.T != null) {
            sb.append(" tag=");
            sb.append(this.T);
        }
        sb.append(")");
        return sb.toString();
    }

    public final boolean u() {
        if (this.U) {
            return true;
        }
        if (this.N != null) {
            zt4 zt4Var = this.Q;
            if (zt4Var == null ? false : zt4Var.u()) {
                return true;
            }
        }
        return false;
    }

    public final boolean v() {
        return this.M > 0;
    }

    public void w() {
        this.Y = true;
    }

    public void x(int i, int i2, Intent intent) {
        if (bv4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.Y = true;
        bu4 bu4Var = this.O;
        if ((bu4Var == null ? null : bu4Var.a) != null) {
            this.Y = true;
        }
    }

    public void z(Bundle bundle) {
        this.Y = true;
        L();
        cv4 cv4Var = this.P;
        if (cv4Var.v >= 1) {
            return;
        }
        cv4Var.H = false;
        cv4Var.I = false;
        cv4Var.O.g = false;
        cv4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
