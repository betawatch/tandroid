// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class xf6 {
    protected final bg6 mLifecycleFragment;

    public xf6(bg6 bg6Var) {
        this.mLifecycleFragment = bg6Var;
    }

    public static bg6 getFragment(wf6 wf6Var) {
        bff bffVar;
        vxf vxfVar;
        Activity activity = wf6Var.a;
        if (!(activity instanceof ay4)) {
            WeakHashMap weakHashMap = bff.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (bffVar = (bff) weakReference.get()) != null) {
                return bffVar;
            }
            try {
                bff bffVar2 = (bff) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (bffVar2 == null || bffVar2.isRemoving()) {
                    bffVar2 = new bff();
                    activity.getFragmentManager().beginTransaction().add(bffVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(bffVar2));
                return bffVar2;
            } catch (ClassCastException e) {
                av3.e("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        ay4 ay4Var = (ay4) activity;
        WeakHashMap weakHashMap2 = vxf.p0;
        bz4 t = ay4Var.t();
        WeakHashMap weakHashMap3 = vxf.p0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(ay4Var);
        if (weakReference2 != null && (vxfVar = (vxf) weakReference2.get()) != null) {
            return vxfVar;
        }
        try {
            vxf vxfVar2 = (vxf) t.D("SLifecycleFragmentImpl");
            if (vxfVar2 == null || vxfVar2.x) {
                vxfVar2 = new vxf();
                cg0 cg0Var = new cg0(t);
                cg0Var.f(0, vxfVar2, "SLifecycleFragmentImpl");
                cg0Var.e(true, true);
            }
            weakHashMap3.put(ay4Var, new WeakReference(vxfVar2));
            return vxfVar2;
        } catch (ClassCastException e2) {
            av3.e("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        t2h.h(e);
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

    public static bg6 getFragment(Activity activity) {
        return getFragment(new wf6(activity));
    }

    public static bg6 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
