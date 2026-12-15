// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class va1 extends FrameLayout implements zxb {
    public final k49 a;
    public final c59 b;
    public TLRPC.Chat c;

    public va1(Context context) {
        super(context);
        String M0 = ki6.M0(2131742996, null);
        c59 c59Var = new c59(context);
        this.b = c59Var;
        int ceil = (int) Math.ceil(c59Var.getPaint().measureText(M0));
        k49 k49Var = new k49(context, null);
        this.a = k49Var;
        k49Var.N0 = true;
        k49Var.F0 = true;
        k49Var.setPadding(ki6.a0 ? bm.M(44.0f) + ceil : 0, 0, ki6.a0 ? 0 : bm.M(44.0f) + ceil, 0);
        int i = -bm.M(4.0f);
        k49Var.b0 = 0;
        k49Var.c0 = i;
        addView(k49Var, l3f.c(-1.0f, -1));
        c59Var.setText(M0);
        c59Var.setTextSize(1, 14.0f);
        izb.X(c59Var, gyb.Bi, null);
        c59Var.setProgressColor(gyb.v0(null, gyb.wi, false));
        int i2 = gyb.Ql;
        int v0 = gyb.v0(null, i2, false);
        gyb.v0(null, gyb.zi, false);
        c59Var.setBackground(yxb.e(v0, 16.0f));
        Drawable background = c59Var.getBackground();
        ezb M = izb.M(i2);
        c59Var.setBackground(background);
        izb.j(c59Var, background, M, null, null);
        c59Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(c59Var, l3f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // zxb
    public final void updateColors() {
        try {
            this.b.setProgressColor(gyb.v0(null, gyb.wi, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
