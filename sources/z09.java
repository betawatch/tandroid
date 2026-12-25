// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z09 extends LinearLayout {
    public int a;
    public final TextView b;
    public final tj6 c;
    public LinearLayout d;
    public final oa8 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ a19 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, z09] */
    /* JADX WARN: Type inference failed for: r15v10, types: [h29] */
    /* JADX WARN: Type inference failed for: r15v9, types: [n09] */
    /* JADX WARN: Type inference failed for: r3v5, types: [r1d] */
    public z09(a19 a19Var, Context context, int i) {
        super(context);
        hj0 hj0Var;
        this.n = a19Var;
        byte b = 1;
        setOrientation(1);
        w19 w19Var = (w19) a19Var.m1.get(i);
        byte b2 = w19Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            hj0 mw3Var = new mw3(context, a19Var.K0);
            mw3Var.b.setOnScrollListener(new t09(a19Var, b));
            hj0Var = mw3Var;
        } else if (b2 == 14 || b2 == 28) {
            hj0 zg4Var = new zg4(b2 == 28 ? 1 : 0, a19Var.K0, context);
            zg4Var.b.setOnScrollListener(new t09(a19Var, b3));
            hj0Var = zg4Var;
        } else {
            hj0Var = b2 == 5 ? new u09(context, a19Var.a) : b2 == 10 ? new n09(context, a19Var.K0) : new r1d(context, a19Var.v1, a19Var.a, w19Var.a, a19Var.K0);
        }
        this.f = hj0Var;
        addView(hj0Var);
        this.e = hj0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = d7c.d5;
        pl4.w(textView, i2, a19Var.K0, 1, 20.0f);
        addView(textView, eff.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        tj6 tj6Var = new tj6(context, null);
        this.c = tj6Var;
        tj6Var.setGravity(1);
        tj6Var.setTextSize(1, 15.0f);
        f8c.X(tj6Var, i2, a19Var.K0);
        if (!a19Var.x1) {
            tj6Var.setLines(2);
        }
        addView(tj6Var, eff.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof hj0) {
            setTranslationY(0.0f);
            return super.drawChild(canvas, view, j);
        }
        setTranslationY(this.n.E1);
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
        boolean z = viewGroup instanceof hj0;
        a19 a19Var = this.n;
        if (z) {
            ((hj0) viewGroup).setTopOffset(a19Var.E1);
        }
        viewGroup.getLayoutParams().height = a19Var.s1;
        tj6 tj6Var = this.c;
        tj6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - cn.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = cn.M(16.0f);
            textView.setVisibility(8);
            tj6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
