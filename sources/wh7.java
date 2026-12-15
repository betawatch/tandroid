// default package

import android.app.Activity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ de c;

    public /* synthetic */ wh7(Activity activity, de deVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = deVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de deVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        deVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
