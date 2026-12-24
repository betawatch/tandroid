// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y19 extends LinearLayout {
    public int a;
    public final TextView b;
    public final vj6 c;
    public LinearLayout d;
    public final nb8 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ z19 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, y19] */
    /* JADX WARN: Type inference failed for: r15v10, types: [h39] */
    /* JADX WARN: Type inference failed for: r15v9, types: [m19] */
    /* JADX WARN: Type inference failed for: r3v5, types: [c3d] */
    public y19(z19 z19Var, Context context, int i) {
        super(context);
        hj0 hj0Var;
        this.n = z19Var;
        byte b = 1;
        setOrientation(1);
        w29 w29Var = (w29) z19Var.m1.get(i);
        byte b2 = w29Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            hj0 ow3Var = new ow3(context, z19Var.K0);
            ow3Var.b.setOnScrollListener(new s19(z19Var, b));
            hj0Var = ow3Var;
        } else if (b2 == 14 || b2 == 28) {
            hj0 bh4Var = new bh4(b2 == 28 ? 1 : 0, z19Var.K0, context);
            bh4Var.b.setOnScrollListener(new s19(z19Var, b3));
            hj0Var = bh4Var;
        } else {
            hj0Var = b2 == 5 ? new t19(context, z19Var.a) : b2 == 10 ? new m19(context, z19Var.K0) : new c3d(context, z19Var.v1, z19Var.a, w29Var.a, z19Var.K0);
        }
        this.f = hj0Var;
        addView(hj0Var);
        this.e = hj0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = l8c.d5;
        rl4.w(textView, i2, z19Var.K0, 1, 20.0f);
        addView(textView, mgf.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        vj6 vj6Var = new vj6(context, null);
        this.c = vj6Var;
        vj6Var.setGravity(1);
        vj6Var.setTextSize(1, 15.0f);
        n9c.X(vj6Var, i2, z19Var.K0);
        if (!z19Var.x1) {
            vj6Var.setLines(2);
        }
        addView(vj6Var, mgf.t(-1, -2, 1, 21, 10, 21, 16));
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
        z19 z19Var = this.n;
        if (z) {
            ((hj0) viewGroup).setTopOffset(z19Var.E1);
        }
        viewGroup.getLayoutParams().height = z19Var.s1;
        vj6 vj6Var = this.c;
        vj6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - cn.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = cn.M(16.0f);
            textView.setVisibility(8);
            vj6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
