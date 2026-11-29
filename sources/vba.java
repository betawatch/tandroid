// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vba implements View.OnClickListener {
    public final /* synthetic */ b02 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ yba c;

    public vba(yba ybaVar, b02 b02Var, TLRPC.TL_authorization tL_authorization) {
        this.c = ybaVar;
        this.a = b02Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.F0();
    }
}
