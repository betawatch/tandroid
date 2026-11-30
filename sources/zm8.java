// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zm8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final s76 c;
    public LinearLayout d;
    public final sw7 e;
    public final ViewGroup f;
    public boolean h;
    public final /* synthetic */ an8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, zm8] */
    /* JADX WARN: Type inference failed for: r15v10, types: [io8] */
    /* JADX WARN: Type inference failed for: r15v9, types: [nm8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [pic] */
    public zm8(an8 an8Var, Context context, int i) {
        super(context);
        lg0 lg0Var;
        this.n = an8Var;
        byte b = 1;
        setOrientation(1);
        xn8 xn8Var = (xn8) an8Var.n1.get(i);
        byte b2 = xn8Var.a;
        byte b3 = 0;
        if (b2 == 0) {
            lg0 bq3Var = new bq3(context, an8Var.J0);
            bq3Var.b.setOnScrollListener(new tm8(an8Var, b));
            lg0Var = bq3Var;
        } else if (b2 == 14 || b2 == 28) {
            lg0 v94Var = new v94(b2 == 28 ? 1 : 0, an8Var.J0, context);
            v94Var.b.setOnScrollListener(new tm8(an8Var, b3));
            lg0Var = v94Var;
        } else {
            lg0Var = b2 == 5 ? new um8(context, an8Var.a) : b2 == 10 ? new nm8(context, an8Var.J0) : new pic(context, an8Var.w1, an8Var.a, xn8Var.a, an8Var.J0);
        }
        this.f = lg0Var;
        addView(lg0Var);
        this.e = lg0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i2 = pqb.j5;
        me4.w(textView, i2, an8Var.J0, 1, 20.0f);
        addView(textView, que.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        s76 s76Var = new s76(context, null);
        this.c = s76Var;
        s76Var.setGravity(1);
        s76Var.setTextSize(1, 15.0f);
        nrb.X(s76Var, i2, an8Var.J0);
        if (!an8Var.y1) {
            s76Var.setLines(2);
        }
        addView(s76Var, que.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.f) {
            return super.drawChild(canvas, view, j);
        }
        if (view instanceof lg0) {
            setTranslationY(0.0f);
            return super.drawChild(canvas, view, j);
        }
        setTranslationY(this.n.F1);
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
        boolean z = viewGroup instanceof lg0;
        an8 an8Var = this.n;
        if (z) {
            ((lg0) viewGroup).setTopOffset(an8Var.F1);
        }
        viewGroup.getLayoutParams().height = an8Var.t1;
        s76 s76Var = this.c;
        s76Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = gl.M(16.0f);
            textView.setVisibility(8);
            s76Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
