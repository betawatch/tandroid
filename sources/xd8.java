// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xd8 extends FrameLayout {
    public vd8[] a;
    public hr6[] b;
    public int c;
    public wd8 d;
    public Paint e;

    public final void a(int i, hr6 hr6Var) {
        this.b[i] = hr6Var;
        vd8[] vd8VarArr = this.a;
        if (hr6Var == null) {
            vd8VarArr[i].setVisibility(4);
            return;
        }
        rr6 rr6Var = hr6Var.d;
        vd8 vd8Var = vd8VarArr[i];
        ne0 ne0Var = vd8Var.a;
        ne0Var.r();
        if (rr6Var == null || rr6Var.I == null) {
            ne0Var.setImageDrawable(etb.R4);
        } else {
            ne0Var.s(rr6Var.J, rr6Var.K, true);
            boolean z = rr6Var.b;
            int i2 = rr6Var.C;
            if (z) {
                StringBuilder l = nm9.l(i2, "vthumb://", ":");
                l.append(rr6Var.I);
                ne0Var.p(l.toString(), null, etb.R4);
            } else {
                StringBuilder l2 = nm9.l(i2, "thumb://", ":");
                l2.append(rr6Var.I);
                ne0Var.p(l2.toString(), null, etb.R4);
            }
        }
        vd8Var.b.setText(hr6Var.c);
        vd8Var.c.setText(String.format("%d", Integer.valueOf(hr6Var.e.size())));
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
        super.onMeasure(i, zo8.E(4.0f, M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            vd8[] vd8VarArr = this.a;
            if (i2 >= vd8VarArr.length) {
                this.c = i;
                return;
            } else {
                vd8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(wd8 wd8Var) {
        this.d = wd8Var;
    }
}
