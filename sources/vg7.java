// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ce c;

    public /* synthetic */ vg7(Activity activity, ce ceVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = ceVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ce ceVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        ceVar.dismiss();
                        break;
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        ceVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
