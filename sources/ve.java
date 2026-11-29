// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie b;
    public final /* synthetic */ Context c;

    public /* synthetic */ ve(ie ieVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = ieVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie ieVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (ieVar != null) {
                    ieVar.dismiss();
                }
                m11.u(context, nd6.M0(2131752844, null));
                break;
            case 1:
                if (ieVar != null) {
                    ieVar.dismiss();
                }
                m11.u(context, nd6.M0(2131752844, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        ieVar.dismiss();
                        break;
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ ve(ie ieVar, Context context, byte b) {
        this.a = b;
        this.b = ieVar;
        this.c = context;
    }
}
