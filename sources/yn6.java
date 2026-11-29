// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co6 b;

    public /* synthetic */ yn6(co6 co6Var, byte b) {
        this.a = b;
        this.b = co6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        co6 co6Var = this.b;
        switch (b) {
            case 0:
                co6Var.b0();
                break;
            default:
                Activity parentActivity = co6Var.getParentActivity();
                Activity parentActivity2 = co6Var.getParentActivity();
                bq3 bq3Var = qfa.m;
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
