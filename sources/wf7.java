// default package

import android.app.Activity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ qd c;

    public /* synthetic */ wf7(Activity activity, qd qdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = qdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd qdVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        qdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        qdVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
