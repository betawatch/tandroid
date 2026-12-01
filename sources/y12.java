// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        ysb ysbVar = j22Var.a;
        k25 k25Var = new k25(context);
        k25Var.d = ysbVar;
        k25Var.U = true;
        TextView textView = k25Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        k25Var.b.setVisibility(8);
        k25Var.b(false);
        ne0 ne0Var = new ne0(context);
        k25Var.c = ne0Var;
        k25Var.addView(ne0Var, uxe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        k25Var.x = ctb.v0(ctb.Tl, ysbVar);
        k25Var.s = ctb.v0(ctb.Rl, ysbVar);
        k25Var.w = ctb.v0(ctb.Sl, ysbVar);
        k25Var.a();
        this.a = k25Var;
        k25Var.getBackupImageView().a.h1 = new cn0((byte) 29);
        addView(this.a, uxe.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.f2;
        this.a.f(z2, z);
        r69 y = this.a.getBackupImageView().getImageReceiver().y();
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
