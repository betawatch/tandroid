// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yqa implements View.OnClickListener {
    public final /* synthetic */ f22 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ bra c;

    public yqa(bra braVar, f22 f22Var, TLRPC.TL_authorization tL_authorization) {
        this.c = braVar;
        this.a = f22Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.A0();
    }
}
