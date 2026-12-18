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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vg9 extends FrameLayout implements c6c {
    public final ld0 a;
    public final ImageReceiver b;
    public final TextView c;
    public final TextView d;
    public final ck2 e;
    private final Path f;
    public final Paint h;
    public final f6c n;
    public final int[] r;
    public boolean s;

    public vg9(Context context, f6c f6cVar) {
        super(context);
        this.a = new ld0((f6c) null);
        this.b = new ImageReceiver(this);
        this.f = new Path();
        this.h = new Paint(1);
        this.r = new int[1];
        this.n = f6cVar;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        m7c.X(textView, j6c.A6, f6cVar);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 16.0f);
        boolean z = on6.a0;
        addView(textView, zdf.d(-1, -2.0f, 7, z ? 40.0f : 78.0f, 10.33f, z ? 78.0f : 40.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setLines(2);
        textView2.setEllipsize(truncateAt);
        m7c.X(textView2, j6c.t6, f6cVar);
        textView2.setTextSize(1, 15.0f);
        boolean z2 = on6.a0;
        addView(textView2, zdf.d(-1, -2.0f, 7, z2 ? 40.0f : 78.0f, 32.0f, z2 ? 78.0f : 40.0f, 0.0f));
        ck2 ck2Var = new ck2(21, f6cVar, getContext());
        this.e = ck2Var;
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(3);
        addView(ck2Var, zdf.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = on6.a0 ? getMeasuredWidth() - cm.M(65.0f) : cm.M(9.0f);
        float M = cm.M(11.33f);
        float M2 = cm.M(56.0f);
        float M3 = cm.M(56.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(measuredWidth, M, M2, M3);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        canvas.drawPath(this.f, this.h);
        if (this.s) {
            Paint T0 = j6c.T0(this.n);
            if (T0 == null) {
                T0 = j6c.h0;
            }
            canvas.drawRect(cm.M(on6.a0 ? 0.0f : 78.0f), getMeasuredHeight() - 1, getWidth() - cm.M(on6.a0 ? 78.0f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(78.0f) + (this.s ? 1 : 0), TLObject.FLAG_30));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.h;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cm.O(1.66f));
        paint.setColor(j6c.p1(0.85f, j6c.u0(j6c.t6, this.n)));
        this.f.rewind();
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float O = on6.a0 ? cm.O(29.66f) : getMeasuredWidth() - cm.O(24.33f);
        this.f.moveTo(O, measuredHeight - cm.O(5.66f));
        this.f.lineTo((cm.O(5.33f) * (on6.a0 ? -1 : 1)) + O, measuredHeight);
        this.f.lineTo(O, cm.O(5.66f) + measuredHeight);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.h.setColor(j6c.p1(0.85f, j6c.u0(j6c.t6, this.n)));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
