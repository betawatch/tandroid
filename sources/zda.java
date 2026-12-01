// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zda implements View.OnClickListener {
    public final /* synthetic */ qz1 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ cea c;

    public zda(cea ceaVar, qz1 qz1Var, TLRPC.TL_authorization tL_authorization) {
        this.c = ceaVar;
        this.a = qz1Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.z0();
    }
}
