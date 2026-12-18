// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ye6 {
    protected final cf6 mLifecycleFragment;

    public ye6(cf6 cf6Var) {
        this.mLifecycleFragment = cf6Var;
    }

    public static cf6 getFragment(xe6 xe6Var) {
        wud wudVar;
        nde ndeVar;
        Activity activity = xe6Var.a;
        if (!(activity instanceof dx4)) {
            WeakHashMap weakHashMap = wud.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (wudVar = (wud) weakReference.get()) != null) {
                return wudVar;
            }
            try {
                wud wudVar2 = (wud) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (wudVar2 == null || wudVar2.isRemoving()) {
                    wudVar2 = new wud();
                    activity.getFragmentManager().beginTransaction().add(wudVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(wudVar2));
                return wudVar2;
            } catch (ClassCastException e) {
                au3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        dx4 dx4Var = (dx4) activity;
        WeakHashMap weakHashMap2 = nde.p0;
        ey4 s = dx4Var.s();
        WeakHashMap weakHashMap3 = nde.p0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(dx4Var);
        if (weakReference2 != null && (ndeVar = (nde) weakReference2.get()) != null) {
            return ndeVar;
        }
        try {
            nde ndeVar2 = (nde) s.D("SLifecycleFragmentImpl");
            if (ndeVar2 == null || ndeVar2.x) {
                ndeVar2 = new nde();
                ef0 ef0Var = new ef0(s);
                ef0Var.f(0, ndeVar2, "SLifecycleFragmentImpl");
                ef0Var.e(true, true);
            }
            weakHashMap3.put(dx4Var, new WeakReference(ndeVar2));
            return ndeVar2;
        } catch (ClassCastException e2) {
            au3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        mif.h(e);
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

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public static cf6 getFragment(Activity activity) {
        return getFragment(new xe6(activity));
    }

    public static cf6 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }
}
