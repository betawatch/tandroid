// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w59 extends FrameLayout implements tue {
    public final nd0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final xg2 e;
    private final Path f;
    public final Paint h;
    public final wue n;
    public final int[] r;
    public boolean s;

    public w59(Context context, wue wueVar) {
        super(context);
        this.a = new nd0((wue) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = wueVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        bwe.X(textView, ave.A6, wueVar);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = rf6.a0;
        addView(textView, g2i.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        bwe.X(textView2, ave.t6, wueVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = rf6.a0;
        addView(textView2, g2i.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        xg2 xg2Var = new xg2(21, wueVar, getContext());
        this.e = xg2Var;
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        addView(xg2Var, g2i.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = rf6.a0 ? getMeasuredWidth() - pm.M(65.0f) : pm.M(9.0f);
        float M = pm.M(11.33f);
        float M2 = pm.M(56.0f);
        float M3 = pm.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint V0 = ave.V0(this.n);
            if (V0 == null) {
                V0 = ave.h0;
            }
            canvas.drawRect(pm.M(rf6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - pm.M(rf6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(pm.O(1.66f));
        paint.setColor(ave.q1(0.85f, ave.u0(ave.t6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = rf6.a0 ? pm.O(29.66f) : getMeasuredWidth() - pm.O(24.33f);
        this.f.moveTo(O, measuredHeight - pm.O(5.66f));
        this.f.lineTo((pm.O(5.33f) * (rf6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, pm.O(5.66f) + measuredHeight);
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.h.setColor(ave.q1(0.85f, ave.u0(ave.t6, this.n)));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
