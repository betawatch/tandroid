// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr6 b;

    public /* synthetic */ vr6(zr6 zr6Var, byte b) {
        this.a = b;
        this.b = zr6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zr6 zr6Var = this.b;
        switch (b) {
            case 0:
                zr6Var.c0();
                break;
            default:
                Activity parentActivity = zr6Var.getParentActivity();
                Activity parentActivity2 = zr6Var.getParentActivity();
                dr3 dr3Var = ska.m;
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
