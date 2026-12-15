// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z71 extends FrameLayout implements xxb {
    public float[] E;
    public final /* synthetic */ l81 F;
    public final jo a;
    public final TextView[] b;
    public final RectF c;
    public final oh6 d;
    public Float e;
    public Float f;
    public final gn h;
    public final gn n;
    public final gn r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z71(l81 l81Var, Context context) {
        super(context);
        this.F = l81Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new oh6();
        f73 f73Var = f73.h;
        this.h = new gn(450L, this, f73Var);
        this.n = new gn(450L, this, f73Var);
        this.r = new gn(450L, this, f73Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        jo joVar = new jo(context, false, false, false);
        this.a = joVar;
        joVar.b(0.35f, 350L, f73Var);
        joVar.setTypeface(bm.o());
        joVar.setTextSize(bm.M(20.0f));
        joVar.setText(ii6.M0(2131744376, null));
        joVar.setGravity(17);
        gzb.U(joVar, eyb.A6, null);
        addView(joVar, j3f.e(-2, 26, 49));
        int i = 0;
        while (i < 3) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(ii6.M0(2131744375, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(ii6.M0(2131744373, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(ii6.M0(2131744381, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            gzb.X(this.b[i], eyb.v6, null);
            addView(this.b[i], j3f.d(-2, -2.0f, 17, 0.0f, i == 2 ? 12.0f : -6.0f, 0.0f, 0.0f));
            i++;
        }
        this.d.g(eyb.v0(null, eyb.t8, false), eyb.p1(0.2f, eyb.v0(null, eyb.v6, false)));
        this.d.k(4.0f);
        this.d.setCallback(this);
    }

    public final void a(float f, float f2, Canvas canvas, Paint paint, RectF rectF) {
        Path path = this.y;
        if (path == null) {
            this.y = new Path();
        } else {
            path.rewind();
        }
        float[] fArr = this.E;
        if (fArr == null) {
            fArr = new float[8];
            this.E = fArr;
        }
        fArr[7] = f;
        fArr[6] = f;
        fArr[1] = f;
        fArr[0] = f;
        fArr[5] = f2;
        fArr[4] = f2;
        fArr[3] = f2;
        fArr[2] = f2;
        this.y.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.y, paint);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.t8));
    }

    public final void b(float f, float f2, boolean z) {
        this.a.setText(z ? ii6.M0(2131744376, null) : ii6.M0(2131744382, null));
        if (z) {
            TextView[] textViewArr = this.b;
            if (f < 0.01f) {
                textViewArr[1].setText(ii6.a0(null, null, 2131744372, l81.m0(f)));
            } else {
                textViewArr[1].setText(ii6.a0(null, null, 2131744373, l81.m0(f)));
            }
            c(1);
        } else {
            c(2);
        }
        this.e = Float.valueOf(f);
        this.f = Float.valueOf(f2);
        invalidate();
    }

    public final void c(int i) {
        boolean z = System.currentTimeMillis() - this.F.b0 > 40;
        TextView[] textViewArr = this.b;
        d(textViewArr[0], i == 0, z);
        d(textViewArr[1], i == 1, z);
        d(textViewArr[2], i == 2, z);
    }

    public final void d(TextView textView, boolean z, boolean z2) {
        if (textView == null) {
            return;
        }
        if (textView.getParent() == null) {
            z2 = false;
        }
        textView.animate().setListener(null).cancel();
        final byte b = 1;
        if (!z2) {
            textView.setVisibility(z ? (byte) 0 : (byte) 4);
            textView.setTag(z ? 1 : null);
            textView.setAlpha(z ? 1.0f : 0.0f);
            textView.setTranslationY(z ? 0.0f : bm.M(8.0f));
            invalidate();
            return;
        }
        if (!z) {
            textView.animate().alpha(0.0f).translationY(bm.M(8.0f)).setListener(new gj4(textView)).setInterpolator(f73.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: y71
                public final /* synthetic */ z71 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = b;
                    z71 z71Var = this.b;
                    switch (b2) {
                        case 0:
                            z71Var.invalidate();
                            break;
                        default:
                            z71Var.invalidate();
                            break;
                    }
                }
            }).start();
            return;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
            textView.setTranslationY(bm.M(8.0f));
        }
        textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(f73.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: y71
            public final /* synthetic */ z71 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                z71 z71Var = this.b;
                switch (b2) {
                    case 0:
                        z71Var.invalidate();
                        break;
                    default:
                        z71Var.invalidate();
                        break;
                }
            }
        }).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        int i;
        float alpha = 1.0f - this.b[2].getAlpha();
        float e = this.r.e(false, this.e == null ? 1.0f : 0.0f);
        Float f = this.e;
        float floatValue = f == null ? 0.0f : f.floatValue();
        gn gnVar = this.h;
        float e2 = gnVar.e(false, floatValue);
        Float f2 = this.f;
        float e3 = this.n.e(false, f2 == null ? 0.0f : f2.floatValue());
        int i2 = eyb.t8;
        int v0 = eyb.v0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(v0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = bm.P;
        RectF rectF3 = this.c;
        float f3 = 1.0f - e;
        rectF2.set(Math.max((Math.max(bm.M(4.0f), rectF3.width() * e3) * f3) + rectF3.left, (Math.max(bm.M(4.0f), rectF3.width() * e2) * f3) + rectF3.left) + bm.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left >= rectF2.right || rectF2.width() <= bm.M(3.0f)) {
            rectF = rectF3;
        } else {
            rectF = rectF3;
            a(bm.M(bm.X1(e, 1, 2)), bm.M(2.0f), canvas, paint, rectF2);
        }
        oh6 oh6Var = this.d;
        oh6Var.f(rectF);
        oh6Var.setAlpha((int) (255.0f * alpha * e));
        oh6Var.draw(canvas);
        int i3 = eyb.b7;
        int f4 = hp2.f(0.75f, eyb.v0(null, i3, false), eyb.v0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f4);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(bm.M(4.0f), rectF.width() * e2) * f3) + rectF.left + bm.M(1.0f), rectF.top, (Math.max(bm.M(4.0f), rectF.width() * e3) * f3) + rectF.left, rectF.bottom);
        if (rectF2.width() > bm.M(3.0f)) {
            i = i3;
            a(bm.M(1.0f), bm.M(e3 > 0.97f ? 2.0f : 1.0f), canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int v02 = eyb.v0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(v02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f5 = rectF.left;
        rectF2.set(f5, rectF.top, (Math.max(bm.M(4.0f), rectF.width() * e2) * f3) + f5, rectF.bottom);
        a(bm.M(2.0f), bm.M(e2 > 0.97f ? 2.0f : 1.0f), canvas, paint3, rectF2);
        if (e > 0.0f || gnVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(bm.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        int M = bm.M(72.0f);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i3 >= textViewArr.length) {
                setMeasuredDimension(size, M + i4);
                this.c.set((size - min) / 2.0f, r8 - bm.M(30.0f), (size + min) / 2.0f, r8 - bm.M(26.0f));
                return;
            }
            i4 = Math.max(i4, textViewArr[i3].getMeasuredHeight() - (i3 == 2 ? bm.M(16.0f) : 0));
            i3++;
        }
    }

    @Override // xxb
    public final void updateColors() {
        try {
            oh6 oh6Var = this.d;
            if (oh6Var != null) {
                oh6Var.g(eyb.v0(null, eyb.t8, false), eyb.p1(0.2f, eyb.v0(null, eyb.v6, false)));
                invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
