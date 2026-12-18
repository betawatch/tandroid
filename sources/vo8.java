// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vo8 extends FrameLayout {
    public to8[] a;
    public f07[] b;
    public int c;
    public uo8 d;
    public Paint e;

    public final void a(int i, f07 f07Var) {
        this.b[i] = f07Var;
        to8[] to8VarArr = this.a;
        if (f07Var == null) {
            to8VarArr[i].setVisibility(4);
            return;
        }
        p07 p07Var = f07Var.d;
        to8 to8Var = to8VarArr[i];
        xf0 xf0Var = (xf0) to8Var.b;
        xf0Var.r();
        if (p07Var == null || p07Var.I == null) {
            xf0Var.setImageDrawable(j6c.L4);
        } else {
            xf0Var.s(p07Var.J, p07Var.K, true);
            boolean z = p07Var.b;
            int i2 = p07Var.C;
            if (z) {
                StringBuilder m = le9.m(i2, "vthumb://", ":");
                m.append(p07Var.I);
                xf0Var.p(m.toString(), null, j6c.L4);
            } else {
                StringBuilder m2 = le9.m(i2, "thumb://", ":");
                m2.append(p07Var.I);
                xf0Var.p(m2.toString(), null, j6c.L4);
            }
        }
        ((TextView) to8Var.c).setText(f07Var.c);
        ((TextView) to8Var.d).setText(String.format("%d", Integer.valueOf(f07Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int M = cm.R1() ? ((cm.M(490.0f) - cm.M(12.0f)) - (cm.M(4.0f) * (this.c - 1))) / this.c : ((cm.q.x - cm.M(12.0f)) - (cm.M(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = cm.M(4.0f);
            layoutParams.leftMargin = (cm.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(4.0f) + M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            to8[] to8VarArr = this.a;
            if (i2 >= to8VarArr.length) {
                this.c = i;
                return;
            } else {
                to8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(uo8 uo8Var) {
        this.d = uo8Var;
    }
}
