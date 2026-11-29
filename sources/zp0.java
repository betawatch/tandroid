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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class zp0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final mn c;
    public final lm d;
    public kq e;
    public final xp0[] f;
    public xp0 h;
    public rfc n;
    public Runnable r;

    public zp0(Context context, wqb wqbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        r53 r53Var = r53.h;
        this.c = new mn(this, 0L, 320L, r53Var);
        this.d = new lm(this, 320L, r53Var, 0);
        kq kqVar = new kq((byte) 2, false);
        kqVar.c = new yp0();
        kqVar.d = new yp0();
        this.e = kqVar;
        this.f = new xp0[]{new xp0(this), new xp0(this)};
        setWillNotDraw(false);
        paint2.setColor(brb.p1(0.1f, -16777216));
        kq kqVar2 = this.e;
        int v0 = brb.v0(brb.d6, wqbVar);
        kqVar2.b = v0;
        paint.setColor(v0);
    }

    public static void b(io ioVar, yp0 yp0Var, boolean z) {
        ioVar.a();
        if (yp0Var.f == 0) {
            ioVar.t(yp0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) yp0Var.e);
        spannableStringBuilder.setSpan(new hn(yp0Var.f, 1.4f, ioVar.a.getFontMetricsInt()), 0, 1, 33);
        ioVar.t(spannableStringBuilder, z, true);
    }

    public final xp0 a(float f, float f2) {
        int i = 0;
        while (true) {
            xp0[] xp0VarArr = this.f;
            if (i >= xp0VarArr.length) {
                return null;
            }
            kq kqVar = this.e;
            yp0 yp0Var = (yp0) (i == 0 ? kqVar.c : kqVar.d);
            if (xp0VarArr[i].a.contains(f, f2) && yp0Var.a && yp0Var.b) {
                return xp0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ff1 ff1Var;
        float f;
        float e;
        kj2 kj2Var;
        float f2;
        float e2;
        float e3;
        float f3;
        zp0 zp0Var;
        hg0 hg0Var;
        int i;
        zp0 zp0Var2 = this;
        float height = zp0Var2.getHeight() - zp0Var2.c.e(false, zp0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, zp0Var2.getWidth(), height, zp0Var2.b);
        int a = zp0Var2.d.a(zp0Var2.e.b, false);
        Paint paint = zp0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, zp0Var2.getWidth(), zp0Var2.getHeight(), paint);
        float f4 = height;
        String str = ((yp0) zp0Var2.e.d).i;
        xp0[] xp0VarArr = zp0Var2.f;
        int i2 = 1;
        int i3 = xp0VarArr[1].b.c < xp0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            xp0 xp0Var = xp0VarArr[i4];
            kq kqVar = zp0Var2.e;
            yp0 yp0Var = (yp0) (i4 == 0 ? kqVar.c : kqVar.d);
            mn mnVar = xp0Var.b;
            ff1 ff1Var2 = xp0Var.p;
            Paint paint2 = xp0Var.k;
            hg0 hg0Var2 = xp0Var.n;
            kj2 kj2Var2 = xp0Var.o;
            lm lmVar = xp0Var.g;
            io ioVar = xp0Var.l;
            xp0[] xp0VarArr2 = xp0VarArr;
            RectF rectF = xp0Var.a;
            float f5 = f4;
            float d = mnVar.d(yp0Var.a);
            boolean z = yp0Var.a;
            int i5 = i3;
            mn mnVar2 = xp0Var.c;
            int i6 = i4;
            if (z) {
                kq kqVar2 = zp0Var2.e;
                ff1Var = ff1Var2;
                if (((yp0) kqVar2.d).a && ((yp0) kqVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                e = mnVar2.e(false, f);
            } else {
                e = mnVar2.c;
                ff1Var = ff1Var2;
            }
            boolean z2 = yp0Var.a;
            mn mnVar3 = xp0Var.d;
            if (z2) {
                kq kqVar3 = zp0Var2.e;
                kj2Var = kj2Var2;
                if (((yp0) kqVar3.d).a && ((yp0) kqVar3.c).a) {
                    f2 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f2 = 0.0f;
                }
                e2 = mnVar3.e(false, f2);
            } else {
                e2 = mnVar3.c;
                kj2Var = kj2Var2;
            }
            boolean z3 = yp0Var.a;
            mn mnVar4 = xp0Var.e;
            if (z3) {
                kq kqVar4 = zp0Var2.e;
                e3 = mnVar4.e(false, (((yp0) kqVar4.d).a && ((yp0) kqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                e3 = mnVar4.c;
            }
            float R1 = hm.R1((getWidth() - hm.L(26.0f)) / 2.0f, getWidth() - hm.L(16.0f), e3);
            float L = hm.L(44.0f);
            float f6 = R1 / 2.0f;
            float R12 = hm.R1(hm.L(8.0f), ((getWidth() - hm.L(26.0f)) / 2.0f) + hm.L(18.0f), e) + f6;
            float f7 = L / 2.0f;
            float U1 = f5 + hm.U1(e2, hm.L(7.0f), hm.L(58.0f)) + f7;
            rectF.set(R12 - f6, U1 - f7, f6 + R12, f7 + U1);
            float d2 = xp0Var.h.d(yp0Var.c);
            float d3 = xp0Var.i.d(yp0Var.d);
            canvas.save();
            float R13 = hm.R1(0.7f, 1.0f, d) * xp0Var.j.a(0.02f);
            canvas.scale(R13, R13, R12, U1);
            paint2.setColor(brb.p1(d, xp0Var.f.a(yp0Var.g, false)));
            canvas.drawRoundRect(rectF, hm.L(9.0f), hm.L(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f8 = 1.0f - d2;
                float R14 = hm.R1(0.75f, 1.0f, f8);
                canvas.scale(R14, R14, R12, U1);
                canvas.translate(0.0f, hm.L(-10.0f) * d2);
                float f9 = f8 * d;
                int p1 = brb.p1(f9, lmVar.a(yp0Var.h, false));
                if (ioVar.a0 != p1) {
                    ioVar.a0 = p1;
                    ioVar.b0 = new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN);
                }
                ioVar.u(brb.p1(f9, lmVar.a(yp0Var.h, false)));
                ioVar.p(rectF);
                ioVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float R15 = hm.R1(0.75f, 1.0f, d2);
                canvas.scale(R15, R15, R12, U1);
                canvas.translate(0.0f, (1.0f - d2) * hm.L(10.0f));
                kj2 kj2Var3 = kj2Var;
                kj2Var3.b(brb.p1(d2 * d, lmVar.a(yp0Var.h, false)));
                kj2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                kj2Var3.draw(canvas);
                canvas.restore();
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
            if (d3 > f3) {
                int p12 = brb.p1(d * d3, lmVar.a(yp0Var.h, false));
                ff1 ff1Var3 = ff1Var;
                ff1Var3.b(p12, 64);
                zp0Var = this;
                ff1Var3.a(hm.L(8.0f), canvas, rectF, zp0Var);
            } else {
                zp0Var = this;
            }
            if (xp0Var.m != brb.p1(0.15f, yp0Var.h)) {
                int p13 = brb.p1(0.15f, yp0Var.h);
                xp0Var.m = p13;
                hg0Var = hg0Var2;
                i = 1;
                brb.F1(hg0Var, p13, true);
            } else {
                hg0Var = hg0Var2;
                i = 1;
            }
            hg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            hg0Var.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            zp0Var2 = zp0Var;
            i2 = i;
            xp0VarArr = xp0VarArr2;
            f4 = f5;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        kq kqVar = this.e;
        boolean z = ((yp0) kqVar.c).a;
        int i = (z || ((yp0) kqVar.d).a) ? 1 : 0;
        if (z) {
            yp0 yp0Var = (yp0) kqVar.d;
            if (yp0Var.a && ("top".equalsIgnoreCase(yp0Var.i) || "bottom".equalsIgnoreCase(((yp0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        return i == 1 ? hm.L(58.0f) : hm.L(109.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), um8.E(109.0f, 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rfc rfcVar;
        if (motionEvent.getAction() == 0) {
            xp0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                xp0 a2 = a(motionEvent.getX(), motionEvent.getY());
                xp0 xp0Var = this.h;
                if (a2 == xp0Var && (rfcVar = this.n) != null) {
                    rfcVar.a(Boolean.valueOf(xp0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(rfc rfcVar) {
        this.n = rfcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        xp0[] xp0VarArr = this.f;
        xp0 xp0Var = xp0VarArr[0];
        if (xp0Var.n != drawable && xp0Var.o != drawable) {
            xp0 xp0Var2 = xp0VarArr[1];
            if (xp0Var2.n != drawable && xp0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
