// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu9 implements te, lx7 {
    public final /* synthetic */ ev9 a;

    public /* synthetic */ vu9(ev9 ev9Var) {
        this.a = ev9Var;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        ut5 g = qbgVar.a.g(647);
        ev9 ev9Var = this.a;
        ev9Var.U = g;
        ev9Var.f.requestLayout();
        return qbg.b;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ws7.e().k(ws7.w2, new Object[0]);
    }
}
