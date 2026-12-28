// default package

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class x96 {
    protected final ba6 mLifecycleFragment;

    public x96(ba6 ba6Var) {
        this.mLifecycleFragment = ba6Var;
    }

    public static ba6 getFragment(w96 w96Var) {
        y6g y6gVar;
        rpg rpgVar;
        Activity activity = w96Var.a;
        if (!(activity instanceof cu4)) {
            WeakHashMap weakHashMap = y6g.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (y6gVar = (y6g) weakReference.get()) != null) {
                return y6gVar;
            }
            try {
                y6g y6gVar2 = (y6g) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (y6gVar2 == null || y6gVar2.isRemoving()) {
                    y6gVar2 = new y6g();
                    activity.getFragmentManager().beginTransaction().add(y6gVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(y6gVar2));
                return y6gVar2;
            } catch (ClassCastException e) {
                as3.e("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        cu4 cu4Var = (cu4) activity;
        WeakHashMap weakHashMap2 = rpg.p0;
        cv4 s = cu4Var.s();
        WeakHashMap weakHashMap3 = rpg.p0;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(cu4Var);
        if (weakReference2 != null && (rpgVar = (rpg) weakReference2.get()) != null) {
            return rpgVar;
        }
        try {
            rpg rpgVar2 = (rpg) s.D("SLifecycleFragmentImpl");
            if (rpgVar2 == null || rpgVar2.x) {
                rpgVar2 = new rpg();
                jf0 jf0Var = new jf0(s);
                jf0Var.f(0, rpgVar2, "SLifecycleFragmentImpl");
                jf0Var.e(true, true);
            }
            weakHashMap3.put(cu4Var, new WeakReference(rpgVar2));
            return rpgVar2;
        } catch (ClassCastException e2) {
            as3.e("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity e = this.mLifecycleFragment.e();
        dvh.h(e);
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

    public static ba6 getFragment(Activity activity) {
        return getFragment(new w96(activity));
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public static ba6 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }
}
