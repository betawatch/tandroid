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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class zr4 implements ComponentCallbacks, View.OnCreateContextMenuListener, f76, unc, ji5, fz9 {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public ct4 K;
    public bs4 L;
    public zr4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public yr4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public w66 d0;
    public h76 e0;
    public Bundle f;
    public final sn7 f0;
    public gz9 g0;
    public zr4 h;
    public dy h0;
    public final ArrayList i0;
    public final wr4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public dt4 M = new dt4();
    public final boolean U = true;
    public boolean Y = true;

    public zr4() {
        new fw3(this, (byte) 8);
        this.d0 = w66.e;
        this.f0 = new sn7();
        this.i0 = new ArrayList();
        this.j0 = new wr4(this);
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
        bs4 bs4Var = this.L;
        if (bs4Var == null) {
            knb.g("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        cs4 cs4Var = bs4Var.e;
        LayoutInflater cloneInContext = cs4Var.getLayoutInflater().cloneInContext(cs4Var);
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
        el4.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.M.X(bundle);
        dt4 dt4Var = this.M;
        dt4Var.H = false;
        dt4Var.I = false;
        dt4Var.O.g = false;
        dt4Var.u(1);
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
        ct4 ct4Var = this.K;
        if (ct4Var != null) {
            if (ct4Var == null ? false : ct4Var.P()) {
                knb.g("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // ji5
    public final snc c() {
        Application application = null;
        if (this.K == null) {
            knb.g("Can't access ViewModels from detached fragment");
            return null;
        }
        gz9 gz9Var = this.g0;
        if (gz9Var != null) {
            return gz9Var;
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
        if (application == null && ct4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        gz9 gz9Var2 = new gz9(application, this, this.f);
        this.g0 = gz9Var2;
        return gz9Var2;
    }

    @Override // ji5
    public final qn7 d() {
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
        if (application == null && ct4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        qn7 qn7Var = new qn7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) qn7Var.a;
        if (application != null) {
            linkedHashMap.put(rnc.I, application);
        }
        linkedHashMap.put(fod.a, this);
        linkedHashMap.put(fod.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(fod.c, bundle);
        }
        return qn7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // unc
    public final tnc f() {
        if (this.K == null) {
            knb.g("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            knb.g("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.K.O.d;
        tnc tncVar = (tnc) hashMap.get(this.e);
        if (tncVar != null) {
            return tncVar;
        }
        tnc tncVar2 = new tnc();
        hashMap.put(this.e, tncVar2);
        return tncVar2;
    }

    @Override // fz9
    public final ap g() {
        return (ap) this.h0.d;
    }

    public bue h() {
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
        zr4 zr4Var = this.h;
        if (zr4Var == null) {
            ct4 ct4Var = this.K;
            zr4Var = (ct4Var == null || (str2 = this.n) == null) ? null : ct4Var.c.m(str2);
        }
        if (zr4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(zr4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        yr4 yr4Var = this.Z;
        printWriter.println(yr4Var == null ? false : yr4Var.a);
        yr4 yr4Var2 = this.Z;
        if ((yr4Var2 == null ? 0 : yr4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            yr4 yr4Var3 = this.Z;
            printWriter.println(yr4Var3 == null ? 0 : yr4Var3.b);
        }
        yr4 yr4Var4 = this.Z;
        if ((yr4Var4 == null ? 0 : yr4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            yr4 yr4Var5 = this.Z;
            printWriter.println(yr4Var5 == null ? 0 : yr4Var5.c);
        }
        yr4 yr4Var6 = this.Z;
        if ((yr4Var6 == null ? 0 : yr4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            yr4 yr4Var7 = this.Z;
            printWriter.println(yr4Var7 == null ? 0 : yr4Var7.d);
        }
        yr4 yr4Var8 = this.Z;
        if ((yr4Var8 == null ? 0 : yr4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            yr4 yr4Var9 = this.Z;
            printWriter.println(yr4Var9 != null ? yr4Var9.e : 0);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new em4(this, f()).j(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final yr4 j() {
        yr4 yr4Var = this.Z;
        if (yr4Var != null) {
            return yr4Var;
        }
        yr4 yr4Var2 = new yr4();
        Object obj = k0;
        yr4Var2.f = obj;
        yr4Var2.g = obj;
        yr4Var2.h = obj;
        yr4Var2.i = null;
        this.Z = yr4Var2;
        return yr4Var2;
    }

    public final cs4 k() {
        bs4 bs4Var = this.L;
        if (bs4Var == null) {
            return null;
        }
        return (cs4) bs4Var.a;
    }

    public final ct4 l() {
        if (this.L != null) {
            return this.M;
        }
        el4.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // f76
    public final h76 m() {
        return this.e0;
    }

    public final Context n() {
        bs4 bs4Var = this.L;
        if (bs4Var == null) {
            return null;
        }
        return bs4Var.b;
    }

    public final int o() {
        w66 w66Var = this.d0;
        return (w66Var == w66.b || this.N == null) ? w66Var.ordinal() : Math.min(w66Var.ordinal(), this.N.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        cs4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            el4.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.V = true;
    }

    public final ct4 p() {
        ct4 ct4Var = this.K;
        if (ct4Var != null) {
            return ct4Var;
        }
        el4.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new h76(this);
        this.h0 = new dy(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        wr4 wr4Var = this.j0;
        if (arrayList.contains(wr4Var)) {
            return;
        }
        if (this.a >= 0) {
            wr4Var.a();
        } else {
            arrayList.add(wr4Var);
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
        this.M = new dt4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L == null) {
            el4.g(this, " not attached to Activity", "Fragment ");
            return;
        }
        ct4 p = p();
        if (p.C != null) {
            String str = this.e;
            ys4 ys4Var = new ys4();
            ys4Var.a = str;
            ys4Var.b = i;
            p.F.addLast(ys4Var);
            p.C.a(intent);
            return;
        }
        bs4 bs4Var = p.w;
        bs4Var.getClass();
        intent.getClass();
        if (i == -1) {
            bs4Var.b.startActivity(intent, null);
        } else {
            knb.g("Starting activity with a requestCode requires a FragmentActivity host");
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
            zr4 zr4Var = this.N;
            if (zr4Var == null ? false : zr4Var.u()) {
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
        if (ct4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.V = true;
        bs4 bs4Var = this.L;
        if ((bs4Var == null ? null : bs4Var.a) != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        dt4 dt4Var = this.M;
        if (dt4Var.v >= 1) {
            return;
        }
        dt4Var.H = false;
        dt4Var.I = false;
        dt4Var.O.g = false;
        dt4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
