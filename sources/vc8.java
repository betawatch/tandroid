// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class vc8 extends FrameLayout implements vxb {
    public aj7 E;
    public byte F;
    public final RectF G;
    public final yxb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final ad0 e;
    public final ut1 f;
    public final vva h;
    public boolean n;
    public final om r;
    public final om s;
    public final om w;
    public final pgb x;
    public final gn y;

    public vc8(int i, long j, yxb yxbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        ad0 ad0Var = new ad0((yxb) null);
        this.e = ad0Var;
        this.w = new om(bm.M(20.0f), 13, this, false);
        this.x = new pgb(this);
        this.y = new gn(320L, this, f73.h);
        this.G = new RectF();
        this.b = i;
        this.a = yxbVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        ut1 ut1Var = new ut1((byte) 2, context, this);
        this.f = ut1Var;
        this.r = new om(bm.M(17.0f), ut1Var);
        this.s = new om(bm.M(24.0f), ut1Var);
        ut1Var.setLeftDrawableOutside(true);
        ut1Var.setRightDrawableOutside(true);
        ut1Var.setTextColor(-1);
        ut1Var.setTextSize(20);
        ut1Var.setTypeface(bm.o());
        ut1Var.setWidthWrapContent(true);
        addView(ut1Var, h3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        vva vvaVar = new vva(context);
        this.h = vvaVar;
        vvaVar.setTextSize(14);
        vvaVar.setTextColor(-2130706433);
        vvaVar.setGravity(1);
        addView(vvaVar, h3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(bm.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            ad0Var.p(M0);
            imageReceiver.U(M0, ad0Var, null);
            c = si3.c(M0);
            if (M0 != null) {
                j2 = si3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = dlc.h(i).f();
            r = rlc.r(f);
            ad0Var.q(f);
            imageReceiver.U(f, ad0Var, null);
            c = si3.c(f);
            if (f != null) {
                j2 = si3.f(f.emoji_status);
            }
        }
        try {
            r = qy3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = lj7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = lj7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = bf2.V(M02);
                vva vvaVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    vvaVar2.l(hi6.H(',', "Subscribers", i2), false);
                } else {
                    vvaVar2.l(hi6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = bf2.t0(M02);
                boolean V2 = bf2.V(M02);
                vva vvaVar3 = this.h;
                if (V2) {
                    vvaVar3.l(hi6.M0(t0 ? 2131752282 : 2131752293, null).toLowerCase(), false);
                } else {
                    vvaVar3.l(hi6.M0(t0 ? 2131748356 : 2131748359, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = bf2.V(M02);
                vva vvaVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    vvaVar4.l(hi6.H(',', "Subscribers", i3), false);
                } else {
                    vvaVar4.l(hi6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(hi6.M0(2131747468, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        yxb yxbVar = this.a;
        if (i >= 14) {
            bj7 bj7Var = lj7.s1(dlc.t0).H3;
            aj7 d = bj7Var != null ? bj7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                u0 = cyb.u0(cyb.j8[ad0.e(f)], yxbVar);
                u02 = cyb.u0(cyb.k8[ad0.e(f)], yxbVar);
            } else {
                long j = i;
                u0 = cyb.u0(cyb.j8[ad0.d(j)], yxbVar);
                u02 = cyb.u0(cyb.k8[ad0.d(j)], yxbVar);
            }
        } else {
            long j2 = i;
            u0 = cyb.u0(cyb.j8[ad0.d(j2)], yxbVar);
            u02 = cyb.u0(cyb.k8[ad0.d(j2)], yxbVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.v8));
        hashSet.add(Integer.valueOf(cyb.h6));
        hashSet.add(Integer.valueOf(cyb.ii));
        hashSet.add(Integer.valueOf(cyb.b8));
    }

    public void b(int i, boolean z) {
        bj7 bj7Var = lj7.s1(this.b).I3;
        c(bj7Var == null ? null : bj7Var.d(i), z);
    }

    public final void c(aj7 aj7Var, boolean z) {
        this.E = aj7Var;
        yxb yxbVar = this.a;
        boolean a = yxbVar != null ? yxbVar.a() : cyb.I.o();
        ut1 ut1Var = this.f;
        vva vvaVar = this.h;
        om omVar = this.r;
        om omVar2 = this.s;
        om omVar3 = this.w;
        if (aj7Var != null) {
            int i = aj7Var.a;
            if (i != 0) {
                omVar3.k(Integer.valueOf(i));
            } else {
                omVar3.k(Integer.valueOf(xc8.A0(aj7Var.c(a))));
            }
            omVar2.k(Integer.valueOf(hp2.f(0.25f, aj7Var.m(cyb.I.o()), -1)));
            omVar.k(Integer.valueOf(hp2.f(0.25f, aj7Var.m(cyb.I.o()), -1)));
            int f = hp2.f(0.5f, aj7Var.m(a), aj7Var.n(a));
            int i2 = cyb.m8;
            if (cyb.c1(cyb.u0(i2, yxbVar))) {
                vvaVar.setTextColor(cyb.z(a, cyb.u0(i2, yxbVar), f, cyb.u0(cyb.b8, yxbVar), f));
            } else {
                vvaVar.setTextColor(f);
            }
            ut1Var.setTextColor(-1);
        } else {
            int i3 = cyb.m8;
            if (bm.B(cyb.u0(i3, yxbVar)) > 0.8f) {
                omVar3.k(Integer.valueOf(cyb.u0(cyb.h6, yxbVar)));
            } else if (bm.B(cyb.u0(i3, yxbVar)) < 0.2f) {
                omVar3.k(Integer.valueOf(cyb.p1(0.5f, cyb.u0(cyb.u8, yxbVar))));
            } else {
                omVar3.k(Integer.valueOf(xc8.A0(cyb.u0(i3, yxbVar))));
            }
            int i4 = cyb.ii;
            omVar2.k(Integer.valueOf(cyb.u0(i4, yxbVar)));
            omVar.k(Integer.valueOf(cyb.u0(i4, yxbVar)));
            vvaVar.setTextColor(cyb.u0(cyb.v8, yxbVar));
            ut1Var.setTextColor(cyb.u0(cyb.u8, yxbVar));
        }
        this.F = (byte) 0;
        this.x.c(aj7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        om omVar = this.w;
        if (j == 0) {
            omVar.g(null, z2);
        } else {
            omVar.j(j, z2);
        }
        yxb yxbVar = this.a;
        boolean a = yxbVar != null ? yxbVar.a() : cyb.I.o();
        aj7 aj7Var = this.E;
        if (aj7Var != null) {
            int i = aj7Var.a;
            if (i != 0) {
                omVar.k(Integer.valueOf(i));
            } else {
                omVar.k(Integer.valueOf(xc8.A0(aj7Var.c(a))));
            }
        } else {
            int i2 = cyb.m8;
            if (bm.B(cyb.u0(i2, yxbVar)) > 0.8f) {
                omVar.k(Integer.valueOf(cyb.u0(cyb.h6, yxbVar)));
            } else if (bm.B(cyb.u0(i2, yxbVar)) < 0.2f) {
                omVar.k(Integer.valueOf(cyb.p1(0.5f, cyb.v0(null, cyb.u8, false))));
            } else {
                omVar.k(Integer.valueOf(xc8.A0(cyb.v0(null, i2, false))));
            }
        }
        aj7 aj7Var2 = this.E;
        om omVar2 = this.s;
        if (aj7Var2 != null) {
            omVar2.k(Integer.valueOf(hp2.f(0.5f, aj7Var2.e(1, yxbVar), this.E.e(this.E.o(a) ? 4 : 2, yxbVar))));
        } else {
            omVar2.k(Integer.valueOf(cyb.u0(cyb.ii, yxbVar)));
        }
        this.F = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - bm.M(82.0f);
        RectF rectF = this.G;
        rectF.set((getWidth() - bm.M(86.0f)) / 2.0f, getHeight() - bm.M(168.0f), (bm.M(86.0f) + getWidth()) / 2.0f, height);
        o0b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = bm.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width = (rectF.width() / 2.0f) + bm.M(4.0f);
        float M2 = bm.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        om omVar = this.s;
        omVar.j(j, z2);
        omVar.m(z, z2);
        yxb yxbVar = this.a;
        boolean a = yxbVar != null ? yxbVar.a() : cyb.I.o();
        aj7 aj7Var = this.E;
        if (aj7Var != null) {
            int h = aj7Var.h(a);
            boolean o = this.E.o(a);
            aj7 aj7Var2 = this.E;
            if (o) {
                j2 = (a ? aj7Var2.h : aj7Var2.g)[4];
            } else {
                j2 = aj7Var2.j(a);
            }
            omVar.k(Integer.valueOf(hp2.f(0.5f, h, j2)));
        } else {
            omVar.k(Integer.valueOf(cyb.u0(cyb.ii, yxbVar)));
        }
        this.F = (byte) 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.a();
        this.d.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.b();
        this.d.K();
    }

    public void setForum(boolean z) {
        if (this.n != z) {
            invalidate();
        }
        this.n = z;
    }

    @Override // vxb
    public final void updateColors() {
        om omVar;
        om omVar2;
        ut1 ut1Var;
        vva vvaVar;
        int j;
        om omVar3 = this.w;
        if (omVar3 == null || (omVar = this.s) == null || (omVar2 = this.r) == null || (ut1Var = this.f) == null || (vvaVar = this.h) == null) {
            return;
        }
        yxb yxbVar = this.a;
        try {
            boolean a = yxbVar != null ? yxbVar.a() : cyb.I.o();
            aj7 aj7Var = this.E;
            if (aj7Var != null) {
                int i = aj7Var.a;
                if (i != 0) {
                    omVar3.k(Integer.valueOf(i));
                } else {
                    omVar3.k(Integer.valueOf(xc8.A0(aj7Var.c(a))));
                }
                omVar2.k(Integer.valueOf(hp2.f(0.25f, this.E.m(cyb.I.o()), -1)));
                byte b = this.F;
                if (b == 1) {
                    int e = this.E.e(1, yxbVar);
                    boolean o = this.E.o(a);
                    aj7 aj7Var2 = this.E;
                    omVar.k(Integer.valueOf(hp2.f(0.5f, e, o ? aj7Var2.e(4, yxbVar) : aj7Var2.e(2, yxbVar))));
                } else {
                    aj7 aj7Var3 = this.E;
                    if (b == 2) {
                        int h = aj7Var3.h(a);
                        boolean o2 = this.E.o(a);
                        aj7 aj7Var4 = this.E;
                        if (o2) {
                            j = (a ? aj7Var4.h : aj7Var4.g)[4];
                        } else {
                            j = aj7Var4.j(a);
                        }
                        omVar.k(Integer.valueOf(hp2.f(0.5f, h, j)));
                    } else {
                        omVar.k(Integer.valueOf(hp2.f(0.25f, aj7Var3.m(cyb.I.o()), -1)));
                    }
                }
                int f = hp2.f(0.5f, this.E.m(a), this.E.n(a));
                int i2 = cyb.m8;
                if (cyb.c1(cyb.u0(i2, yxbVar))) {
                    vvaVar.setTextColor(cyb.z(a, cyb.u0(i2, yxbVar), f, cyb.u0(cyb.b8, yxbVar), f));
                } else {
                    vvaVar.setTextColor(f);
                }
                ut1Var.setTextColor(-1);
            } else {
                int i3 = cyb.m8;
                if (bm.B(cyb.u0(i3, yxbVar)) > 0.8f) {
                    omVar3.k(Integer.valueOf(cyb.u0(cyb.h6, yxbVar)));
                } else if (bm.B(cyb.u0(i3, yxbVar)) < 0.2f) {
                    omVar3.k(Integer.valueOf(cyb.p1(0.5f, cyb.u0(cyb.u8, yxbVar))));
                } else {
                    omVar3.k(Integer.valueOf(xc8.A0(cyb.u0(i3, yxbVar))));
                }
                int i4 = cyb.ii;
                omVar.k(Integer.valueOf(cyb.u0(i4, yxbVar)));
                omVar2.k(Integer.valueOf(cyb.u0(i4, yxbVar)));
                vvaVar.setTextColor(cyb.u0(cyb.v8, yxbVar));
                ut1Var.setTextColor(cyb.u0(cyb.u8, yxbVar));
            }
            invalidate();
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
    }
}
