// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x36 extends FrameLayout implements oxb {
    public final sva a;
    public final sd0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ y36 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x36(y36 y36Var, Context context) {
        super(context);
        this.e = y36Var;
        int i = vxb.c6;
        this.d = vxb.v0(null, i, false);
        sva svaVar = new sva(context);
        this.a = svaVar;
        svaVar.setTextSize(16);
        svaVar.setEllipsizeByGradient(true);
        svaVar.setRightPadding(bm.M(68.0f));
        xyb.W(svaVar, vxb.d5, null);
        addView(svaVar, x2f.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        sd0 sd0Var = new sd0(context, false);
        this.b = sd0Var;
        sd0Var.a.a = true;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(sd0Var, x2f.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(vxb.V(vxb.v0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        sva svaVar = this.a;
        svaVar.setVisibility(8);
        super.onMeasure(i, i2);
        svaVar.setVisibility(0);
        svaVar.getLayoutParams().width = getMeasuredWidth();
        this.c = false;
        this.e.g();
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // oxb
    public final void updateColors() {
        try {
            int v0 = vxb.v0(null, vxb.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                vxb.F1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
