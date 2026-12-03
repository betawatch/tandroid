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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public abstract class xp0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final um c;
    public final tl d;
    public xp e;
    public final vp0[] f;
    public vp0 h;
    public qic n;
    public Runnable r;

    public xp0(Context context, stb stbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        k63 k63Var = k63.h;
        this.c = new um(this, 0L, 320L, k63Var);
        this.d = new tl(this, 320L, k63Var, 0);
        xp xpVar = new xp((byte) 2, false);
        xpVar.c = new wp0();
        xpVar.d = new wp0();
        this.e = xpVar;
        this.f = new vp0[]{new vp0(this), new vp0(this)};
        setWillNotDraw(false);
        paint2.setColor(wtb.p1(0.1f, -16777216));
        xp xpVar2 = this.e;
        int v0 = wtb.v0(wtb.d6, stbVar);
        xpVar2.b = v0;
        paint.setColor(v0);
    }

    public static void b(un unVar, wp0 wp0Var, boolean z) {
        unVar.a();
        if (wp0Var.f == 0) {
            unVar.t(wp0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) wp0Var.e);
        spannableStringBuilder.setSpan(new pm(wp0Var.f, 1.4f, unVar.a.getFontMetricsInt()), 0, 1, 33);
        unVar.t(spannableStringBuilder, z, true);
    }

    public final vp0 a(float f, float f2) {
        int i = 0;
        while (true) {
            vp0[] vp0VarArr = this.f;
            if (i >= vp0VarArr.length) {
                return null;
            }
            xp xpVar = this.e;
            wp0 wp0Var = (wp0) (i == 0 ? xpVar.c : xpVar.d);
            if (vp0VarArr[i].a.contains(f, f2) && wp0Var.a && wp0Var.b) {
                return vp0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hf1 hf1Var;
        float f;
        float e;
        tj2 tj2Var;
        float f2;
        float e2;
        float e3;
        float f3;
        xp0 xp0Var;
        fg0 fg0Var;
        int i;
        xp0 xp0Var2 = this;
        float height = xp0Var2.getHeight() - xp0Var2.c.e(false, xp0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, xp0Var2.getWidth(), height, xp0Var2.b);
        int a = xp0Var2.d.a(xp0Var2.e.b, false);
        Paint paint = xp0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, xp0Var2.getWidth(), xp0Var2.getHeight(), paint);
        float f4 = height;
        String str = ((wp0) xp0Var2.e.d).i;
        vp0[] vp0VarArr = xp0Var2.f;
        int i2 = 1;
        int i3 = vp0VarArr[1].b.c < vp0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            vp0 vp0Var = vp0VarArr[i4];
            xp xpVar = xp0Var2.e;
            wp0 wp0Var = (wp0) (i4 == 0 ? xpVar.c : xpVar.d);
            um umVar = vp0Var.b;
            hf1 hf1Var2 = vp0Var.p;
            Paint paint2 = vp0Var.k;
            fg0 fg0Var2 = vp0Var.n;
            tj2 tj2Var2 = vp0Var.o;
            tl tlVar = vp0Var.g;
            un unVar = vp0Var.l;
            vp0[] vp0VarArr2 = vp0VarArr;
            RectF rectF = vp0Var.a;
            float f5 = f4;
            float d = umVar.d(wp0Var.a);
            boolean z = wp0Var.a;
            int i5 = i3;
            um umVar2 = vp0Var.c;
            int i6 = i4;
            if (z) {
                xp xpVar2 = xp0Var2.e;
                hf1Var = hf1Var2;
                if (((wp0) xpVar2.d).a && ((wp0) xpVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                e = umVar2.e(false, f);
            } else {
                e = umVar2.c;
                hf1Var = hf1Var2;
            }
            boolean z2 = wp0Var.a;
            um umVar3 = vp0Var.d;
            if (z2) {
                xp xpVar3 = xp0Var2.e;
                tj2Var = tj2Var2;
                if (((wp0) xpVar3.d).a && ((wp0) xpVar3.c).a) {
                    f2 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f2 = 0.0f;
                }
                e2 = umVar3.e(false, f2);
            } else {
                e2 = umVar3.c;
                tj2Var = tj2Var2;
            }
            boolean z3 = wp0Var.a;
            um umVar4 = vp0Var.e;
            if (z3) {
                xp xpVar4 = xp0Var2.e;
                e3 = umVar4.e(false, (((wp0) xpVar4.d).a && ((wp0) xpVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                e3 = umVar4.c;
            }
            float T1 = pl.T1((getWidth() - pl.M(26.0f)) / 2.0f, getWidth() - pl.M(16.0f), e3);
            float M = pl.M(44.0f);
            float f6 = T1 / 2.0f;
            float T12 = pl.T1(pl.M(8.0f), ((getWidth() - pl.M(26.0f)) / 2.0f) + pl.M(18.0f), e) + f6;
            float f7 = M / 2.0f;
            float W1 = f5 + pl.W1(e2, pl.M(7.0f), pl.M(58.0f)) + f7;
            rectF.set(T12 - f6, W1 - f7, f6 + T12, f7 + W1);
            float d2 = vp0Var.h.d(wp0Var.c);
            float d3 = vp0Var.i.d(wp0Var.d);
            canvas.save();
            float T13 = pl.T1(0.7f, 1.0f, d) * vp0Var.j.a(0.02f);
            canvas.scale(T13, T13, T12, W1);
            paint2.setColor(wtb.p1(d, vp0Var.f.a(wp0Var.g, false)));
            canvas.drawRoundRect(rectF, pl.M(9.0f), pl.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f8 = 1.0f - d2;
                float T14 = pl.T1(0.75f, 1.0f, f8);
                canvas.scale(T14, T14, T12, W1);
                canvas.translate(0.0f, pl.M(-10.0f) * d2);
                float f9 = f8 * d;
                int p1 = wtb.p1(f9, tlVar.a(wp0Var.h, false));
                if (unVar.a0 != p1) {
                    unVar.a0 = p1;
                    unVar.b0 = new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN);
                }
                unVar.u(wtb.p1(f9, tlVar.a(wp0Var.h, false)));
                unVar.p(rectF);
                unVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float T15 = pl.T1(0.75f, 1.0f, d2);
                canvas.scale(T15, T15, T12, W1);
                canvas.translate(0.0f, (1.0f - d2) * pl.M(10.0f));
                tj2 tj2Var3 = tj2Var;
                tj2Var3.b(wtb.p1(d2 * d, tlVar.a(wp0Var.h, false)));
                tj2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                tj2Var3.draw(canvas);
                canvas.restore();
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
            if (d3 > f3) {
                int p12 = wtb.p1(d * d3, tlVar.a(wp0Var.h, false));
                hf1 hf1Var3 = hf1Var;
                hf1Var3.b(p12, 64);
                xp0Var = this;
                hf1Var3.a(pl.M(8.0f), canvas, rectF, xp0Var);
            } else {
                xp0Var = this;
            }
            if (vp0Var.m != wtb.p1(0.15f, wp0Var.h)) {
                int p13 = wtb.p1(0.15f, wp0Var.h);
                vp0Var.m = p13;
                fg0Var = fg0Var2;
                i = 1;
                wtb.F1(fg0Var, p13, true);
            } else {
                fg0Var = fg0Var2;
                i = 1;
            }
            fg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            fg0Var.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            xp0Var2 = xp0Var;
            i2 = i;
            vp0VarArr = vp0VarArr2;
            f4 = f5;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        xp xpVar = this.e;
        boolean z = ((wp0) xpVar.c).a;
        int i = (z || ((wp0) xpVar.d).a) ? 1 : 0;
        if (z) {
            wp0 wp0Var = (wp0) xpVar.d;
            if (wp0Var.a && ("top".equalsIgnoreCase(wp0Var.i) || "bottom".equalsIgnoreCase(((wp0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        return i == 1 ? pl.M(58.0f) : pl.M(109.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), op8.E(109.0f, 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qic qicVar;
        if (motionEvent.getAction() == 0) {
            vp0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                vp0 a2 = a(motionEvent.getX(), motionEvent.getY());
                vp0 vp0Var = this.h;
                if (a2 == vp0Var && (qicVar = this.n) != null) {
                    qicVar.a(Boolean.valueOf(vp0Var == this.f[0]));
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
        vp0[] vp0VarArr = this.f;
        vp0 vp0Var = vp0VarArr[0];
        if (vp0Var.n != drawable && vp0Var.o != drawable) {
            vp0 vp0Var2 = vp0VarArr[1];
            if (vp0Var2.n != drawable && vp0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
