// default package

import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zh8 extends FrameLayout {
    public xh8[] a;
    public gu6[] b;
    public int c;
    public yh8 d;
    public Paint e;

    public final void a(int i, gu6 gu6Var) {
        this.b[i] = gu6Var;
        xh8[] xh8VarArr = this.a;
        if (gu6Var == null) {
            xh8VarArr[i].setVisibility(4);
            return;
        }
        qu6 qu6Var = gu6Var.d;
        xh8 xh8Var = xh8VarArr[i];
        mf0 mf0Var = (mf0) xh8Var.b;
        mf0Var.r();
        if (qu6Var == null || qu6Var.I == null) {
            mf0Var.setImageDrawable(vxb.L4);
        } else {
            mf0Var.s(qu6Var.J, qu6Var.K, true);
            boolean z = qu6Var.b;
            int i2 = qu6Var.C;
            if (z) {
                StringBuilder l = ms9.l(i2, "vthumb://", ":");
                l.append(qu6Var.I);
                mf0Var.p(l.toString(), null, vxb.L4);
            } else {
                StringBuilder l2 = ms9.l(i2, "thumb://", ":");
                l2.append(qu6Var.I);
                mf0Var.p(l2.toString(), null, vxb.L4);
            }
        }
        ((TextView) xh8Var.c).setText(gu6Var.c);
        ((TextView) xh8Var.d).setText(String.format("%d", Integer.valueOf(gu6Var.e.size())));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int M = bm.R1() ? ((bm.M(490.0f) - bm.M(12.0f)) - (bm.M(4.0f) * (this.c - 1))) / this.c : ((bm.q.x - bm.M(12.0f)) - (bm.M(4.0f) * (this.c - 1))) / this.c;
        for (int i3 = 0; i3 < this.c; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = bm.M(4.0f);
            layoutParams.leftMargin = (bm.M(4.0f) + M) * i3;
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(4.0f) + M, TLObject.FLAG_30));
    }

    public void setAlbumsCount(int i) {
        int i2 = 0;
        while (true) {
            xh8[] xh8VarArr = this.a;
            if (i2 >= xh8VarArr.length) {
                this.c = i;
                return;
            } else {
                xh8VarArr[i2].setVisibility(i2 < i ? 0 : 4);
                i2++;
            }
        }
    }

    public void setDelegate(yh8 yh8Var) {
        this.d = yh8Var;
    }
}
