// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class y66 {
    protected final c76 mLifecycleFragment;

    public y66(c76 c76Var) {
        this.mLifecycleFragment = c76Var;
    }

    public static c76 getFragment(x66 x66Var) {
        vfd vfdVar;
        wyd wydVar;
        Activity activity = x66Var.a;
        if (!(activity instanceof bs4)) {
            WeakHashMap weakHashMap = vfd.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (vfdVar = (vfd) weakReference.get()) != null) {
                return vfdVar;
            }
            try {
                vfd vfdVar2 = (vfd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (vfdVar2 == null || vfdVar2.isRemoving()) {
                    vfdVar2 = new vfd();
                    activity.getFragmentManager().beginTransaction().add(vfdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(vfdVar2));
                return vfdVar2;
            } catch (ClassCastException e) {
                xt3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        bs4 bs4Var = (bs4) activity;
        WeakHashMap weakHashMap2 = wyd.m0;
        ct4 u = bs4Var.u();
        WeakHashMap weakHashMap3 = wyd.m0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(bs4Var);
        if (weakReference2 != null && (wydVar = (wyd) weakReference2.get()) != null) {
            return wydVar;
        }
        try {
            wyd wydVar2 = (wyd) u.D("SLifecycleFragmentImpl");
            if (wydVar2 == null || wydVar2.x) {
                wydVar2 = new wyd();
                he0 he0Var = new he0(u);
                he0Var.f(0, wydVar2, "SLifecycleFragmentImpl");
                he0Var.e(true, true);
            }
            weakHashMap3.put(bs4Var, new WeakReference(wydVar2));
            return wydVar2;
        } catch (ClassCastException e2) {
            xt3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        u2f.h(e);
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

    public static c76 getFragment(Activity activity) {
        return getFragment(new x66(activity));
    }

    public static c76 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
