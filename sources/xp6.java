// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq6 b;

    public /* synthetic */ xp6(cq6 cq6Var, byte b) {
        this.a = b;
        this.b = cq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cq6 cq6Var = this.b;
        switch (b) {
            case 0:
                cq6Var.b0();
                break;
            default:
                Activity parentActivity = cq6Var.getParentActivity();
                Activity parentActivity2 = cq6Var.getParentActivity();
                vq3 vq3Var = kia.m;
                boolean z = parentActivity2.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false);
                SharedPreferences.Editor edit = parentActivity.getSharedPreferences("shapedetector_conf", 0).edit();
                if (z) {
                    edit.clear();
                } else {
                    edit.putBoolean("learning", true);
                }
                edit.apply();
                break;
        }
    }
}
