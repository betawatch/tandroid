// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class z66 {
    protected final d76 mLifecycleFragment;

    public z66(d76 d76Var) {
        this.mLifecycleFragment = d76Var;
    }

    public static d76 getFragment(y66 y66Var) {
        wfd wfdVar;
        xyd xydVar;
        Activity activity = y66Var.a;
        if (!(activity instanceof cs4)) {
            WeakHashMap weakHashMap = wfd.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (wfdVar = (wfd) weakReference.get()) != null) {
                return wfdVar;
            }
            try {
                wfd wfdVar2 = (wfd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (wfdVar2 == null || wfdVar2.isRemoving()) {
                    wfdVar2 = new wfd();
                    activity.getFragmentManager().beginTransaction().add(wfdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(wfdVar2));
                return wfdVar2;
            } catch (ClassCastException e) {
                xt3.f("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        cs4 cs4Var = (cs4) activity;
        WeakHashMap weakHashMap2 = xyd.m0;
        dt4 u = cs4Var.u();
        WeakHashMap weakHashMap3 = xyd.m0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(cs4Var);
        if (weakReference2 != null && (xydVar = (xyd) weakReference2.get()) != null) {
            return xydVar;
        }
        try {
            xyd xydVar2 = (xyd) u.D("SLifecycleFragmentImpl");
            if (xydVar2 == null || xydVar2.x) {
                xydVar2 = new xyd();
                he0 he0Var = new he0(u);
                he0Var.f(0, xydVar2, "SLifecycleFragmentImpl");
                he0Var.e(true, true);
            }
            weakHashMap3.put(cs4Var, new WeakReference(xydVar2));
            return xydVar2;
        } catch (ClassCastException e2) {
            xt3.f("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        v2f.h(e);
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

    public static d76 getFragment(Activity activity) {
        return getFragment(new y66(activity));
    }

    public static d76 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
