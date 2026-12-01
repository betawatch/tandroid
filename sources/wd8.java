// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wd8 extends FrameLayout {
    public ud8[] a;
    public ir6[] b;
    public int c;
    public vd8 d;
    public Paint e;

    public final void a(int i, ir6 ir6Var) {
        this.b[i] = ir6Var;
        ud8[] ud8VarArr = this.a;
        if (ir6Var == null) {
            ud8VarArr[i].setVisibility(4);
            return;
        }
        sr6 sr6Var = ir6Var.d;
        ud8 ud8Var = ud8VarArr[i];
        ne0 ne0Var = ud8Var.a;
        ne0Var.r();
        if (sr6Var == null || sr6Var.I == null) {
            ne0Var.setImageDrawable(ctb.R4);
        } else {
            ne0Var.s(sr6Var.J, sr6Var.K, true);
            boolean z = sr6Var.b;
            int i2 = sr6Var.C;
            if (z) {
                StringBuilder l = mm9.l(i2, "vthumb://", ":");
                l.append(sr6Var.I);
                ne0Var.p(l.toString(), null, ctb.R4);
            } else {
                StringBuilder l2 = mm9.l(i2, "thumb://", ":");
                l2.append(sr6Var.I);
                ne0Var.p(l2.toString(), null, ctb.R4);
            }
        }
        ud8Var.b.setText(ir6Var.c);
        ud8Var.c.setText(String.format("%d", Integer.valueOf(ir6Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int M = gl.P1() ? ((gl.M(490.0f) - gl.M(12.0f)) - (gl.M(4.0f) * (this.c - 1))) / this.c : ((gl.q.x - gl.M(12.0f)) - (gl.M(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = gl.M(4.0f);
            layoutParams.leftMargin = (gl.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, yo8.E(4.0f, M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            ud8[] ud8VarArr = this.a;
            if (i2 >= ud8VarArr.length) {
                this.c = i;
                return;
            } else {
                ud8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(vd8 vd8Var) {
        this.d = vd8Var;
    }
}
