// default package

import android.app.Activity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ de c;

    public /* synthetic */ vh7(Activity activity, de deVar, byte b) {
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
                        bg4.g(e, true);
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
                    bg4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
