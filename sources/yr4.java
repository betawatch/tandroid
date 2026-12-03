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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class yr4 implements ComponentCallbacks, View.OnCreateContextMenuListener, e76, tnc, ii5, ez9 {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public bt4 K;
    public as4 L;
    public yr4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public xr4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public v66 d0;
    public g76 e0;
    public Bundle f;
    public final rn7 f0;
    public fz9 g0;
    public yr4 h;
    public dy h0;
    public final ArrayList i0;
    public final vr4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public ct4 M = new ct4();
    public final boolean U = true;
    public boolean Y = true;

    public yr4() {
        new fw3(this, (byte) 8);
        this.d0 = v66.e;
        this.f0 = new rn7();
        this.i0 = new ArrayList();
        this.j0 = new vr4(this);
        r();
    }

    public void A() {
        this.V = true;
    }

    public void B() {
        this.V = true;
    }

    public void C() {
        this.V = true;
    }

    public LayoutInflater D(Bundle bundle) {
        as4 as4Var = this.L;
        if (as4Var == null) {
            jnb.g("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        bs4 bs4Var = as4Var.e;
        LayoutInflater cloneInContext = bs4Var.getLayoutInflater().cloneInContext(bs4Var);
        cloneInContext.setFactory2(this.M.f);
        return cloneInContext;
    }

    public void E() {
        this.V = true;
    }

    public void F() {
        this.V = true;
    }

    public abstract void H();

    public abstract void I();

    public void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.M.R();
        this.I = true;
        f();
    }

    public final Context K() {
        Context n = n();
        if (n != null) {
            return n;
        }
        dl4.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.M.X(bundle);
        ct4 ct4Var = this.M;
        ct4Var.H = false;
        ct4Var.I = false;
        ct4Var.O.g = false;
        ct4Var.u(1);
    }

    public final void M(int i, int i2, int i3, int i4) {
        if (this.Z == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        j().b = i;
        j().c = i2;
        j().d = i3;
        j().e = i4;
    }

    public final void N(Bundle bundle) {
        bt4 bt4Var = this.K;
        if (bt4Var != null) {
            if (bt4Var == null ? false : bt4Var.P()) {
                jnb.g("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // ii5
    public final rnc c() {
        Application application = null;
        if (this.K == null) {
            jnb.g("Can't access ViewModels from detached fragment");
            return null;
        }
        fz9 fz9Var = this.g0;
        if (fz9Var != null) {
            return fz9Var;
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
        if (application == null && bt4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        fz9 fz9Var2 = new fz9(application, this, this.f);
        this.g0 = fz9Var2;
        return fz9Var2;
    }

    @Override // ii5
    public final pn7 d() {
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
        if (application == null && bt4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        pn7 pn7Var = new pn7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) pn7Var.a;
        if (application != null) {
            linkedHashMap.put(qnc.I, application);
        }
        linkedHashMap.put(eod.a, this);
        linkedHashMap.put(eod.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(eod.c, bundle);
        }
        return pn7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // tnc
    public final snc f() {
        if (this.K == null) {
            jnb.g("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            jnb.g("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.K.O.d;
        snc sncVar = (snc) hashMap.get(this.e);
        if (sncVar != null) {
            return sncVar;
        }
        snc sncVar2 = new snc();
        hashMap.put(this.e, sncVar2);
        return sncVar2;
    }

    @Override // ez9
    public final ap g() {
        return (ap) this.h0.d;
    }

    public aue h() {
        return new qh3(this);
    }

    public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.O));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.P));
        printWriter.print(" mTag=");
        printWriter.println(this.Q);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.J);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.w);
        printWriter.print(" mRemoving=");
        printWriter.print(this.x);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.E);
        printWriter.print(" mInLayout=");
        printWriter.println(this.F);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.R);
        printWriter.print(" mDetached=");
        printWriter.print(this.S);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.U);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.T);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.Y);
        if (this.K != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.K);
        }
        if (this.L != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.L);
        }
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.N);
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
        yr4 yr4Var = this.h;
        if (yr4Var == null) {
            bt4 bt4Var = this.K;
            yr4Var = (bt4Var == null || (str2 = this.n) == null) ? null : bt4Var.c.m(str2);
        }
        if (yr4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(yr4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        xr4 xr4Var = this.Z;
        printWriter.println(xr4Var == null ? false : xr4Var.a);
        xr4 xr4Var2 = this.Z;
        if ((xr4Var2 == null ? 0 : xr4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            xr4 xr4Var3 = this.Z;
            printWriter.println(xr4Var3 == null ? 0 : xr4Var3.b);
        }
        xr4 xr4Var4 = this.Z;
        if ((xr4Var4 == null ? 0 : xr4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            xr4 xr4Var5 = this.Z;
            printWriter.println(xr4Var5 == null ? 0 : xr4Var5.c);
        }
        xr4 xr4Var6 = this.Z;
        if ((xr4Var6 == null ? 0 : xr4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            xr4 xr4Var7 = this.Z;
            printWriter.println(xr4Var7 == null ? 0 : xr4Var7.d);
        }
        xr4 xr4Var8 = this.Z;
        if ((xr4Var8 == null ? 0 : xr4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            xr4 xr4Var9 = this.Z;
            printWriter.println(xr4Var9 != null ? xr4Var9.e : 0);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new dm4(this, f()).j(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final xr4 j() {
        xr4 xr4Var = this.Z;
        if (xr4Var != null) {
            return xr4Var;
        }
        xr4 xr4Var2 = new xr4();
        Object obj = k0;
        xr4Var2.f = obj;
        xr4Var2.g = obj;
        xr4Var2.h = obj;
        xr4Var2.i = null;
        this.Z = xr4Var2;
        return xr4Var2;
    }

    public final bs4 k() {
        as4 as4Var = this.L;
        if (as4Var == null) {
            return null;
        }
        return (bs4) as4Var.a;
    }

    public final bt4 l() {
        if (this.L != null) {
            return this.M;
        }
        dl4.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // e76
    public final g76 m() {
        return this.e0;
    }

    public final Context n() {
        as4 as4Var = this.L;
        if (as4Var == null) {
            return null;
        }
        return as4Var.b;
    }

    public final int o() {
        v66 v66Var = this.d0;
        return (v66Var == v66.b || this.N == null) ? v66Var.ordinal() : Math.min(v66Var.ordinal(), this.N.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        bs4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            dl4.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.V = true;
    }

    public final bt4 p() {
        bt4 bt4Var = this.K;
        if (bt4Var != null) {
            return bt4Var;
        }
        dl4.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new g76(this);
        this.h0 = new dy(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        vr4 vr4Var = this.j0;
        if (arrayList.contains(vr4Var)) {
            return;
        }
        if (this.a >= 0) {
            vr4Var.a();
        } else {
            arrayList.add(vr4Var);
        }
    }

    public final void s() {
        r();
        this.c0 = this.e;
        this.e = UUID.randomUUID().toString();
        this.w = false;
        this.x = false;
        this.E = false;
        this.F = false;
        this.H = false;
        this.J = 0;
        this.K = null;
        this.M = new ct4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L == null) {
            dl4.g(this, " not attached to Activity", "Fragment ");
            return;
        }
        bt4 p = p();
        if (p.C != null) {
            String str = this.e;
            xs4 xs4Var = new xs4();
            xs4Var.a = str;
            xs4Var.b = i;
            p.F.addLast(xs4Var);
            p.C.a(intent);
            return;
        }
        as4 as4Var = p.w;
        as4Var.getClass();
        intent.getClass();
        if (i == -1) {
            as4Var.b.startActivity(intent, null);
        } else {
            jnb.g("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public final boolean t() {
        return this.L != null && this.w;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.e);
        if (this.O != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.O));
        }
        if (this.Q != null) {
            sb.append(" tag=");
            sb.append(this.Q);
        }
        sb.append(")");
        return sb.toString();
    }

    public final boolean u() {
        if (this.R) {
            return true;
        }
        if (this.K != null) {
            yr4 yr4Var = this.N;
            if (yr4Var == null ? false : yr4Var.u()) {
                return true;
            }
        }
        return false;
    }

    public final boolean v() {
        return this.J > 0;
    }

    public void w() {
        this.V = true;
    }

    public void x(int i, int i2, Intent intent) {
        if (bt4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.V = true;
        as4 as4Var = this.L;
        if ((as4Var == null ? null : as4Var.a) != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        ct4 ct4Var = this.M;
        if (ct4Var.v >= 1) {
            return;
        }
        ct4Var.H = false;
        ct4Var.I = false;
        ct4Var.O.g = false;
        ct4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
