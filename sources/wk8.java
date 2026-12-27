// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class wk8 extends FrameLayout implements hrd {
    public aq7 H;
    public byte I;
    public final RectF J;
    public final krd a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final je0 e;
    public final dv1 f;
    public final i5b h;
    public boolean n;
    public final nn r;
    public final nn s;
    public final nn w;
    public final bqb x;
    public final go y;

    public wk8(int i, long j, krd krdVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        je0 je0Var = new je0((krd) null);
        this.e = je0Var;
        this.w = new nn(an.M(20.0f), 13, this, false);
        this.x = new bqb(this);
        this.y = new go(320L, this, d93.h);
        this.J = new RectF();
        this.b = i;
        this.a = krdVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        dv1 dv1Var = new dv1((byte) 2, context, this);
        this.f = dv1Var;
        this.r = new nn(an.M(17.0f), dv1Var);
        this.s = new nn(an.M(24.0f), dv1Var);
        dv1Var.setLeftDrawableOutside(true);
        dv1Var.setRightDrawableOutside(true);
        dv1Var.setTextColor(-1);
        dv1Var.setTextSize(20);
        dv1Var.setTypeface(an.o());
        dv1Var.setWidthWrapContent(true);
        addView(dv1Var, tzg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        i5b i5bVar = new i5b(context);
        this.h = i5bVar;
        i5bVar.setTextSize(14);
        i5bVar.setTextColor(-2130706433);
        i5bVar.setGravity(1);
        addView(i5bVar, tzg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.p0(an.M(96.0f));
        if (z) {
            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
            r = O0 == null ? "" : O0.title;
            je0Var.p(O0);
            imageReceiver.T(O0, je0Var, null);
            c = dm3.c(O0);
            if (O0 != null) {
                j2 = dm3.f(O0.emoji_status);
            }
        } else {
            TLRPC.User f = mfe.h(i).f();
            r = zfe.r(f);
            je0Var.q(f);
            imageReceiver.T(f, je0Var, null);
            c = dm3.c(f);
            if (f != null) {
                j2 = dm3.f(f.emoji_status);
            }
        }
        try {
            r = p24.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat O02 = kq7.w1(i).O0(Long.valueOf(j3));
            TLRPC.ChatFull P0 = kq7.w1(i).P0(j3);
            if (P0 != null && P0.participants_count > 0) {
                boolean V = yg2.V(O02);
                i5b i5bVar2 = this.h;
                int i2 = P0.participants_count;
                if (V) {
                    i5bVar2.l(qo6.H(',', "Subscribers", i2), false);
                } else {
                    i5bVar2.l(qo6.H(',', "Members", i2), false);
                }
            } else if (O02 == null || O02.participants_count <= 0) {
                boolean t0 = yg2.t0(O02);
                boolean V2 = yg2.V(O02);
                i5b i5bVar3 = this.h;
                if (V2) {
                    i5bVar3.l(qo6.M0(t0 ? 2131752247 : 2131752258, null).toLowerCase(), false);
                } else {
                    i5bVar3.l(qo6.M0(t0 ? 2131748277 : 2131748280, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = yg2.V(O02);
                i5b i5bVar4 = this.h;
                int i3 = O02.participants_count;
                if (V3) {
                    i5bVar4.l(qo6.H(',', "Subscribers", i3), false);
                } else {
                    i5bVar4.l(qo6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(qo6.M0(2131747391, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        krd krdVar = this.a;
        if (i >= 14) {
            bq7 bq7Var = kq7.w1(mfe.w0).K3;
            aq7 d = bq7Var != null ? bq7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                u0 = ord.u0(ord.j8[je0.e(f)], krdVar);
                u02 = ord.u0(ord.k8[je0.e(f)], krdVar);
            } else {
                long j = i;
                u0 = ord.u0(ord.j8[je0.d(j)], krdVar);
                u02 = ord.u0(ord.k8[je0.d(j)], krdVar);
            }
        } else {
            long j2 = i;
            u0 = ord.u0(ord.j8[je0.d(j2)], krdVar);
            u02 = ord.u0(ord.k8[je0.d(j2)], krdVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.v8));
        hashSet.add(Integer.valueOf(ord.h6));
        hashSet.add(Integer.valueOf(ord.ii));
        hashSet.add(Integer.valueOf(ord.b8));
    }

    public void b(int i, boolean z) {
        bq7 bq7Var = kq7.w1(this.b).L3;
        c(bq7Var == null ? null : bq7Var.d(i), z);
    }

    public final void c(aq7 aq7Var, boolean z) {
        this.H = aq7Var;
        krd krdVar = this.a;
        boolean a = krdVar != null ? krdVar.a() : ord.I.o();
        dv1 dv1Var = this.f;
        i5b i5bVar = this.h;
        nn nnVar = this.r;
        nn nnVar2 = this.s;
        nn nnVar3 = this.w;
        if (aq7Var != null) {
            int i = aq7Var.a;
            if (i != 0) {
                nnVar3.k(Integer.valueOf(i));
            } else {
                nnVar3.k(Integer.valueOf(yk8.H0(aq7Var.c(a))));
            }
            nnVar2.k(Integer.valueOf(gr2.f(0.25f, aq7Var.m(ord.I.o()), -1)));
            nnVar.k(Integer.valueOf(gr2.f(0.25f, aq7Var.m(ord.I.o()), -1)));
            int f = gr2.f(0.5f, aq7Var.m(a), aq7Var.n(a));
            int i2 = ord.m8;
            if (ord.d1(ord.u0(i2, krdVar))) {
                i5bVar.setTextColor(ord.z(a, ord.u0(i2, krdVar), f, ord.u0(ord.b8, krdVar), f));
            } else {
                i5bVar.setTextColor(f);
            }
            dv1Var.setTextColor(-1);
        } else {
            int i3 = ord.m8;
            if (an.B(ord.u0(i3, krdVar)) > 0.8f) {
                nnVar3.k(Integer.valueOf(ord.u0(ord.h6, krdVar)));
            } else if (an.B(ord.u0(i3, krdVar)) < 0.2f) {
                nnVar3.k(Integer.valueOf(ord.q1(0.5f, ord.u0(ord.u8, krdVar))));
            } else {
                nnVar3.k(Integer.valueOf(yk8.H0(ord.u0(i3, krdVar))));
            }
            int i4 = ord.ii;
            nnVar2.k(Integer.valueOf(ord.u0(i4, krdVar)));
            nnVar.k(Integer.valueOf(ord.u0(i4, krdVar)));
            i5bVar.setTextColor(ord.u0(ord.v8, krdVar));
            dv1Var.setTextColor(ord.u0(ord.u8, krdVar));
        }
        this.I = (byte) 0;
        this.x.c(aq7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        nn nnVar = this.w;
        if (j == 0) {
            nnVar.g(null, z2);
        } else {
            nnVar.j(j, z2);
        }
        krd krdVar = this.a;
        boolean a = krdVar != null ? krdVar.a() : ord.I.o();
        aq7 aq7Var = this.H;
        if (aq7Var != null) {
            int i = aq7Var.a;
            if (i != 0) {
                nnVar.k(Integer.valueOf(i));
            } else {
                nnVar.k(Integer.valueOf(yk8.H0(aq7Var.c(a))));
            }
        } else {
            int i2 = ord.m8;
            if (an.B(ord.u0(i2, krdVar)) > 0.8f) {
                nnVar.k(Integer.valueOf(ord.u0(ord.h6, krdVar)));
            } else if (an.B(ord.u0(i2, krdVar)) < 0.2f) {
                nnVar.k(Integer.valueOf(ord.q1(0.5f, ord.v0(null, ord.u8, false))));
            } else {
                nnVar.k(Integer.valueOf(yk8.H0(ord.v0(null, i2, false))));
            }
        }
        aq7 aq7Var2 = this.H;
        nn nnVar2 = this.s;
        if (aq7Var2 != null) {
            nnVar2.k(Integer.valueOf(gr2.f(0.5f, aq7Var2.e(1, krdVar), this.H.e(this.H.o(a) ? 4 : 2, krdVar))));
        } else {
            nnVar2.k(Integer.valueOf(ord.u0(ord.ii, krdVar)));
        }
        this.I = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - an.M(82.0f);
        RectF rectF = this.J;
        rectF.set((getWidth() - an.M(86.0f)) / 2.0f, getHeight() - an.M(168.0f), (an.M(86.0f) + getWidth()) / 2.0f, height);
        z9b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = an.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.p0(M);
        imageReceiver.j0(rectF);
        imageReceiver.g(canvas);
        float width = (rectF.width() / 2.0f) + an.M(4.0f);
        float M2 = an.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        nn nnVar = this.s;
        nnVar.j(j, z2);
        nnVar.m(z, z2);
        krd krdVar = this.a;
        boolean a = krdVar != null ? krdVar.a() : ord.I.o();
        aq7 aq7Var = this.H;
        if (aq7Var != null) {
            int h = aq7Var.h(a);
            boolean o = this.H.o(a);
            aq7 aq7Var2 = this.H;
            if (o) {
                j2 = (a ? aq7Var2.h : aq7Var2.g)[4];
            } else {
                j2 = aq7Var2.j(a);
            }
            nnVar.k(Integer.valueOf(gr2.f(0.5f, h, j2)));
        } else {
            nnVar.k(Integer.valueOf(ord.u0(ord.ii, krdVar)));
        }
        this.I = (byte) 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.a();
        this.d.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.b();
        this.d.J();
    }

    public void setForum(boolean z) {
        if (this.n != z) {
            invalidate();
        }
        this.n = z;
    }

    @Override // hrd
    public final void updateColors() {
        nn nnVar;
        nn nnVar2;
        dv1 dv1Var;
        i5b i5bVar;
        int j;
        nn nnVar3 = this.w;
        if (nnVar3 == null || (nnVar = this.s) == null || (nnVar2 = this.r) == null || (dv1Var = this.f) == null || (i5bVar = this.h) == null) {
            return;
        }
        krd krdVar = this.a;
        try {
            boolean a = krdVar != null ? krdVar.a() : ord.I.o();
            aq7 aq7Var = this.H;
            if (aq7Var != null) {
                int i = aq7Var.a;
                if (i != 0) {
                    nnVar3.k(Integer.valueOf(i));
                } else {
                    nnVar3.k(Integer.valueOf(yk8.H0(aq7Var.c(a))));
                }
                nnVar2.k(Integer.valueOf(gr2.f(0.25f, this.H.m(ord.I.o()), -1)));
                byte b = this.I;
                if (b == 1) {
                    int e = this.H.e(1, krdVar);
                    boolean o = this.H.o(a);
                    aq7 aq7Var2 = this.H;
                    nnVar.k(Integer.valueOf(gr2.f(0.5f, e, o ? aq7Var2.e(4, krdVar) : aq7Var2.e(2, krdVar))));
                } else {
                    aq7 aq7Var3 = this.H;
                    if (b == 2) {
                        int h = aq7Var3.h(a);
                        boolean o2 = this.H.o(a);
                        aq7 aq7Var4 = this.H;
                        if (o2) {
                            j = (a ? aq7Var4.h : aq7Var4.g)[4];
                        } else {
                            j = aq7Var4.j(a);
                        }
                        nnVar.k(Integer.valueOf(gr2.f(0.5f, h, j)));
                    } else {
                        nnVar.k(Integer.valueOf(gr2.f(0.25f, aq7Var3.m(ord.I.o()), -1)));
                    }
                }
                int f = gr2.f(0.5f, this.H.m(a), this.H.n(a));
                int i2 = ord.m8;
                if (ord.d1(ord.u0(i2, krdVar))) {
                    i5bVar.setTextColor(ord.z(a, ord.u0(i2, krdVar), f, ord.u0(ord.b8, krdVar), f));
                } else {
                    i5bVar.setTextColor(f);
                }
                dv1Var.setTextColor(-1);
            } else {
                int i3 = ord.m8;
                if (an.B(ord.u0(i3, krdVar)) > 0.8f) {
                    nnVar3.k(Integer.valueOf(ord.u0(ord.h6, krdVar)));
                } else if (an.B(ord.u0(i3, krdVar)) < 0.2f) {
                    nnVar3.k(Integer.valueOf(ord.q1(0.5f, ord.u0(ord.u8, krdVar))));
                } else {
                    nnVar3.k(Integer.valueOf(yk8.H0(ord.u0(i3, krdVar))));
                }
                int i4 = ord.ii;
                nnVar.k(Integer.valueOf(ord.u0(i4, krdVar)));
                nnVar2.k(Integer.valueOf(ord.u0(i4, krdVar)));
                i5bVar.setTextColor(ord.u0(ord.v8, krdVar));
                dv1Var.setTextColor(ord.u0(ord.u8, krdVar));
            }
            invalidate();
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }
}
