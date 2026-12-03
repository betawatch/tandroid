// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq6 b;

    public /* synthetic */ zp6(eq6 eq6Var, byte b) {
        this.a = b;
        this.b = eq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eq6 eq6Var = this.b;
        switch (b) {
            case 0:
                eq6Var.b0();
                break;
            default:
                Activity parentActivity = eq6Var.getParentActivity();
                Activity parentActivity2 = eq6Var.getParentActivity();
                wq3 wq3Var = lia.m;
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
