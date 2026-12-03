// default package

import android.app.Activity;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq6 b;

    public /* synthetic */ yp6(dq6 dq6Var, byte b) {
        this.a = b;
        this.b = dq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dq6 dq6Var = this.b;
        switch (b) {
            case 0:
                dq6Var.b0();
                break;
            default:
                Activity parentActivity = dq6Var.getParentActivity();
                Activity parentActivity2 = dq6Var.getParentActivity();
                vq3 vq3Var = lia.m;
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
