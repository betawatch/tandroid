// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class v86 {
    protected final z86 mLifecycleFragment;

    public v86(z86 z86Var) {
        this.mLifecycleFragment = z86Var;
    }

    public static z86 getFragment(u86 u86Var) {
        jid jidVar;
        j1e j1eVar;
        Activity activity = u86Var.a;
        if (!(activity instanceof ts4)) {
            WeakHashMap weakHashMap = jid.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (jidVar = (jid) weakReference.get()) != null) {
                return jidVar;
            }
            try {
                jid jidVar2 = (jid) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (jidVar2 == null || jidVar2.isRemoving()) {
                    jidVar2 = new jid();
                    activity.getFragmentManager().beginTransaction().add(jidVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(jidVar2));
                return jidVar2;
            } catch (ClassCastException e) {
                hu3.e("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        ts4 ts4Var = (ts4) activity;
        WeakHashMap weakHashMap2 = j1e.m0;
        vt4 t = ts4Var.t();
        WeakHashMap weakHashMap3 = j1e.m0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(ts4Var);
        if (weakReference2 != null && (j1eVar = (j1e) weakReference2.get()) != null) {
            return j1eVar;
        }
        try {
            j1e j1eVar2 = (j1e) t.D("SLifecycleFragmentImpl");
            if (j1eVar2 == null || j1eVar2.x) {
                j1eVar2 = new j1e();
                se0 se0Var = new se0(t);
                se0Var.f(0, j1eVar2, "SLifecycleFragmentImpl");
                se0Var.e(true, true);
            }
            weakHashMap3.put(ts4Var, new WeakReference(j1eVar2));
            return j1eVar2;
        } catch (ClassCastException e2) {
            hu3.e("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        o5f.h(e);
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

    public static z86 getFragment(Activity activity) {
        return getFragment(new u86(activity));
    }

    public static z86 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
