// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vb8 extends FrameLayout {
    public tb8[] a;
    public bq6[] b;
    public int c;
    public ub8 d;
    public Paint e;

    public final void a(int i, bq6 bq6Var) {
        this.b[i] = bq6Var;
        tb8[] tb8VarArr = this.a;
        if (bq6Var == null) {
            tb8VarArr[i].setVisibility(4);
            return;
        }
        lq6 lq6Var = bq6Var.d;
        tb8 tb8Var = tb8VarArr[i];
        df0 df0Var = tb8Var.a;
        df0Var.r();
        if (lq6Var == null || lq6Var.I == null) {
            df0Var.setImageDrawable(brb.R4);
        } else {
            df0Var.s(lq6Var.J, lq6Var.K, true);
            boolean z = lq6Var.b;
            int i2 = lq6Var.C;
            if (z) {
                StringBuilder m = mk9.m(i2, "vthumb://", ":");
                m.append(lq6Var.I);
                df0Var.p(m.toString(), null, brb.R4);
            } else {
                StringBuilder m2 = mk9.m(i2, "thumb://", ":");
                m2.append(lq6Var.I);
                df0Var.p(m2.toString(), null, brb.R4);
            }
        }
        tb8Var.b.setText(bq6Var.c);
        tb8Var.c.setText(String.format("%d", Integer.valueOf(bq6Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int L = hm.O1() ? ((hm.L(490.0f) - hm.L(12.0f)) - (hm.L(4.0f) * (this.c - 1))) / this.c : ((hm.q.x - hm.L(12.0f)) - (hm.L(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = hm.L(4.0f);
            layoutParams.leftMargin = (hm.L(4.0f) + L) * i3;
            layoutParams.width = L;
            layoutParams.height = L;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, um8.E(4.0f, L, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            tb8[] tb8VarArr = this.a;
            if (i2 >= tb8VarArr.length) {
                this.c = i;
                return;
            } else {
                tb8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(ub8 ub8Var) {
        this.d = ub8Var;
    }
}
