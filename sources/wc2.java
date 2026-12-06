// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wc2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ xc2 b;

    public wc2(xc2 xc2Var, TLRPC.User user) {
        this.b = xc2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        qd2 qd2Var = this.b.a;
        kd2 kd2Var = qd2Var.hb;
        if (kd2Var != null) {
            kd2Var.V(qd2Var, this.a, 0.0f, 0.0f);
        }
    }
}
