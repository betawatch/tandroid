// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bga b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ef d;

    public /* synthetic */ xfa(bga bgaVar, Activity activity, ef efVar, byte b) {
        this.a = b;
        this.b = bgaVar;
        this.c = activity;
        this.d = efVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ef efVar = this.d;
        Activity activity = this.c;
        bga bgaVar = this.b;
        switch (b) {
            case 0:
                bgaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        efVar.dismiss();
                        break;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    bgaVar.n = false;
                    try {
                        efVar.dismiss();
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = xo6.M0(R.string.AppName, null);
                    ef efVar2 = alertDialog$Builder.a;
                    efVar2.V = M0;
                    efVar2.X = xo6.M0(2131751673, null);
                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
