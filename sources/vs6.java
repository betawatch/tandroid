// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs6 b;

    public /* synthetic */ vs6(zs6 zs6Var, byte b) {
        this.a = b;
        this.b = zs6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zs6 zs6Var = this.b;
        switch (b) {
            case 0:
                zs6Var.j0();
                break;
            default:
                Activity parentActivity = zs6Var.getParentActivity();
                Activity parentActivity2 = zs6Var.getParentActivity();
                js3 js3Var = ela.m;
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
