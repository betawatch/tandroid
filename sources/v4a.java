// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class v4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z4a b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ wd d;

    public /* synthetic */ v4a(z4a z4aVar, Activity activity, wd wdVar, byte b) {
        this.a = b;
        this.b = z4aVar;
        this.c = activity;
        this.d = wdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wd wdVar = this.d;
        Activity activity = this.c;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                z4aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        wdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                if (!activity.isFinishing()) {
                    z4aVar.n = false;
                    try {
                        wdVar.dismiss();
                    } catch (Exception e2) {
                        if4.g(e2, true);
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = fg6.M0(R.string.AppName, null);
                    wd wdVar2 = alertDialog$Builder.a;
                    wdVar2.S = M0;
                    wdVar2.U = fg6.M0(2131751708, null);
                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                    alertDialog$Builder.o().setCanceledOnTouchOutside(true);
                    break;
                }
                break;
        }
    }
}
