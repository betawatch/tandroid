// default package

import android.app.Activity;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl0 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ wl0 b;

    public /* synthetic */ vl0(wl0 wl0Var) {
        this.b = wl0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wl0 wl0Var = this.b;
        switch (b) {
            case 0:
                int i = wl0Var.w + 1;
                wl0Var.w = i;
                if (i >= 10) {
                    wl0Var.setVisibility(8);
                    fma.e1 = null;
                    fma.x();
                    break;
                }
                break;
            default:
                a.t();
                boolean z = j21.a;
                if (a.a.b(wl0Var.getContext())) {
                    TLRPC.TL_help_appUpdate tL_help_appUpdate = wl0Var.n;
                    if (!(tL_help_appUpdate.document instanceof TLRPC.TL_document)) {
                        if (tL_help_appUpdate.url != null) {
                            q11.u(wl0Var.getContext(), wl0Var.n.url);
                            break;
                        }
                    } else if (!a.a.u((Activity) wl0Var.getContext(), wl0Var.n.document)) {
                        df4.H(wl0Var.s).Z(wl0Var.n.document, "update", 3, 1);
                        wl0Var.a(true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ vl0(wl0 wl0Var, LaunchActivity launchActivity) {
        this.b = wl0Var;
    }
}
