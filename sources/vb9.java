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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vb9 extends FrameLayout implements h0c {
    public final ad0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final yi2 e;
    private final Path f;
    public final Paint h;
    public final k0c n;
    public final int[] r;
    public boolean s;

    public vb9(Context context, k0c k0cVar) {
        super(context);
        this.a = new ad0((k0c) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = k0cVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        r1c.X(textView, p0c.A6, k0cVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = wi6.a0;
        addView(textView, n6f.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        r1c.X(textView2, p0c.t6, k0cVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = wi6.a0;
        addView(textView2, n6f.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        yi2 yi2Var = new yi2(21, k0cVar, getContext());
        this.e = yi2Var;
        yi2Var.b(-1, p0c.X5, p0c.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, n6f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = wi6.a0 ? getMeasuredWidth() - bm.M(65.0f) : bm.M(9.0f);
        float M = bm.M(11.33f);
        float M2 = bm.M(56.0f);
        float M3 = bm.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint U0 = p0c.U0(this.n);
            if (U0 == null) {
                U0 = p0c.h0;
            }
            canvas.drawRect(bm.M(wi6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - bm.M(wi6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(bm.O(1.66f));
        paint.setColor(p0c.p1(0.85f, p0c.u0(p0c.t6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = wi6.a0 ? bm.O(29.66f) : getMeasuredWidth() - bm.O(24.33f);
        this.f.moveTo(O, measuredHeight - bm.O(5.66f));
        this.f.lineTo((bm.O(5.33f) * (wi6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, bm.O(5.66f) + measuredHeight);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.h.setColor(p0c.p1(0.85f, p0c.u0(p0c.t6, this.n)));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
