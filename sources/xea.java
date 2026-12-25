// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class xea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bfa b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ef d;

    public /* synthetic */ xea(bfa bfaVar, Activity activity, ef efVar, byte b) {
        this.a = b;
        this.b = bfaVar;
        this.c = activity;
        this.d = efVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ef efVar = this.d;
        Activity activity = this.c;
        bfa bfaVar = this.b;
        switch (b) {
            case 0:
                bfaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        efVar.dismiss();
                        break;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    bfaVar.n = false;
                    try {
                        efVar.dismiss();
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = uo6.M0(R.string.AppName, null);
                    ef efVar2 = alertDialog$Builder.a;
                    efVar2.V = M0;
                    efVar2.X = uo6.M0(2131751673, null);
                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
