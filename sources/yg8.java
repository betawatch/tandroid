// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yg8 extends FrameLayout {
    public wg8[] a;
    public lt6[] b;
    public int c;
    public xg8 d;
    public Paint e;

    public final void a(int i, lt6 lt6Var) {
        this.b[i] = lt6Var;
        wg8[] wg8VarArr = this.a;
        if (lt6Var == null) {
            wg8VarArr[i].setVisibility(4);
            return;
        }
        vt6 vt6Var = lt6Var.d;
        wg8 wg8Var = wg8VarArr[i];
        lf0 lf0Var = wg8Var.a;
        lf0Var.r();
        if (vt6Var == null || vt6Var.I == null) {
            lf0Var.setImageDrawable(jwb.R4);
        } else {
            lf0Var.s(vt6Var.J, vt6Var.K, true);
            boolean z = vt6Var.b;
            int i2 = vt6Var.C;
            if (z) {
                StringBuilder m = gp9.m(i2, "vthumb://", ":");
                m.append(vt6Var.I);
                lf0Var.p(m.toString(), null, jwb.R4);
            } else {
                StringBuilder m2 = gp9.m(i2, "thumb://", ":");
                m2.append(vt6Var.I);
                lf0Var.p(m2.toString(), null, jwb.R4);
            }
        }
        wg8Var.b.setText(lt6Var.c);
        wg8Var.c.setText(String.format("%d", Integer.valueOf(lt6Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int M = am.R1() ? ((am.M(490.0f) - am.M(12.0f)) - (am.M(4.0f) * (this.c - 1))) / this.c : ((am.q.x - am.M(12.0f)) - (am.M(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = am.M(4.0f);
            layoutParams.leftMargin = (am.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, zr8.B(4.0f, M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            wg8[] wg8VarArr = this.a;
            if (i2 >= wg8VarArr.length) {
                this.c = i;
                return;
            } else {
                wg8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(xg8 xg8Var) {
        this.d = xg8Var;
    }
}
