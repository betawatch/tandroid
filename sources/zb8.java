// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zb8 extends FrameLayout {
    public xb8[] a;
    public mp6[] b;
    public int c;
    public yb8 d;
    public Paint e;

    public final void a(int i, mp6 mp6Var) {
        this.b[i] = mp6Var;
        xb8[] xb8VarArr = this.a;
        if (mp6Var == null) {
            xb8VarArr[i].setVisibility(4);
            return;
        }
        vp6 vp6Var = mp6Var.d;
        xb8 xb8Var = xb8VarArr[i];
        vf0 vf0Var = (vf0) xb8Var.b;
        vf0Var.r();
        if (vp6Var == null || vp6Var.I == null) {
            vf0Var.setImageDrawable(eve.L4);
        } else {
            vf0Var.s(vp6Var.J, vp6Var.K, true);
            boolean z = vp6Var.b;
            int i2 = vp6Var.C;
            if (z) {
                StringBuilder m = dja.m(i2, "vthumb://", ":");
                m.append(vp6Var.I);
                vf0Var.p(m.toString(), null, eve.L4);
            } else {
                StringBuilder m2 = dja.m(i2, "thumb://", ":");
                m2.append(vp6Var.I);
                vf0Var.p(m2.toString(), null, eve.L4);
            }
        }
        ((TextView) xb8Var.c).setText(mp6Var.c);
        ((TextView) xb8Var.d).setText(String.format("%d", Integer.valueOf(mp6Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int M = pm.S1() ? ((pm.M(490.0f) - pm.M(12.0f)) - (pm.M(4.0f) * (this.c - 1))) / this.c : ((pm.q.x - pm.M(12.0f)) - (pm.M(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = pm.M(4.0f);
            layoutParams.leftMargin = (pm.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(4.0f) + M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            xb8[] xb8VarArr = this.a;
            if (i2 >= xb8VarArr.length) {
                this.c = i;
                return;
            } else {
                xb8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(yb8 yb8Var) {
        this.d = yb8Var;
    }
}
