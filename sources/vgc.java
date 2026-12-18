// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vgc {
    public final int a;
    public final View b;
    public final f6c c;
    public final xpa d;
    public final boolean e;
    public y2c f;
    public final ImageReceiver h;
    public rm i;
    public kw4 j;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public final Paint p;
    private final Path q;
    public final RectF r;
    public final v61 s;
    public Runnable t;
    public long u;
    public final ld0 g = new ld0((f6c) null);
    private final Path k = new Path();

    public vgc(int i, View view, f6c f6cVar, xpa xpaVar, boolean z) {
        Paint paint = new Paint(1);
        this.p = paint;
        Path path = new Path();
        this.q = path;
        this.r = new RectF();
        this.a = i;
        this.b = view;
        this.c = f6cVar;
        this.d = xpaVar;
        this.e = z;
        this.s = new v61(view);
        this.h = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-cm.M(1.75f), -cm.M(4.0f));
        path.lineTo(cm.M(1.75f), 0.0f);
        path.lineTo(-cm.M(1.75f), cm.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.h.H();
        rm rmVar = this.i;
        if (rmVar != null) {
            rmVar.b(this.b);
        }
    }

    public final void b() {
        this.h.J();
        rm rmVar = this.i;
        if (rmVar != null) {
            rmVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        y2c y2cVar = this.f;
        if (y2cVar != null) {
            y2cVar.p = i - cm.M(144.66f);
            float j = this.f.j() + cm.M(48.66f);
            float f7 = i;
            float f8 = (f7 - j) / 2.0f;
            int i2 = this.m;
            int i3 = (int) j;
            boolean z2 = this.e;
            if (i2 == i3 && this.l == i && this.o == z && this.n == z2) {
                f6 = j;
                f5 = 2.0f;
            } else {
                this.k.rewind();
                RectF rectF = cm.P;
                rectF.set(f8, cm.M(4.5f), f8 + j, cm.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.k.addRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float M = f9 - cm.M(1.833f);
                    while (M > 0.0f) {
                        RectF rectF2 = cm.P;
                        rectF2.set(M - cm.M(3.66f), cm.M(15.5f), M, cm.M(17.5f));
                        this.k.addRoundRect(rectF2, cm.M(1.0f), cm.M(1.0f), Path.Direction.CW);
                        M -= cm.M(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int M2 = cm.M(f10);
                    while (true) {
                        f9 += M2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = cm.P;
                        rectF3.set(f9, cm.M(15.5f), cm.M(3.66f) + f9, cm.M(17.5f));
                        this.k.addRoundRect(rectF3, cm.M(1.0f), cm.M(1.0f), Path.Direction.CW);
                        M2 = cm.M(8.33f);
                    }
                } else {
                    f6 = j;
                }
                this.m = i3;
                this.l = i;
                this.n = z2;
                this.o = z;
            }
            canvas.save();
            float f12 = f / f5;
            canvas.translate(f12, f2);
            canvas.drawPath(this.k, this.d.b(f4 * f3, 1));
            canvas.restore();
            float f13 = f12 + f8;
            float f14 = f13 + f6;
            this.r.set(f13 - cm.M(4.0f), f2 - cm.M(4.0f), cm.M(4.0f) + f14, cm.M(32.0f) + f2);
            if (z) {
                rm rmVar = this.i;
                f6c f6cVar = this.c;
                if (rmVar != null) {
                    rmVar.setBounds((int) (cm.M(2.66f) + f13), (int) (cm.M(6.5f) + f2), (int) (cm.M(22.66f) + f13), (int) (cm.M(26.5f) + f2));
                    this.i.setAlpha((int) (255.0f * f4));
                    this.i.draw(canvas);
                } else {
                    kw4 kw4Var = this.j;
                    if (kw4Var != null) {
                        kw4Var.a(j6c.u0(j6c.p8, f6cVar));
                    }
                    float M3 = cm.M(20.0f);
                    float M4 = cm.M(20.0f);
                    ImageReceiver imageReceiver = this.h;
                    imageReceiver.h0(cm.M(2.66f) + f13, cm.M(6.5f) + f2, M3, M4);
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas);
                }
                int u0 = j6c.u0(j6c.g1(f6cVar) ? j6c.ta : j6c.Tc, f6cVar);
                this.f.c(f13 + cm.M(27.66f), cm.M(16.5f) + f2, f4, u0, canvas);
                canvas.save();
                canvas.translate(f14 - cm.M(11.25f), cm.M(16.5f) + f2);
                int p1 = j6c.p1(0.75f * f4, u0);
                Paint paint = this.p;
                paint.setColor(p1);
                paint.setStrokeWidth(cm.M(1.66f));
                canvas.drawPath(this.q, paint);
                canvas.restore();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(MotionEvent motionEvent, boolean z) {
        boolean z2;
        int action;
        Runnable runnable;
        if (this.f != null) {
            if (this.r.contains(motionEvent.getX(), motionEvent.getY() - (z ? this.b.getPaddingTop() : 0))) {
                z2 = true;
                action = motionEvent.getAction();
                v61 v61Var = this.s;
                if (action != 0) {
                    v61Var.c(z2);
                } else if (motionEvent.getAction() == 2) {
                    if (v61Var.i && !z2) {
                        v61Var.c(false);
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (v61Var.i && (runnable = this.t) != null) {
                        runnable.run();
                    }
                    v61Var.c(false);
                } else if (motionEvent.getAction() == 3) {
                    v61Var.c(false);
                }
                return v61Var.i;
            }
        }
        z2 = false;
        action = motionEvent.getAction();
        v61 v61Var2 = this.s;
        if (action != 0) {
        }
        return v61Var2.i;
    }

    public final boolean e(ug7 ug7Var) {
        rm rmVar = this.i;
        View view = this.b;
        y2c y2cVar = null;
        if (rmVar != null) {
            rmVar.o(view);
            this.i = null;
        }
        this.m = 0;
        this.u = 0L;
        this.j = null;
        if (ug7Var == null) {
            this.f = null;
            this.u = 0L;
        } else {
            int i = this.a;
            boolean p0 = dg2.p0(ep7.s1(i).M0(Long.valueOf(-ug7.B0(ug7Var.k))));
            ImageReceiver imageReceiver = this.h;
            if (p0) {
                imageReceiver.p0(cm.M(10.0f));
                long v1 = ug7.v1(ug7Var.k);
                TLObject b2 = ep7.s1(i).b2(v1);
                this.u = v1;
                if (b2 == null) {
                    this.f = null;
                    return false;
                }
                ld0 ld0Var = this.g;
                ld0Var.k(b2);
                imageReceiver.T(b2, ld0Var, null);
                y2cVar = new y2c(gl3.l(b2), 14.0f, cm.o());
                this.f = y2cVar;
            } else {
                imageReceiver.p0(0);
                long b22 = ug7Var.b2();
                this.u = b22;
                TLRPC.TL_forumTopic f = ep7.s1(i).m4.f(-ug7.B0(ug7Var.k), b22);
                if (f == null) {
                    this.f = null;
                    return false;
                }
                if (b22 == 1) {
                    kw4 c = lw4.c(view.getContext(), 0.75f, j6c.u0(j6c.p8, this.c), false);
                    this.j = c;
                    imageReceiver.f0(c);
                } else if (f.icon_emoji_id != 0) {
                    this.i = new rm(0, i, f.icon_emoji_id);
                    imageReceiver.J();
                    this.i.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.f0(lw4.e(f));
                }
                y2cVar = new y2c(f.title, 14.0f, cm.o());
                this.f = y2cVar;
            }
        }
        return y2cVar != null;
    }
}
