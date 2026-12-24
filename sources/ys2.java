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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class ys2 extends xs2 implements mvc, ml5, p4a {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final gz2 b;
    public final ue3 c;
    public final oa6 d;
    public final oy e;
    public lvc f;
    public q4a h;
    public t18 n;
    public final ws2 r;
    public final oy s;
    public final AtomicInteger w;
    public final ss2 x;
    public final CopyOnWriteArrayList y;

    public ys2() {
        gz2 gz2Var = new gz2();
        this.b = gz2Var;
        this.c = new ue3(new pe2(this, (byte) 11));
        oa6 oa6Var = new oa6(this);
        this.d = oa6Var;
        oy oyVar = new oy(this);
        this.e = oyVar;
        this.n = null;
        ws2 ws2Var = new ws2(this);
        this.r = ws2Var;
        byte b = 0;
        this.s = new oy(ws2Var, new ps2(this, b));
        this.w = new AtomicInteger();
        this.x = new ss2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        oa6Var.a(new ts2(this, b));
        oa6Var.a(new ts2(this, (byte) 1));
        oa6Var.a(new ts2(this, (byte) 2));
        oyVar.f();
        yvd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            ts2 ts2Var = new ts2();
            ts2Var.b = this;
            oa6Var.a(ts2Var);
        }
        ((op) oyVar.d).f("android:support:activity-result", new qs2(this, b));
        rs2 rs2Var = new rs2(this, b);
        if (((ys2) gz2Var.c) != null) {
            rs2Var.a();
        }
        ((CopyOnWriteArraySet) gz2Var.b).add(rs2Var);
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // ml5
    public final kvc c() {
        q4a q4aVar = this.h;
        if (q4aVar == null) {
            q4aVar = new q4a(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.h = q4aVar;
        }
        return q4aVar;
    }

    @Override // ml5
    public final fr7 d() {
        fr7 fr7Var = new fr7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) fr7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(jvc.I, getApplication());
        }
        linkedHashMap.put(yvd.a, this);
        linkedHashMap.put(yvd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(yvd.c, getIntent().getExtras());
        }
        return fr7Var;
    }

    @Override // mvc
    public final lvc f() {
        if (getApplication() == null) {
            cub.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        lvc lvcVar = this.f;
        if (lvcVar != null) {
            return lvcVar;
        }
        vs2 vs2Var = (vs2) getLastNonConfigurationInstance();
        if (vs2Var != null) {
            this.f = vs2Var.a;
        }
        lvc lvcVar2 = this.f;
        if (lvcVar2 != null) {
            return lvcVar2;
        }
        lvc lvcVar3 = new lvc();
        this.f = lvcVar3;
        return lvcVar3;
    }

    @Override // p4a
    public final op g() {
        return (op) this.e.d;
    }

    @Override // ma6
    public final oa6 m() {
        return this.d;
    }

    public final void o(dw2 dw2Var) {
        this.y.add(dw2Var);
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
            ((dw2) it.next()).accept(configuration);
        }
    }

    @Override // xs2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        gz2 gz2Var = this.b;
        gz2Var.getClass();
        gz2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) gz2Var.b).iterator();
        while (it.hasNext()) {
            ((rs2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = pm9.b;
        nm9.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.c.d).iterator();
        while (it.hasNext()) {
            ((au4) it.next()).a.k();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.c.d).iterator();
            while (it.hasNext()) {
                if (((au4) it.next()).a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.I = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.I = false;
            Iterator it = this.G.iterator();
            while (it.hasNext()) {
                dw2 dw2Var = (dw2) it.next();
                configuration.getClass();
                dw2Var.accept(new sq7(z));
            }
        } catch (Throwable th) {
            this.I = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            ((dw2) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.d).iterator();
        while (it.hasNext()) {
            ((au4) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.J = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.J = false;
            Iterator it = this.H.iterator();
            while (it.hasNext()) {
                dw2 dw2Var = (dw2) it.next();
                configuration.getClass();
                dw2Var.accept(new eo8(z));
            }
        } catch (Throwable th) {
            this.J = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.c.d).iterator();
        while (it.hasNext()) {
            ((au4) it.next()).a.t();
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
        vs2 vs2Var;
        lvc lvcVar = this.f;
        if (lvcVar == null && (vs2Var = (vs2) getLastNonConfigurationInstance()) != null) {
            lvcVar = vs2Var.a;
        }
        if (lvcVar == null) {
            return null;
        }
        vs2 vs2Var2 = new vs2();
        vs2Var2.a = lvcVar;
        return vs2Var2;
    }

    @Override // xs2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        oa6 oa6Var = this.d;
        if (oa6Var != null) {
            oa6Var.d("setCurrentState");
            oa6Var.f(da6.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((dw2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final t18 p() {
        if (this.n == null) {
            this.n = new t18(new p1(this, (byte) 20));
            this.d.a(new ts2(this, (byte) 3));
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

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (cgf.b()) {
                cgf.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            oy oyVar = this.s;
            synchronized (oyVar.c) {
                oyVar.b = true;
                ArrayList arrayList = (ArrayList) oyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((yv4) obj).invoke();
                }
                ((ArrayList) oyVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final y9 s(u9 u9Var, w9 w9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        ss2 ss2Var = this.x;
        HashMap hashMap = ss2Var.c;
        oa6 oa6Var = this.d;
        if (oa6Var.b.compareTo(da6.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            da6 da6Var = oa6Var.b;
            sb.append(" is attempting to register while current state is ");
            sb.append(da6Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        ss2Var.d(str);
        aa aaVar = (aa) hashMap.get(str);
        if (aaVar == null) {
            aaVar = new aa(oa6Var);
        }
        x9 x9Var = new x9(ss2Var, str, u9Var, w9Var);
        aaVar.a.a(x9Var);
        aaVar.b.add(x9Var);
        hashMap.put(str, aaVar);
        return new y9(ss2Var, str, w9Var, (byte) 0);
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
        if (this.I) {
            return;
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((dw2) it.next()).accept(new sq7(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((dw2) it.next()).accept(new eo8(z));
        }
    }
}
