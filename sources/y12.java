// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class y12 extends a22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ j22 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y12(j22 j22Var, Context context) {
        super(context);
        this.d = j22Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        atb atbVar = j22Var.a;
        j25 j25Var = new j25(context);
        j25Var.d = atbVar;
        j25Var.U = true;
        TextView textView = j25Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        j25Var.b.setVisibility(8);
        j25Var.b(false);
        ne0 ne0Var = new ne0(context);
        j25Var.c = ne0Var;
        j25Var.addView(ne0Var, vxe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        j25Var.x = etb.v0(etb.Tl, atbVar);
        j25Var.s = etb.v0(etb.Rl, atbVar);
        j25Var.w = etb.v0(etb.Sl, atbVar);
        j25Var.a();
        this.a = j25Var;
        j25Var.getBackupImageView().a.h1 = new cn0((byte) 29);
        addView(this.a, vxe.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.f2;
        this.a.f(z2, z);
        t69 y = this.a.getBackupImageView().getImageReceiver().y();
        if (!z) {
            if (y != null) {
                y.stop();
                y.O(false, 0.0f);
                return;
            }
            return;
        }
        if (!z2 || y == null) {
            return;
        }
        y.F(0);
        y.K(-1);
        y.O(false, 0.0f);
        y.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
    }
}
