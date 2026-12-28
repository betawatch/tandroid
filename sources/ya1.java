// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ya1 extends FrameLayout implements tie {
    public final t39 a;
    public final l49 b;
    public tub c;

    public ya1(Context context) {
        super(context);
        String M0 = ki6.M0(2131742887, null);
        l49 l49Var = new l49(context);
        this.b = l49Var;
        int ceil = (int) Math.ceil(l49Var.getPaint().measureText(M0));
        t39 t39Var = new t39(context, null);
        this.a = t39Var;
        t39Var.Q0 = true;
        t39Var.I0 = true;
        t39Var.setPadding(ki6.a0 ? nm.M(44.0f) + ceil : 0, 0, ki6.a0 ? 0 : nm.M(44.0f) + ceil, 0);
        int i = -nm.M(4.0f);
        t39Var.e0 = 0;
        t39Var.f0 = i;
        addView(t39Var, nqh.c(-1.0f, -1));
        l49Var.setText(M0);
        l49Var.setTextSize(1, 14.0f);
        cke.X(l49Var, aje.Bi, null);
        l49Var.setProgressColor(aje.v0(null, aje.wi, false));
        int i2 = aje.Ql;
        int v0 = aje.v0(null, i2, false);
        aje.v0(null, aje.zi, false);
        l49Var.setBackground(sie.e(v0, 16.0f));
        Drawable background = l49Var.getBackground();
        yje M = cke.M(i2);
        l49Var.setBackground(background);
        cke.j(l49Var, background, M, null, null);
        l49Var.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        addView(l49Var, nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // tie
    public final void updateColors() {
        try {
            this.b.setProgressColor(aje.v0(null, aje.wi, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
