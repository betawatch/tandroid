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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class yx4 implements ComponentCallbacks, View.OnCreateContextMenuListener, fg6, doe, rq5, qba {
    public static final Object n0 = new Object();
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public bz4 N;
    public ay4 O;
    public yx4 Q;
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
    public xx4 c0;
    public Bundle d;
    public boolean d0;
    public boolean e0;
    public Bundle f;
    public String f0;
    public wf6 g0;
    public yx4 h;
    public hg6 h0;
    public final lx7 i0;
    public rba j0;
    public rz k0;
    public final ArrayList l0;
    public final vx4 m0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public cz4 P = new cz4();
    public final boolean X = true;
    public boolean b0 = true;

    public yx4() {
        new u04(this, (byte) 8);
        this.g0 = wf6.e;
        this.i0 = new lx7();
        this.l0 = new ArrayList();
        this.m0 = new vx4(this);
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
        ay4 ay4Var = this.O;
        if (ay4Var == null) {
            dld.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        by4 by4Var = ay4Var.e;
        LayoutInflater cloneInContext = by4Var.getLayoutInflater().cloneInContext(by4Var);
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
        ar4.f(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.P.X(bundle);
        cz4 cz4Var = this.P;
        cz4Var.H = false;
        cz4Var.I = false;
        cz4Var.O.g = false;
        cz4Var.u(1);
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
        bz4 bz4Var = this.N;
        if (bz4Var != null) {
            if (bz4Var == null ? false : bz4Var.P()) {
                dld.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // rq5
    public final aoe c() {
        Application application = null;
        if (this.N == null) {
            dld.b("Can't access ViewModels from detached fragment");
            return null;
        }
        rba rbaVar = this.j0;
        if (rbaVar != null) {
            return rbaVar;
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
        if (application == null && bz4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        rba rbaVar2 = new rba(application, this, this.f);
        this.j0 = rbaVar2;
        return rbaVar2;
    }

    @Override // rq5
    public final jx7 d() {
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
        if (application == null && bz4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        jx7 jx7Var = new jx7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) jx7Var.a;
        if (application != null) {
            linkedHashMap.put(zne.e, application);
        }
        linkedHashMap.put(xof.a, this);
        linkedHashMap.put(xof.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(xof.c, bundle);
        }
        return jx7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // doe
    public final coe f() {
        if (this.N == null) {
            dld.b("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            dld.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.N.O.d;
        coe coeVar = (coe) hashMap.get(this.e);
        if (coeVar != null) {
            return coeVar;
        }
        coe coeVar2 = new coe();
        hashMap.put(this.e, coeVar2);
        return coeVar2;
    }

    @Override // qba
    public final nq g() {
        return (nq) this.k0.d;
    }

    public evg h() {
        return new zl3(this);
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
        yx4 yx4Var = this.h;
        if (yx4Var == null) {
            bz4 bz4Var = this.N;
            yx4Var = (bz4Var == null || (str2 = this.n) == null) ? null : bz4Var.c.p(str2);
        }
        if (yx4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(yx4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        xx4 xx4Var = this.c0;
        printWriter.println(xx4Var == null ? false : xx4Var.a);
        xx4 xx4Var2 = this.c0;
        if ((xx4Var2 == null ? 0 : xx4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            xx4 xx4Var3 = this.c0;
            printWriter.println(xx4Var3 == null ? 0 : xx4Var3.b);
        }
        xx4 xx4Var4 = this.c0;
        if ((xx4Var4 == null ? 0 : xx4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            xx4 xx4Var5 = this.c0;
            printWriter.println(xx4Var5 == null ? 0 : xx4Var5.c);
        }
        xx4 xx4Var6 = this.c0;
        if ((xx4Var6 == null ? 0 : xx4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            xx4 xx4Var7 = this.c0;
            printWriter.println(xx4Var7 == null ? 0 : xx4Var7.d);
        }
        xx4 xx4Var8 = this.c0;
        if ((xx4Var8 == null ? 0 : xx4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            xx4 xx4Var9 = this.c0;
            printWriter.println(xx4Var9 != null ? xx4Var9.e : 0);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z);
        }
        if (n() != null) {
            new us4(this, f()).R(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.P + ":");
        this.P.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final xx4 j() {
        xx4 xx4Var = this.c0;
        if (xx4Var != null) {
            return xx4Var;
        }
        xx4 xx4Var2 = new xx4();
        Object obj = n0;
        xx4Var2.f = obj;
        xx4Var2.g = obj;
        xx4Var2.h = obj;
        xx4Var2.i = null;
        this.c0 = xx4Var2;
        return xx4Var2;
    }

    public final by4 k() {
        ay4 ay4Var = this.O;
        if (ay4Var == null) {
            return null;
        }
        return (by4) ay4Var.a;
    }

    public final bz4 l() {
        if (this.O != null) {
            return this.P;
        }
        ar4.f(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // fg6
    public final hg6 m() {
        return this.h0;
    }

    public final Context n() {
        ay4 ay4Var = this.O;
        if (ay4Var == null) {
            return null;
        }
        return ay4Var.b;
    }

    public final int o() {
        wf6 wf6Var = this.g0;
        return (wf6Var == wf6.b || this.Q == null) ? wf6Var.ordinal() : Math.min(wf6Var.ordinal(), this.Q.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        by4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            ar4.f(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.Y = true;
    }

    public final bz4 p() {
        bz4 bz4Var = this.N;
        if (bz4Var != null) {
            return bz4Var;
        }
        ar4.f(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.h0 = new hg6(this);
        this.k0 = new rz(this);
        this.j0 = null;
        ArrayList arrayList = this.l0;
        vx4 vx4Var = this.m0;
        if (arrayList.contains(vx4Var)) {
            return;
        }
        if (this.a >= 0) {
            vx4Var.a();
        } else {
            arrayList.add(vx4Var);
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
        this.P = new cz4();
        this.O = null;
        this.R = 0;
        this.S = 0;
        this.T = null;
        this.U = false;
        this.V = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.O == null) {
            ar4.f(this, " not attached to Activity", "Fragment ");
            return;
        }
        bz4 p = p();
        if (p.C != null) {
            String str = this.e;
            xy4 xy4Var = new xy4();
            xy4Var.a = str;
            xy4Var.b = i;
            p.F.addLast(xy4Var);
            p.C.a(intent);
            return;
        }
        ay4 ay4Var = p.w;
        ay4Var.getClass();
        intent.getClass();
        if (i == -1) {
            ay4Var.b.startActivity(intent, null);
        } else {
            dld.b("Starting activity with a requestCode requires a FragmentActivity host");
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
            yx4 yx4Var = this.Q;
            if (yx4Var == null ? false : yx4Var.u()) {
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
        if (bz4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.Y = true;
        ay4 ay4Var = this.O;
        if ((ay4Var == null ? null : ay4Var.a) != null) {
            this.Y = true;
        }
    }

    public void z(Bundle bundle) {
        this.Y = true;
        L();
        cz4 cz4Var = this.P;
        if (cz4Var.v >= 1) {
            return;
        }
        cz4Var.H = false;
        cz4Var.I = false;
        cz4Var.O.g = false;
        cz4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
