// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yra implements View.OnClickListener {
    public final /* synthetic */ h22 a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ bsa c;

    public yra(bsa bsaVar, h22 h22Var, TLRPC.TL_authorization tL_authorization) {
        this.c = bsaVar;
        this.a = h22Var;
        this.b = tL_authorization;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((Switch) this.a.f).c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.A0();
    }
}
