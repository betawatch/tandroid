// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xs8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final ic6 c;
    public LinearLayout d;
    public final n28 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ ys8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, xs8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [gu8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [ms8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [roc] */
    public xs8(ys8 ys8Var, Context context, int i) {
        super(context);
        uh0 uh0Var;
        this.n = ys8Var;
        byte b = 1;
        setOrientation(1);
        ut8 ut8Var = (ut8) ys8Var.j1.get(i);
        byte b2 = ut8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            uh0 cs3Var = new cs3(context, ys8Var.H0);
            cs3Var.b.setOnScrollListener(new rs8(ys8Var, b));
            uh0Var = cs3Var;
        } else if (b2 == 14 || b2 == 28) {
            uh0 ub4Var = new ub4(b2 == 28 ? 1 : 0, ys8Var.H0, context);
            ub4Var.b.setOnScrollListener(new rs8(ys8Var, b3));
            uh0Var = ub4Var;
        } else {
            uh0Var = b2 == 5 ? new ss8(context, ys8Var.a) : b2 == 10 ? new ms8(context, ys8Var.H0) : new roc(context, ys8Var.s1, ys8Var.a, ut8Var.a, ys8Var.H0);
        }
        this.f = uh0Var;
        addView(uh0Var);
        this.e = uh0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = nwb.j5;
        bh4.w(textView, i2, ys8Var.H0, 1, 20.0f);
        addView(textView, k1f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        ic6 ic6Var = new ic6(context, null);
        this.c = ic6Var;
        ic6Var.setGravity(1);
        ic6Var.setTextSize(1, 15.0f);
        lxb.X(ic6Var, i2, ys8Var.H0);
        if (!ys8Var.u1) {
            ic6Var.setLines(2);
        }
        addView(ic6Var, k1f.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof uh0) {
            setTranslationY(0.0f);
            return super.drawChild(canvas, view, j);
        }
        setTranslationY(this.n.B1);
        canvas.save();
        canvas.clipRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView = this.b;
        textView.setVisibility(0);
        ViewGroup viewGroup = this.f;
        boolean z = viewGroup instanceof uh0;
        ys8 ys8Var = this.n;
        if (z) {
            ((uh0) viewGroup).setTopOffset(ys8Var.B1);
        }
        viewGroup.getLayoutParams().height = ys8Var.p1;
        ic6 ic6Var = this.c;
        ic6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = bm.M(16.0f);
            textView.setVisibility(8);
            ic6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
