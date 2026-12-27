// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ df c;

    public /* synthetic */ xo7(Activity activity, df dfVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = dfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df dfVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        dfVar.dismiss();
                        break;
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        dfVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
