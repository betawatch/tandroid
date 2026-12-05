// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wfa implements View.OnClickListener {
    public final /* synthetic */ d02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ zfa c;

    public wfa(zfa zfaVar, d02 d02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = zfaVar;
        this.a = d02Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.z0();
    }
}
