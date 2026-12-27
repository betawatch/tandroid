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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class xx4 implements ComponentCallbacks, View.OnCreateContextMenuListener, dg6, ome, pq5, raa {
    public static final Object n0 = new Object();
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public az4 N;
    public zx4 O;
    public xx4 Q;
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
    public wx4 c0;
    public Bundle d;
    public boolean d0;
    public boolean e0;
    public Bundle f;
    public String f0;
    public uf6 g0;
    public xx4 h;
    public fg6 h0;
    public final xw7 i0;
    public saa j0;
    public rz k0;
    public final ArrayList l0;
    public final ux4 m0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public bz4 P = new bz4();
    public final boolean X = true;
    public boolean b0 = true;

    public xx4() {
        new t04(this, (byte) 8);
        this.g0 = uf6.e;
        this.i0 = new xw7();
        this.l0 = new ArrayList();
        this.m0 = new ux4(this);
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
        zx4 zx4Var = this.O;
        if (zx4Var == null) {
            ujd.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        ay4 ay4Var = zx4Var.e;
        LayoutInflater cloneInContext = ay4Var.getLayoutInflater().cloneInContext(ay4Var);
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
        zq4.e(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.P.X(bundle);
        bz4 bz4Var = this.P;
        bz4Var.H = false;
        bz4Var.I = false;
        bz4Var.O.g = false;
        bz4Var.u(1);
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
        az4 az4Var = this.N;
        if (az4Var != null) {
            if (az4Var == null ? false : az4Var.P()) {
                ujd.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // pq5
    public final lme c() {
        Application application = null;
        if (this.N == null) {
            ujd.b("Can't access ViewModels from detached fragment");
            return null;
        }
        saa saaVar = this.j0;
        if (saaVar != null) {
            return saaVar;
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
        if (application == null && az4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        saa saaVar2 = new saa(application, this, this.f);
        this.j0 = saaVar2;
        return saaVar2;
    }

    @Override // pq5
    public final vw7 d() {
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
        if (application == null && az4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        vw7 vw7Var = new vw7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) vw7Var.a;
        if (application != null) {
            linkedHashMap.put(kme.e, application);
        }
        linkedHashMap.put(jnf.a, this);
        linkedHashMap.put(jnf.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(jnf.c, bundle);
        }
        return vw7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // ome
    public final nme f() {
        if (this.N == null) {
            ujd.b("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            ujd.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.N.O.d;
        nme nmeVar = (nme) hashMap.get(this.e);
        if (nmeVar != null) {
            return nmeVar;
        }
        nme nmeVar2 = new nme();
        hashMap.put(this.e, nmeVar2);
        return nmeVar2;
    }

    @Override // raa
    public final nq g() {
        return (nq) this.k0.d;
    }

    public vtg h() {
        return new yl3(this);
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
        xx4 xx4Var = this.h;
        if (xx4Var == null) {
            az4 az4Var = this.N;
            xx4Var = (az4Var == null || (str2 = this.n) == null) ? null : az4Var.c.p(str2);
        }
        if (xx4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(xx4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        wx4 wx4Var = this.c0;
        printWriter.println(wx4Var == null ? false : wx4Var.a);
        wx4 wx4Var2 = this.c0;
        if ((wx4Var2 == null ? 0 : wx4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            wx4 wx4Var3 = this.c0;
            printWriter.println(wx4Var3 == null ? 0 : wx4Var3.b);
        }
        wx4 wx4Var4 = this.c0;
        if ((wx4Var4 == null ? 0 : wx4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            wx4 wx4Var5 = this.c0;
            printWriter.println(wx4Var5 == null ? 0 : wx4Var5.c);
        }
        wx4 wx4Var6 = this.c0;
        if ((wx4Var6 == null ? 0 : wx4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            wx4 wx4Var7 = this.c0;
            printWriter.println(wx4Var7 == null ? 0 : wx4Var7.d);
        }
        wx4 wx4Var8 = this.c0;
        if ((wx4Var8 == null ? 0 : wx4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            wx4 wx4Var9 = this.c0;
            printWriter.println(wx4Var9 != null ? wx4Var9.e : 0);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z);
        }
        if (n() != null) {
            new ts4(this, f()).R(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.P + ":");
        this.P.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final wx4 j() {
        wx4 wx4Var = this.c0;
        if (wx4Var != null) {
            return wx4Var;
        }
        wx4 wx4Var2 = new wx4();
        Object obj = n0;
        wx4Var2.f = obj;
        wx4Var2.g = obj;
        wx4Var2.h = obj;
        wx4Var2.i = null;
        this.c0 = wx4Var2;
        return wx4Var2;
    }

    public final ay4 k() {
        zx4 zx4Var = this.O;
        if (zx4Var == null) {
            return null;
        }
        return (ay4) zx4Var.a;
    }

    public final az4 l() {
        if (this.O != null) {
            return this.P;
        }
        zq4.e(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // dg6
    public final fg6 m() {
        return this.h0;
    }

    public final Context n() {
        zx4 zx4Var = this.O;
        if (zx4Var == null) {
            return null;
        }
        return zx4Var.b;
    }

    public final int o() {
        uf6 uf6Var = this.g0;
        return (uf6Var == uf6.b || this.Q == null) ? uf6Var.ordinal() : Math.min(uf6Var.ordinal(), this.Q.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        ay4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            zq4.e(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.Y = true;
    }

    public final az4 p() {
        az4 az4Var = this.N;
        if (az4Var != null) {
            return az4Var;
        }
        zq4.e(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.h0 = new fg6(this);
        this.k0 = new rz(this);
        this.j0 = null;
        ArrayList arrayList = this.l0;
        ux4 ux4Var = this.m0;
        if (arrayList.contains(ux4Var)) {
            return;
        }
        if (this.a >= 0) {
            ux4Var.a();
        } else {
            arrayList.add(ux4Var);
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
        this.P = new bz4();
        this.O = null;
        this.R = 0;
        this.S = 0;
        this.T = null;
        this.U = false;
        this.V = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.O == null) {
            zq4.e(this, " not attached to Activity", "Fragment ");
            return;
        }
        az4 p = p();
        if (p.C != null) {
            String str = this.e;
            wy4 wy4Var = new wy4();
            wy4Var.a = str;
            wy4Var.b = i;
            p.F.addLast(wy4Var);
            p.C.a(intent);
            return;
        }
        zx4 zx4Var = p.w;
        zx4Var.getClass();
        intent.getClass();
        if (i == -1) {
            zx4Var.b.startActivity(intent, null);
        } else {
            ujd.b("Starting activity with a requestCode requires a FragmentActivity host");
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
            xx4 xx4Var = this.Q;
            if (xx4Var == null ? false : xx4Var.u()) {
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
        if (az4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.Y = true;
        zx4 zx4Var = this.O;
        if ((zx4Var == null ? null : zx4Var.a) != null) {
            this.Y = true;
        }
    }

    public void z(Bundle bundle) {
        this.Y = true;
        L();
        bz4 bz4Var = this.P;
        if (bz4Var.v >= 1) {
            return;
        }
        bz4Var.H = false;
        bz4Var.I = false;
        bz4Var.O.g = false;
        bz4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
