// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class va1 extends FrameLayout implements vxb {
    public final g49 a;
    public final z49 b;
    public TLRPC.Chat c;

    public va1(Context context) {
        super(context);
        String M0 = hi6.M0(2131742996, null);
        z49 z49Var = new z49(context);
        this.b = z49Var;
        int ceil = (int) Math.ceil(z49Var.getPaint().measureText(M0));
        g49 g49Var = new g49(context, null);
        this.a = g49Var;
        g49Var.N0 = true;
        g49Var.F0 = true;
        g49Var.setPadding(hi6.a0 ? bm.M(44.0f) + ceil : 0, 0, hi6.a0 ? 0 : bm.M(44.0f) + ceil, 0);
        int i = -bm.M(4.0f);
        g49Var.b0 = 0;
        g49Var.c0 = i;
        addView(g49Var, h3f.c(-1.0f, -1));
        z49Var.setText(M0);
        z49Var.setTextSize(1, 14.0f);
        ezb.X(z49Var, cyb.Bi, null);
        z49Var.setProgressColor(cyb.v0(null, cyb.wi, false));
        int i2 = cyb.Ql;
        int v0 = cyb.v0(null, i2, false);
        cyb.v0(null, cyb.zi, false);
        z49Var.setBackground(uxb.e(v0, 16.0f));
        Drawable background = z49Var.getBackground();
        azb M = ezb.M(i2);
        z49Var.setBackground(background);
        ezb.j(z49Var, background, M, null, null);
        z49Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(z49Var, h3f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // vxb
    public final void updateColors() {
        try {
            this.b.setProgressColor(cyb.v0(null, cyb.wi, false));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
