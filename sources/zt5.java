// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zt5 extends HorizontalScrollView {
    public static final RectF w = new RectF();
    public final bqd a;
    public final go b;
    public final go c;
    public final LinearLayout d;
    public final Paint e;
    public final TextPaint f;
    public boolean h;
    public int n;
    private final Path r;
    private final Path s;

    public zt5(Context context, bqd bqdVar) {
        super(context);
        final byte b = 1;
        this.e = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.r = new Path();
        this.s = new Path();
        this.a = bqdVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        final byte b2 = 0;
        linearLayout.setLayerType(0, null);
        linearLayout.setOrientation(0);
        addView(linearLayout, hyg.x(-1, -1, 8388611));
        textPaint.setTextSize(an.M(13.0f));
        textPaint.setTypeface(an.o());
        go goVar = new go(new Runnable(this) { // from class: yt5
            public final /* synthetic */ zt5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                zt5 zt5Var = this.b;
                switch (b3) {
                    case 0:
                        zt5Var.invalidate();
                        LinearLayout linearLayout2 = zt5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                    default:
                        zt5Var.invalidate();
                        LinearLayout linearLayout3 = zt5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                }
            }
        });
        this.b = goVar;
        goVar.g = 180L;
        go goVar2 = new go(new Runnable(this) { // from class: yt5
            public final /* synthetic */ zt5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                int i = 0;
                zt5 zt5Var = this.b;
                switch (b3) {
                    case 0:
                        zt5Var.invalidate();
                        LinearLayout linearLayout2 = zt5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                    default:
                        zt5Var.invalidate();
                        LinearLayout linearLayout3 = zt5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                }
            }
        });
        this.c = goVar2;
        goVar2.g = 180L;
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
    }

    public final void a(int i, boolean z) {
        this.n = i;
        LinearLayout linearLayout = this.d;
        boolean z2 = !z;
        this.b.f(z2, linearLayout.getChildAt(i).getLeft());
        this.c.f(z2, linearLayout.getChildAt(i).getRight());
    }

    public final void b(ArrayList arrayList, fs7 fs7Var) {
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            CharSequence charSequence = (CharSequence) arrayList.get(i);
            wb wbVar = new wb(getContext(), (byte) 16);
            wbVar.setDrawingCacheEnabled(false);
            wbVar.setOnClickListener(new vf((Object) this, i, (Object) fs7Var, (byte) 8));
            wbVar.setPadding(an.M(12.0f), an.M(5.0f), an.M(12.0f), an.M(5.0f));
            LinearLayout.LayoutParams o = hyg.o(-2, -2);
            if (i < arrayList.size() - 1) {
                o.rightMargin = an.M(4.0f);
            }
            wbVar.b = new vmd(charSequence, this.f);
            linearLayout.addView(wbVar, o);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float c = this.b.c();
        float c2 = this.c.c();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = w;
        rectF.set(c, 0.0f, c2, measuredHeight);
        this.r.rewind();
        Path path = this.r;
        float M = an.M(13.0f);
        float M2 = an.M(13.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, M, M2, direction);
        this.r.close();
        this.s.rewind();
        Path path2 = this.s;
        LinearLayout linearLayout = this.d;
        path2.addRect(0.0f, 0.0f, linearLayout.getMeasuredWidth(), getMeasuredHeight(), direction);
        this.s.addRoundRect(rectF, an.M(13.0f), an.M(13.0f), Path.Direction.CCW);
        this.s.close();
        boolean z = this.h;
        bqd bqdVar = this.a;
        int q1 = z ? fqd.q1(0.1f, fqd.u0(fqd.xi, bqdVar)) : fqd.u0(fqd.s6, bqdVar) & 520093695;
        Paint paint = this.e;
        paint.setColor(q1);
        canvas.drawPath(this.r, paint);
        int u0 = fqd.u0(fqd.s6, bqdVar);
        TextPaint textPaint = this.f;
        textPaint.setColor(u0);
        canvas.save();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
        textPaint.setColor(this.h ? fqd.u0(fqd.xi, bqdVar) : fqd.u0(fqd.S8, bqdVar));
        canvas.save();
        canvas.clipPath(this.r);
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            View childAt = linearLayout.getChildAt(i);
            if (rectF.right >= childAt.getLeft() && rectF.left <= childAt.getRight()) {
                canvas.save();
                canvas.translate(childAt.getLeft(), childAt.getTop());
                childAt.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a(this.n, false);
    }

    public void setAccent(boolean z) {
        this.h = z;
    }
}
