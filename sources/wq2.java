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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class wq2 extends vq2 implements sqf, di5, xx9 {
    public final CopyOnWriteArrayList H;
    public final CopyOnWriteArrayList I;
    public final CopyOnWriteArrayList J;
    public final CopyOnWriteArrayList K;
    public boolean L;
    public boolean M;
    public final ax2 b;
    public final c27 c;
    public final y66 d;
    public final yy e;
    public rqf f;
    public yx9 h;
    public tx7 n;
    public final uq2 r;
    public final yy s;
    public final AtomicInteger w;
    public final qq2 x;
    public final CopyOnWriteArrayList y;

    public wq2() {
        ax2 ax2Var = new ax2();
        this.b = ax2Var;
        this.c = new c27(new p92(this, (byte) 13));
        y66 y66Var = new y66(this);
        this.d = y66Var;
        yy yyVar = new yy(this);
        this.e = yyVar;
        this.n = null;
        uq2 uq2Var = new uq2(this);
        this.r = uq2Var;
        byte b = 0;
        this.s = new yy(uq2Var, new nq2(this, b));
        this.w = new AtomicInteger();
        this.x = new qq2(this);
        this.y = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = new CopyOnWriteArrayList();
        this.J = new CopyOnWriteArrayList();
        this.K = new CopyOnWriteArrayList();
        this.L = false;
        this.M = false;
        y66Var.a(new rq2(this, b));
        y66Var.a(new rq2(this, (byte) 1));
        y66Var.a(new rq2(this, (byte) 2));
        yyVar.f();
        pqg.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            rq2 rq2Var = new rq2();
            rq2Var.b = this;
            y66Var.a(rq2Var);
        }
        ((cq) yyVar.d).f("android:support:activity-result", new oq2(this, b));
        pq2 pq2Var = new pq2(this, b);
        if (((wq2) ax2Var.c) != null) {
            pq2Var.a();
        }
        ((CopyOnWriteArraySet) ax2Var.b).add(pq2Var);
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // di5
    public final oqf c() {
        yx9 yx9Var = this.h;
        if (yx9Var == null) {
            yx9Var = new yx9(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
            this.h = yx9Var;
        }
        return yx9Var;
    }

    @Override // di5
    public final fn7 d() {
        fn7 fn7Var = new fn7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) fn7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(nqf.e, getApplication());
        }
        linkedHashMap.put(pqg.a, this);
        linkedHashMap.put(pqg.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(pqg.c, getIntent().getExtras());
        }
        return fn7Var;
    }

    @Override // sqf
    public final rqf f() {
        if (getApplication() == null) {
            une.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        rqf rqfVar = this.f;
        if (rqfVar != null) {
            return rqfVar;
        }
        tq2 tq2Var = (tq2) getLastNonConfigurationInstance();
        if (tq2Var != null) {
            this.f = tq2Var.a;
        }
        rqf rqfVar2 = this.f;
        if (rqfVar2 != null) {
            return rqfVar2;
        }
        rqf rqfVar3 = new rqf();
        this.f = rqfVar3;
        return rqfVar3;
    }

    @Override // xx9
    public final cq g() {
        return (cq) this.e.d;
    }

    @Override // w66
    public final y66 m() {
        return this.d;
    }

    public final void o(au2 au2Var) {
        this.y.add(au2Var);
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
            ((au2) it.next()).accept(configuration);
        }
    }

    @Override // vq2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        ax2 ax2Var = this.b;
        ax2Var.getClass();
        ax2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) ax2Var.b).iterator();
        while (it.hasNext()) {
            ((pq2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = eg9.b;
        cg9.b(this);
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
            ((hs4) it.next()).a.k();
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
                if (((hs4) it.next()).a.p()) {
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
                au2 au2Var = (au2) it.next();
                configuration.getClass();
                au2Var.accept(new nm7(z));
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
            ((au2) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((hs4) it.next()).a.q();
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
                au2 au2Var = (au2) it.next();
                configuration.getClass();
                au2Var.accept(new aj8(z));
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
            ((hs4) it.next()).a.t();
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
        tq2 tq2Var;
        rqf rqfVar = this.f;
        if (rqfVar == null && (tq2Var = (tq2) getLastNonConfigurationInstance()) != null) {
            rqfVar = tq2Var.a;
        }
        if (rqfVar == null) {
            return null;
        }
        tq2 tq2Var2 = new tq2();
        tq2Var2.a = rqfVar;
        return tq2Var2;
    }

    @Override // vq2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        y66 y66Var = this.d;
        if (y66Var != null) {
            y66Var.d("setCurrentState");
            y66Var.f(n66.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((au2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final tx7 p() {
        if (this.n == null) {
            this.n = new tx7(new o1(this, (byte) 22));
            this.d.a(new rq2(this, (byte) 3));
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
        qq2 qq2Var = this.x;
        HashMap hashMap = qq2Var.c;
        y66 y66Var = this.d;
        if (y66Var.b.compareTo(n66.d) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            n66 n66Var = y66Var.b;
            sb.append(" is attempting to register while current state is ");
            sb.append(n66Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString());
        }
        qq2Var.d(str);
        aa aaVar = (aa) hashMap.get(str);
        if (aaVar == null) {
            aaVar = new aa(y66Var);
        }
        x9 x9Var = new x9(qq2Var, str, u9Var, w9Var);
        aaVar.a.a(x9Var);
        aaVar.b.add(x9Var);
        hashMap.put(str, aaVar);
        return new y9(qq2Var, str, w9Var, (byte) 0);
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (pdi.b()) {
                pdi.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            yy yyVar = this.s;
            synchronized (yyVar.c) {
                yyVar.b = true;
                ArrayList arrayList = (ArrayList) yyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((fu4) obj).invoke();
                }
                ((ArrayList) yyVar.d).clear();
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
            ((au2) it.next()).accept(new nm7(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.M) {
            return;
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((au2) it.next()).accept(new aj8(z));
        }
    }
}
