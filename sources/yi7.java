// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class yi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ ze c;

    public /* synthetic */ yi7(Activity activity, ze zeVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = zeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze zeVar = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                if (!activity.isFinishing()) {
                    try {
                        zeVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                break;
            default:
                try {
                    if (!activity.isFinishing()) {
                        zeVar.dismiss();
                        break;
                    }
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
                break;
        }
    }
}
