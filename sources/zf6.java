// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class zf6 {
    protected final dg6 mLifecycleFragment;

    public zf6(dg6 dg6Var) {
        this.mLifecycleFragment = dg6Var;
    }

    public static dg6 getFragment(yf6 yf6Var) {
        qgf qgfVar;
        kzf kzfVar;
        Activity activity = yf6Var.a;
        if (!(activity instanceof by4)) {
            WeakHashMap weakHashMap = qgf.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (qgfVar = (qgf) weakReference.get()) != null) {
                return qgfVar;
            }
            try {
                qgf qgfVar2 = (qgf) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (qgfVar2 == null || qgfVar2.isRemoving()) {
                    qgfVar2 = new qgf();
                    activity.getFragmentManager().beginTransaction().add(qgfVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(qgfVar2));
                return qgfVar2;
            } catch (ClassCastException e) {
                bv3.e("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        by4 by4Var = (by4) activity;
        WeakHashMap weakHashMap2 = kzf.p0;
        cz4 t = by4Var.t();
        WeakHashMap weakHashMap3 = kzf.p0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(by4Var);
        if (weakReference2 != null && (kzfVar = (kzf) weakReference2.get()) != null) {
            return kzfVar;
        }
        try {
            kzf kzfVar2 = (kzf) t.D("SLifecycleFragmentImpl");
            if (kzfVar2 == null || kzfVar2.x) {
                kzfVar2 = new kzf();
                cg0 cg0Var = new cg0(t);
                cg0Var.f(0, kzfVar2, "SLifecycleFragmentImpl");
                cg0Var.e(true, true);
            }
            weakHashMap3.put(by4Var, new WeakReference(kzfVar2));
            return kzfVar2;
        } catch (ClassCastException e2) {
            bv3.e("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        g4h.h(e);
        return e;
    }

    public abstract void onStop();

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public static dg6 getFragment(Activity activity) {
        return getFragment(new yf6(activity));
    }

    public static dg6 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
