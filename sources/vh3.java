// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vh3 extends xgb {
    public final /* synthetic */ vj2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh3(Context context, long j, vj2 vj2Var) {
        super(context);
        this.J = vj2Var;
        this.a = new RectF();
        this.f = 0.0f;
        io ioVar = new io(false, true, true);
        this.r = ioVar;
        io ioVar2 = new io(false, true, false);
        this.s = ioVar2;
        ioVar.setCallback(this);
        ioVar2.setCallback(this);
        this.n = Long.valueOf(j);
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.n0(this);
        if (j == Long.MAX_VALUE) {
            this.w = wi6.M0(2131752622, null);
            ad0Var.f(14);
            imageReceiver.S(null, ad0Var, null);
        } else {
            String G = qi3.G(imageReceiver, ad0Var, pk7.u1(znc.t0).d2(j));
            this.w = G;
            this.w = sy3.m(G, null, false, null, 0);
        }
    }

    @Override // xgb
    public final void b() {
        vj2 vj2Var = this.J;
        i81 i81Var = (i81) vj2Var.c;
        i81Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((c81) vj2Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        i81Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
