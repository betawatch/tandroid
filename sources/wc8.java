// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class wc8 extends FrameLayout implements xxb {
    public bj7 E;
    public byte F;
    public final RectF G;
    public final ayb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final ad0 e;
    public final ut1 f;
    public final wva h;
    public boolean n;
    public final om r;
    public final om s;
    public final om w;
    public final qgb x;
    public final gn y;

    public wc8(int i, long j, ayb aybVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        ad0 ad0Var = new ad0((ayb) null);
        this.e = ad0Var;
        this.w = new om(bm.M(20.0f), 13, this, false);
        this.x = new qgb(this);
        this.y = new gn(320L, this, f73.h);
        this.G = new RectF();
        this.b = i;
        this.a = aybVar;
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
        addView(ut1Var, j3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        wva wvaVar = new wva(context);
        this.h = wvaVar;
        wvaVar.setTextSize(14);
        wvaVar.setTextColor(-2130706433);
        wvaVar.setGravity(1);
        addView(wvaVar, j3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(bm.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            ad0Var.p(M0);
            imageReceiver.U(M0, ad0Var, null);
            c = si3.c(M0);
            if (M0 != null) {
                j2 = si3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = glc.h(i).f();
            r = tlc.r(f);
            ad0Var.q(f);
            imageReceiver.U(f, ad0Var, null);
            c = si3.c(f);
            if (f != null) {
                j2 = si3.f(f.emoji_status);
            }
        }
        try {
            r = ry3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = mj7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = mj7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = bf2.V(M02);
                wva wvaVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    wvaVar2.l(ii6.H(',', "Subscribers", i2), false);
                } else {
                    wvaVar2.l(ii6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = bf2.t0(M02);
                boolean V2 = bf2.V(M02);
                wva wvaVar3 = this.h;
                if (V2) {
                    wvaVar3.l(ii6.M0(t0 ? 2131752282 : 2131752293, null).toLowerCase(), false);
                } else {
                    wvaVar3.l(ii6.M0(t0 ? 2131748356 : 2131748359, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = bf2.V(M02);
                wva wvaVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    wvaVar4.l(ii6.H(',', "Subscribers", i3), false);
                } else {
                    wvaVar4.l(ii6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(ii6.M0(2131747468, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        ayb aybVar = this.a;
        if (i >= 14) {
            cj7 cj7Var = mj7.s1(glc.t0).H3;
            bj7 d = cj7Var != null ? cj7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                u0 = eyb.u0(eyb.j8[ad0.e(f)], aybVar);
                u02 = eyb.u0(eyb.k8[ad0.e(f)], aybVar);
            } else {
                long j = i;
                u0 = eyb.u0(eyb.j8[ad0.d(j)], aybVar);
                u02 = eyb.u0(eyb.k8[ad0.d(j)], aybVar);
            }
        } else {
            long j2 = i;
            u0 = eyb.u0(eyb.j8[ad0.d(j2)], aybVar);
            u02 = eyb.u0(eyb.k8[ad0.d(j2)], aybVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.v8));
        hashSet.add(Integer.valueOf(eyb.h6));
        hashSet.add(Integer.valueOf(eyb.ii));
        hashSet.add(Integer.valueOf(eyb.b8));
    }

    public void b(int i, boolean z) {
        cj7 cj7Var = mj7.s1(this.b).I3;
        c(cj7Var == null ? null : cj7Var.d(i), z);
    }

    public final void c(bj7 bj7Var, boolean z) {
        this.E = bj7Var;
        ayb aybVar = this.a;
        boolean a = aybVar != null ? aybVar.a() : eyb.I.o();
        ut1 ut1Var = this.f;
        wva wvaVar = this.h;
        om omVar = this.r;
        om omVar2 = this.s;
        om omVar3 = this.w;
        if (bj7Var != null) {
            int i = bj7Var.a;
            if (i != 0) {
                omVar3.k(Integer.valueOf(i));
            } else {
                omVar3.k(Integer.valueOf(yc8.A0(bj7Var.c(a))));
            }
            omVar2.k(Integer.valueOf(hp2.f(0.25f, bj7Var.m(eyb.I.o()), -1)));
            omVar.k(Integer.valueOf(hp2.f(0.25f, bj7Var.m(eyb.I.o()), -1)));
            int f = hp2.f(0.5f, bj7Var.m(a), bj7Var.n(a));
            int i2 = eyb.m8;
            if (eyb.c1(eyb.u0(i2, aybVar))) {
                wvaVar.setTextColor(eyb.z(a, eyb.u0(i2, aybVar), f, eyb.u0(eyb.b8, aybVar), f));
            } else {
                wvaVar.setTextColor(f);
            }
            ut1Var.setTextColor(-1);
        } else {
            int i3 = eyb.m8;
            if (bm.B(eyb.u0(i3, aybVar)) > 0.8f) {
                omVar3.k(Integer.valueOf(eyb.u0(eyb.h6, aybVar)));
            } else if (bm.B(eyb.u0(i3, aybVar)) < 0.2f) {
                omVar3.k(Integer.valueOf(eyb.p1(0.5f, eyb.u0(eyb.u8, aybVar))));
            } else {
                omVar3.k(Integer.valueOf(yc8.A0(eyb.u0(i3, aybVar))));
            }
            int i4 = eyb.ii;
            omVar2.k(Integer.valueOf(eyb.u0(i4, aybVar)));
            omVar.k(Integer.valueOf(eyb.u0(i4, aybVar)));
            wvaVar.setTextColor(eyb.u0(eyb.v8, aybVar));
            ut1Var.setTextColor(eyb.u0(eyb.u8, aybVar));
        }
        this.F = (byte) 0;
        this.x.c(bj7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        om omVar = this.w;
        if (j == 0) {
            omVar.g(null, z2);
        } else {
            omVar.j(j, z2);
        }
        ayb aybVar = this.a;
        boolean a = aybVar != null ? aybVar.a() : eyb.I.o();
        bj7 bj7Var = this.E;
        if (bj7Var != null) {
            int i = bj7Var.a;
            if (i != 0) {
                omVar.k(Integer.valueOf(i));
            } else {
                omVar.k(Integer.valueOf(yc8.A0(bj7Var.c(a))));
            }
        } else {
            int i2 = eyb.m8;
            if (bm.B(eyb.u0(i2, aybVar)) > 0.8f) {
                omVar.k(Integer.valueOf(eyb.u0(eyb.h6, aybVar)));
            } else if (bm.B(eyb.u0(i2, aybVar)) < 0.2f) {
                omVar.k(Integer.valueOf(eyb.p1(0.5f, eyb.v0(null, eyb.u8, false))));
            } else {
                omVar.k(Integer.valueOf(yc8.A0(eyb.v0(null, i2, false))));
            }
        }
        bj7 bj7Var2 = this.E;
        om omVar2 = this.s;
        if (bj7Var2 != null) {
            omVar2.k(Integer.valueOf(hp2.f(0.5f, bj7Var2.e(1, aybVar), this.E.e(this.E.o(a) ? 4 : 2, aybVar))));
        } else {
            omVar2.k(Integer.valueOf(eyb.u0(eyb.ii, aybVar)));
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
        p0b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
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
        ayb aybVar = this.a;
        boolean a = aybVar != null ? aybVar.a() : eyb.I.o();
        bj7 bj7Var = this.E;
        if (bj7Var != null) {
            int h = bj7Var.h(a);
            boolean o = this.E.o(a);
            bj7 bj7Var2 = this.E;
            if (o) {
                j2 = (a ? bj7Var2.h : bj7Var2.g)[4];
            } else {
                j2 = bj7Var2.j(a);
            }
            omVar.k(Integer.valueOf(hp2.f(0.5f, h, j2)));
        } else {
            omVar.k(Integer.valueOf(eyb.u0(eyb.ii, aybVar)));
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

    @Override // xxb
    public final void updateColors() {
        om omVar;
        om omVar2;
        ut1 ut1Var;
        wva wvaVar;
        int j;
        om omVar3 = this.w;
        if (omVar3 == null || (omVar = this.s) == null || (omVar2 = this.r) == null || (ut1Var = this.f) == null || (wvaVar = this.h) == null) {
            return;
        }
        ayb aybVar = this.a;
        try {
            boolean a = aybVar != null ? aybVar.a() : eyb.I.o();
            bj7 bj7Var = this.E;
            if (bj7Var != null) {
                int i = bj7Var.a;
                if (i != 0) {
                    omVar3.k(Integer.valueOf(i));
                } else {
                    omVar3.k(Integer.valueOf(yc8.A0(bj7Var.c(a))));
                }
                omVar2.k(Integer.valueOf(hp2.f(0.25f, this.E.m(eyb.I.o()), -1)));
                byte b = this.F;
                if (b == 1) {
                    int e = this.E.e(1, aybVar);
                    boolean o = this.E.o(a);
                    bj7 bj7Var2 = this.E;
                    omVar.k(Integer.valueOf(hp2.f(0.5f, e, o ? bj7Var2.e(4, aybVar) : bj7Var2.e(2, aybVar))));
                } else {
                    bj7 bj7Var3 = this.E;
                    if (b == 2) {
                        int h = bj7Var3.h(a);
                        boolean o2 = this.E.o(a);
                        bj7 bj7Var4 = this.E;
                        if (o2) {
                            j = (a ? bj7Var4.h : bj7Var4.g)[4];
                        } else {
                            j = bj7Var4.j(a);
                        }
                        omVar.k(Integer.valueOf(hp2.f(0.5f, h, j)));
                    } else {
                        omVar.k(Integer.valueOf(hp2.f(0.25f, bj7Var3.m(eyb.I.o()), -1)));
                    }
                }
                int f = hp2.f(0.5f, this.E.m(a), this.E.n(a));
                int i2 = eyb.m8;
                if (eyb.c1(eyb.u0(i2, aybVar))) {
                    wvaVar.setTextColor(eyb.z(a, eyb.u0(i2, aybVar), f, eyb.u0(eyb.b8, aybVar), f));
                } else {
                    wvaVar.setTextColor(f);
                }
                ut1Var.setTextColor(-1);
            } else {
                int i3 = eyb.m8;
                if (bm.B(eyb.u0(i3, aybVar)) > 0.8f) {
                    omVar3.k(Integer.valueOf(eyb.u0(eyb.h6, aybVar)));
                } else if (bm.B(eyb.u0(i3, aybVar)) < 0.2f) {
                    omVar3.k(Integer.valueOf(eyb.p1(0.5f, eyb.u0(eyb.u8, aybVar))));
                } else {
                    omVar3.k(Integer.valueOf(yc8.A0(eyb.u0(i3, aybVar))));
                }
                int i4 = eyb.ii;
                omVar.k(Integer.valueOf(eyb.u0(i4, aybVar)));
                omVar2.k(Integer.valueOf(eyb.u0(i4, aybVar)));
                wvaVar.setTextColor(eyb.u0(eyb.v8, aybVar));
                ut1Var.setTextColor(eyb.u0(eyb.u8, aybVar));
            }
            invalidate();
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }
}
