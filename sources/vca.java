// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vca implements View.OnClickListener {
    public final /* synthetic */ fz1 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ yca c;

    public vca(yca ycaVar, fz1 fz1Var, TLRPC.TL_authorization tL_authorization) {
        this.c = ycaVar;
        this.a = fz1Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.F0();
    }
}
