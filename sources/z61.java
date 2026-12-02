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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class z61 extends FrameLayout implements xsb {
    public float[] E;
    public final /* synthetic */ l71 F;
    public final hn a;
    public final TextView[] b;
    public final RectF c;
    public final ae6 d;
    public Float e;
    public Float f;
    public final lm h;
    public final lm n;
    public final lm r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z61(l71 l71Var, Context context) {
        super(context);
        this.F = l71Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new ae6();
        q53 q53Var = q53.h;
        this.h = new lm(450L, this, q53Var);
        this.n = new lm(450L, this, q53Var);
        this.r = new lm(450L, this, q53Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        hn hnVar = new hn(context, false, false, false);
        this.a = hnVar;
        hnVar.b(0.35f, 350L, q53Var);
        hnVar.setTypeface(gl.o());
        hnVar.setTextSize(gl.M(20.0f));
        hnVar.setText(ue6.M0(2131744460, null));
        hnVar.setGravity(17);
        cub.U(hnVar, etb.G6, null);
        addView(hnVar, vxe.e(-2, 26, 49));
        int i = 0;
        while (i < 3) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(ue6.M0(2131744459, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(ue6.M0(2131744457, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(ue6.M0(2131744465, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            cub.X(this.b[i], etb.B6, null);
            addView(this.b[i], vxe.d(-2, -2.0f, 17, 0.0f, i == 2 ? 12.0f : -6.0f, 0.0f, 0.0f));
            i++;
        }
        this.d.f(etb.w0(null, etb.z8, false), etb.p1(0.2f, etb.w0(null, etb.B6, false)));
        this.d.j(4.0f);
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

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.z8));
    }

    public final void b(float f, float f2, boolean z) {
        this.a.setText(z ? ue6.M0(2131744460, null) : ue6.M0(2131744466, null));
        if (z) {
            TextView[] textViewArr = this.b;
            if (f < 0.01f) {
                textViewArr[1].setText(ue6.a0(null, null, 2131744456, l71.l0(f)));
            } else {
                textViewArr[1].setText(ue6.a0(null, null, 2131744457, l71.l0(f)));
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
            textView.setTranslationY(z ? 0.0f : gl.M(8.0f));
            invalidate();
            return;
        }
        if (!z) {
            textView.animate().alpha(0.0f).translationY(gl.M(8.0f)).setListener(new eh4(textView)).setInterpolator(q53.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: y61
                public final /* synthetic */ z61 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = b;
                    z61 z61Var = this.b;
                    switch (b2) {
                        case 0:
                            z61Var.invalidate();
                            break;
                        default:
                            z61Var.invalidate();
                            break;
                    }
                }
            }).start();
            return;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
            textView.setTranslationY(gl.M(8.0f));
        }
        textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(q53.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: y61
            public final /* synthetic */ z61 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                z61 z61Var = this.b;
                switch (b2) {
                    case 0:
                        z61Var.invalidate();
                        break;
                    default:
                        z61Var.invalidate();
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
        lm lmVar = this.h;
        float e2 = lmVar.e(false, floatValue);
        Float f2 = this.f;
        float e3 = this.n.e(false, f2 == null ? 0.0f : f2.floatValue());
        int i2 = etb.z8;
        int w0 = etb.w0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(w0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = gl.P;
        RectF rectF3 = this.c;
        float f3 = 1.0f - e;
        rectF2.set(Math.max((Math.max(gl.M(4.0f), rectF3.width() * e3) * f3) + rectF3.left, (Math.max(gl.M(4.0f), rectF3.width() * e2) * f3) + rectF3.left) + gl.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left >= rectF2.right || rectF2.width() <= gl.M(3.0f)) {
            rectF = rectF3;
        } else {
            rectF = rectF3;
            a(gl.M(gl.V1(e, 1, 2)), gl.M(2.0f), canvas, paint, rectF2);
        }
        ae6 ae6Var = this.d;
        ae6Var.e(rectF);
        ae6Var.setAlpha((int) (255.0f * alpha * e));
        ae6Var.draw(canvas);
        int i3 = etb.h7;
        int f4 = yn2.f(0.75f, etb.w0(null, i3, false), etb.w0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f4);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(gl.M(4.0f), rectF.width() * e2) * f3) + rectF.left + gl.M(1.0f), rectF.top, (Math.max(gl.M(4.0f), rectF.width() * e3) * f3) + rectF.left, rectF.bottom);
        if (rectF2.width() > gl.M(3.0f)) {
            i = i3;
            a(gl.M(1.0f), gl.M(e3 > 0.97f ? 2.0f : 1.0f), canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int w02 = etb.w0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(w02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f5 = rectF.left;
        rectF2.set(f5, rectF.top, (Math.max(gl.M(4.0f), rectF.width() * e2) * f3) + f5, rectF.bottom);
        a(gl.M(2.0f), gl.M(e2 > 0.97f ? 2.0f : 1.0f), canvas, paint3, rectF2);
        if (e > 0.0f || lmVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(gl.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        int M = gl.M(72.0f);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i3 >= textViewArr.length) {
                setMeasuredDimension(size, M + i4);
                this.c.set((size - min) / 2.0f, r8 - gl.M(30.0f), (size + min) / 2.0f, r8 - gl.M(26.0f));
                return;
            }
            i4 = Math.max(i4, textViewArr[i3].getMeasuredHeight() - (i3 == 2 ? gl.M(16.0f) : 0));
            i3++;
        }
    }

    @Override // xsb
    public final void updateColors() {
        try {
            ae6 ae6Var = this.d;
            if (ae6Var != null) {
                ae6Var.f(etb.w0(null, etb.z8, false), etb.p1(0.2f, etb.w0(null, etb.B6, false)));
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
