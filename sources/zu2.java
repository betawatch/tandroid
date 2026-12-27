// default package

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class zu2 extends yu2 implements ome, pq5, raa {
    public final CopyOnWriteArrayList H;
    public final CopyOnWriteArrayList I;
    public final CopyOnWriteArrayList J;
    public final CopyOnWriteArrayList K;
    public boolean L;
    public boolean M;
    public final h13 b;
    public final s63 c;
    public final fg6 d;
    public final rz e;
    public nme f;
    public saa h;
    public d78 n;
    public final xu2 r;
    public final rz s;
    public final AtomicInteger w;
    public final tu2 x;
    public final CopyOnWriteArrayList y;

    public zu2() {
        h13 h13Var = new h13();
        this.b = h13Var;
        this.c = new s63(new wc2(this, (byte) 13));
        fg6 fg6Var = new fg6(this);
        this.d = fg6Var;
        rz rzVar = new rz(this);
        this.e = rzVar;
        this.n = null;
        xu2 xu2Var = new xu2(this);
        this.r = xu2Var;
        byte b = 0;
        this.s = new rz(xu2Var, new qu2(this, b));
        this.w = new AtomicInteger();
        this.x = new tu2(this);
        this.y = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = new CopyOnWriteArrayList();
        this.J = new CopyOnWriteArrayList();
        this.K = new CopyOnWriteArrayList();
        this.L = false;
        this.M = false;
        fg6Var.a(new uu2(this, b));
        fg6Var.a(new uu2(this, (byte) 1));
        fg6Var.a(new uu2(this, (byte) 2));
        rzVar.f();
        jnf.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            uu2 uu2Var = new uu2();
            uu2Var.b = this;
            fg6Var.a(uu2Var);
        }
        ((nq) rzVar.d).f("android:support:activity-result", new ru2(this, b));
        su2 su2Var = new su2(this, b);
        if (((zu2) h13Var.c) != null) {
            su2Var.a();
        }
        ((CopyOnWriteArraySet) h13Var.b).add(su2Var);
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // pq5
    public final lme c() {
        saa saaVar = this.h;
        if (saaVar == null) {
            saaVar = new saa(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.h = saaVar;
        }
        return saaVar;
    }

    @Override // pq5
    public final vw7 d() {
        vw7 vw7Var = new vw7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) vw7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(kme.e, getApplication());
        }
        linkedHashMap.put(jnf.a, this);
        linkedHashMap.put(jnf.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(jnf.c, getIntent().getExtras());
        }
        return vw7Var;
    }

    @Override // ome
    public final nme f() {
        if (getApplication() == null) {
            ujd.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        nme nmeVar = this.f;
        if (nmeVar != null) {
            return nmeVar;
        }
        wu2 wu2Var = (wu2) getLastNonConfigurationInstance();
        if (wu2Var != null) {
            this.f = wu2Var.a;
        }
        nme nmeVar2 = this.f;
        if (nmeVar2 != null) {
            return nmeVar2;
        }
        nme nmeVar3 = new nme();
        this.f = nmeVar3;
        return nmeVar3;
    }

    @Override // raa
    public final nq g() {
        return (nq) this.e.d;
    }

    @Override // dg6
    public final fg6 m() {
        return this.d;
    }

    public final void o(fy2 fy2Var) {
        this.y.add(fy2Var);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.x.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        p().a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ((fy2) it.next()).accept(configuration);
        }
    }

    @Override // yu2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        h13 h13Var = this.b;
        h13Var.getClass();
        h13Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) h13Var.b).iterator();
        while (it.hasNext()) {
            ((su2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = ds9.b;
        bs9.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((ty4) it.next()).a.k();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                if (((ty4) it.next()).a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.L = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.L = false;
            Iterator it = this.J.iterator();
            while (it.hasNext()) {
                fy2 fy2Var = (fy2) it.next();
                configuration.getClass();
                fy2Var.accept(new ew7(z));
            }
        } catch (Throwable th) {
            this.L = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            ((fy2) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((ty4) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.M = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.M = false;
            Iterator it = this.K.iterator();
            while (it.hasNext()) {
                fy2 fy2Var = (fy2) it.next();
                configuration.getClass();
                fy2Var.accept(new mt8(z));
            }
        } catch (Throwable th) {
            this.M = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((ty4) it.next()).a.t();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.x.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        wu2 wu2Var;
        nme nmeVar = this.f;
        if (nmeVar == null && (wu2Var = (wu2) getLastNonConfigurationInstance()) != null) {
            nmeVar = wu2Var.a;
        }
        if (nmeVar == null) {
            return null;
        }
        wu2 wu2Var2 = new wu2();
        wu2Var2.a = nmeVar;
        return wu2Var2;
    }

    @Override // yu2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        fg6 fg6Var = this.d;
        if (fg6Var != null) {
            fg6Var.d("setCurrentState");
            fg6Var.f(uf6.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((fy2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final d78 p() {
        if (this.n == null) {
            this.n = new d78(new o1(this, (byte) 20));
            this.d.a(new uu2(this, (byte) 3));
        }
        return this.n;
    }

    public final void q() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final y9 r(u9 u9Var, w9 w9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        tu2 tu2Var = this.x;
        HashMap hashMap = tu2Var.c;
        fg6 fg6Var = this.d;
        if (fg6Var.b.compareTo(uf6.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            uf6 uf6Var = fg6Var.b;
            sb.append(" is attempting to register while current state is ");
            sb.append(uf6Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        tu2Var.d(str);
        aa aaVar = (aa) hashMap.get(str);
        if (aaVar == null) {
            aaVar = new aa(fg6Var);
        }
        x9 x9Var = new x9(tu2Var, str, u9Var, w9Var);
        aaVar.a.a(x9Var);
        aaVar.b.add(x9Var);
        hashMap.put(str, aaVar);
        return new y9(tu2Var, str, w9Var, (byte) 0);
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (i8h.b()) {
                i8h.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            rz rzVar = this.s;
            synchronized (rzVar.c) {
                rzVar.b = true;
                ArrayList arrayList = (ArrayList) rzVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((t05) obj).invoke();
                }
                ((ArrayList) rzVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        q();
        this.r.a(getWindow().getDecorView());
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        q();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.L) {
            return;
        }
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            ((fy2) it.next()).accept(new ew7(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.M) {
            return;
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((fy2) it.next()).accept(new mt8(z));
        }
    }
}
