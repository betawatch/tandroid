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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x79 extends FrameLayout implements kvb {
    public final uc0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final ii2 e;
    private final Path f;
    public final Paint h;
    public final nvb n;
    public final int[] r;
    public boolean s;

    public x79(Context context, nvb nvbVar) {
        super(context);
        this.a = new uc0((nvb) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = nvbVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        qwb.X(textView, svb.G6, nvbVar);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 16.0f);
        boolean z = fg6.a0;
        addView(textView, n0f.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        qwb.X(textView2, svb.z6, nvbVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = fg6.a0;
        addView(textView2, n0f.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        ii2 ii2Var = new ii2(21, nvbVar, getContext());
        this.e = ii2Var;
        ii2Var.b(-1, svb.d6, svb.k7);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(3);
        addView(ii2Var, n0f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = fg6.a0 ? getMeasuredWidth() - ul.M(65.0f) : ul.M(9.0f);
        float M = ul.M(11.33f);
        float M2 = ul.M(56.0f);
        float M3 = ul.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(measuredWidth, M, M2, M3);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint V0 = svb.V0("paintDivider", this.n);
            if (V0 == null) {
                V0 = svb.j0;
            }
            canvas.drawRect(ul.M(fg6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - ul.M(fg6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(ul.O(1.66f));
        paint.setColor(svb.r1(0.85f, svb.w0(svb.z6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = fg6.a0 ? ul.O(29.66f) : getMeasuredWidth() - ul.O(24.33f);
        this.f.moveTo(O, measuredHeight - ul.O(5.66f));
        this.f.lineTo((ul.O(5.33f) * (fg6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, ul.O(5.66f) + measuredHeight);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            this.h.setColor(svb.r1(0.85f, svb.w0(svb.z6, this.n)));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
