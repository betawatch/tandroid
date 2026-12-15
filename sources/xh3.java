// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xh3 extends dfb {
    public final /* synthetic */ x37 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh3(Context context, long j, x37 x37Var) {
        super(context);
        this.J = x37Var;
        this.a = new RectF();
        this.f = 0.0f;
        io ioVar = new io(false, true, true);
        this.r = ioVar;
        io ioVar2 = new io(false, true, false);
        this.s = ioVar2;
        ioVar.setCallback(this);
        ioVar2.setCallback(this);
        this.n = Long.valueOf(j);
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = ki6.M0(2131752622, null);
            ad0Var.f(14);
            imageReceiver.U(null, ad0Var, null);
        } else {
            String G = si3.G(imageReceiver, ad0Var, oj7.s1(ilc.t0).b2(j));
            this.w = G;
            this.w = ry3.m(G, null, false, null, 0);
        }
    }

    @Override // dfb
    public final void b() {
        x37 x37Var = this.J;
        l81 l81Var = (l81) x37Var.c;
        l81Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((f81) x37Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        l81Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
