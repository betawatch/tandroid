// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class wp0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final tm c;
    public final sl d;
    public wp e;
    public final up0[] f;
    public up0 h;
    public qic n;
    public Runnable r;

    public wp0(Context context, stb stbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        j63 j63Var = j63.h;
        this.c = new tm(this, 0L, 320L, j63Var);
        this.d = new sl(this, 320L, j63Var, 0);
        wp wpVar = new wp((byte) 2, false);
        wpVar.c = new vp0();
        wpVar.d = new vp0();
        this.e = wpVar;
        this.f = new up0[]{new up0(this), new up0(this)};
        setWillNotDraw(false);
        paint2.setColor(xtb.p1(0.1f, -16777216));
        wp wpVar2 = this.e;
        int v0 = xtb.v0(xtb.d6, stbVar);
        wpVar2.b = v0;
        paint.setColor(v0);
    }

    public static void b(tn tnVar, vp0 vp0Var, boolean z) {
        tnVar.a();
        if (vp0Var.f == 0) {
            tnVar.t(vp0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) vp0Var.e);
        spannableStringBuilder.setSpan(new om(vp0Var.f, 1.4f, tnVar.a.getFontMetricsInt()), 0, 1, 33);
        tnVar.t(spannableStringBuilder, z, true);
    }

    public final up0 a(float f, float f2) {
        int i = 0;
        while (true) {
            up0[] up0VarArr = this.f;
            if (i >= up0VarArr.length) {
                return null;
            }
            wp wpVar = this.e;
            vp0 vp0Var = (vp0) (i == 0 ? wpVar.c : wpVar.d);
            if (up0VarArr[i].a.contains(f, f2) && vp0Var.a && vp0Var.b) {
                return up0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gf1 gf1Var;
        float f;
        float e;
        sj2 sj2Var;
        float f2;
        float e2;
        float e3;
        float f3;
        wp0 wp0Var;
        eg0 eg0Var;
        int i;
        wp0 wp0Var2 = this;
        float height = wp0Var2.getHeight() - wp0Var2.c.e(false, wp0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, wp0Var2.getWidth(), height, wp0Var2.b);
        int a = wp0Var2.d.a(wp0Var2.e.b, false);
        Paint paint = wp0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, wp0Var2.getWidth(), wp0Var2.getHeight(), paint);
        float f4 = height;
        String str = ((vp0) wp0Var2.e.d).i;
        up0[] up0VarArr = wp0Var2.f;
        int i2 = 1;
        int i3 = up0VarArr[1].b.c < up0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            up0 up0Var = up0VarArr[i4];
            wp wpVar = wp0Var2.e;
            vp0 vp0Var = (vp0) (i4 == 0 ? wpVar.c : wpVar.d);
            tm tmVar = up0Var.b;
            gf1 gf1Var2 = up0Var.p;
            Paint paint2 = up0Var.k;
            eg0 eg0Var2 = up0Var.n;
            sj2 sj2Var2 = up0Var.o;
            sl slVar = up0Var.g;
            tn tnVar = up0Var.l;
            up0[] up0VarArr2 = up0VarArr;
            RectF rectF = up0Var.a;
            float f5 = f4;
            float d = tmVar.d(vp0Var.a);
            boolean z = vp0Var.a;
            int i5 = i3;
            tm tmVar2 = up0Var.c;
            int i6 = i4;
            if (z) {
                wp wpVar2 = wp0Var2.e;
                gf1Var = gf1Var2;
                if (((vp0) wpVar2.d).a && ((vp0) wpVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                e = tmVar2.e(false, f);
            } else {
                e = tmVar2.c;
                gf1Var = gf1Var2;
            }
            boolean z2 = vp0Var.a;
            tm tmVar3 = up0Var.d;
            if (z2) {
                wp wpVar3 = wp0Var2.e;
                sj2Var = sj2Var2;
                if (((vp0) wpVar3.d).a && ((vp0) wpVar3.c).a) {
                    f2 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f2 = 0.0f;
                }
                e2 = tmVar3.e(false, f2);
            } else {
                e2 = tmVar3.c;
                sj2Var = sj2Var2;
            }
            boolean z3 = vp0Var.a;
            tm tmVar4 = up0Var.e;
            if (z3) {
                wp wpVar4 = wp0Var2.e;
                e3 = tmVar4.e(false, (((vp0) wpVar4.d).a && ((vp0) wpVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                e3 = tmVar4.c;
            }
            float S1 = ol.S1((getWidth() - ol.M(26.0f)) / 2.0f, getWidth() - ol.M(16.0f), e3);
            float M = ol.M(44.0f);
            float f6 = S1 / 2.0f;
            float S12 = ol.S1(ol.M(8.0f), ((getWidth() - ol.M(26.0f)) / 2.0f) + ol.M(18.0f), e) + f6;
            float f7 = M / 2.0f;
            float V1 = f5 + ol.V1(e2, ol.M(7.0f), ol.M(58.0f)) + f7;
            rectF.set(S12 - f6, V1 - f7, f6 + S12, f7 + V1);
            float d2 = up0Var.h.d(vp0Var.c);
            float d3 = up0Var.i.d(vp0Var.d);
            canvas.save();
            float S13 = ol.S1(0.7f, 1.0f, d) * up0Var.j.a(0.02f);
            canvas.scale(S13, S13, S12, V1);
            paint2.setColor(xtb.p1(d, up0Var.f.a(vp0Var.g, false)));
            canvas.drawRoundRect(rectF, ol.M(9.0f), ol.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f8 = 1.0f - d2;
                float S14 = ol.S1(0.75f, 1.0f, f8);
                canvas.scale(S14, S14, S12, V1);
                canvas.translate(0.0f, ol.M(-10.0f) * d2);
                float f9 = f8 * d;
                int p1 = xtb.p1(f9, slVar.a(vp0Var.h, false));
                if (tnVar.a0 != p1) {
                    tnVar.a0 = p1;
                    tnVar.b0 = new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN);
                }
                tnVar.u(xtb.p1(f9, slVar.a(vp0Var.h, false)));
                tnVar.p(rectF);
                tnVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float S15 = ol.S1(0.75f, 1.0f, d2);
                canvas.scale(S15, S15, S12, V1);
                canvas.translate(0.0f, (1.0f - d2) * ol.M(10.0f));
                sj2 sj2Var3 = sj2Var;
                sj2Var3.b(xtb.p1(d2 * d, slVar.a(vp0Var.h, false)));
                sj2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                sj2Var3.draw(canvas);
                canvas.restore();
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
            if (d3 > f3) {
                int p12 = xtb.p1(d * d3, slVar.a(vp0Var.h, false));
                gf1 gf1Var3 = gf1Var;
                gf1Var3.b(p12, 64);
                wp0Var = this;
                gf1Var3.a(ol.M(8.0f), canvas, rectF, wp0Var);
            } else {
                wp0Var = this;
            }
            if (up0Var.m != xtb.p1(0.15f, vp0Var.h)) {
                int p13 = xtb.p1(0.15f, vp0Var.h);
                up0Var.m = p13;
                eg0Var = eg0Var2;
                i = 1;
                xtb.F1(eg0Var, p13, true);
            } else {
                eg0Var = eg0Var2;
                i = 1;
            }
            eg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            eg0Var.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            wp0Var2 = wp0Var;
            i2 = i;
            up0VarArr = up0VarArr2;
            f4 = f5;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        wp wpVar = this.e;
        boolean z = ((vp0) wpVar.c).a;
        int i = (z || ((vp0) wpVar.d).a) ? 1 : 0;
        if (z) {
            vp0 vp0Var = (vp0) wpVar.d;
            if (vp0Var.a && ("top".equalsIgnoreCase(vp0Var.i) || "bottom".equalsIgnoreCase(((vp0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        return i == 1 ? ol.M(58.0f) : ol.M(109.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), op8.E(109.0f, 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qic qicVar;
        if (motionEvent.getAction() == 0) {
            up0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                up0 a2 = a(motionEvent.getX(), motionEvent.getY());
                up0 up0Var = this.h;
                if (a2 == up0Var && (qicVar = this.n) != null) {
                    qicVar.a(Boolean.valueOf(up0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(qic qicVar) {
        this.n = qicVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        up0[] up0VarArr = this.f;
        up0 up0Var = up0VarArr[0];
        if (up0Var.n != drawable && up0Var.o != drawable) {
            up0 up0Var2 = up0VarArr[1];
            if (up0Var2.n != drawable && up0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
