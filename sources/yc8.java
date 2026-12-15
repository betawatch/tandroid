// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class yc8 extends FrameLayout implements zxb {
    public dj7 E;
    public byte F;
    public final RectF G;
    public final cyb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final ad0 e;
    public final ut1 f;
    public final yva h;
    public boolean n;
    public final om r;
    public final om s;
    public final om w;
    public final sgb x;
    public final gn y;

    public yc8(int i, long j, cyb cybVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        ad0 ad0Var = new ad0((cyb) null);
        this.e = ad0Var;
        this.w = new om(bm.M(20.0f), 13, this, false);
        this.x = new sgb(this);
        this.y = new gn(320L, this, f73.h);
        this.G = new RectF();
        this.b = i;
        this.a = cybVar;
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
        addView(ut1Var, l3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        yva yvaVar = new yva(context);
        this.h = yvaVar;
        yvaVar.setTextSize(14);
        yvaVar.setTextColor(-2130706433);
        yvaVar.setGravity(1);
        addView(yvaVar, l3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(bm.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            ad0Var.p(M0);
            imageReceiver.U(M0, ad0Var, null);
            c = si3.c(M0);
            if (M0 != null) {
                j2 = si3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = ilc.h(i).f();
            r = wlc.r(f);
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
            TLRPC.Chat M02 = oj7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = oj7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = bf2.V(M02);
                yva yvaVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    yvaVar2.l(ki6.H(',', "Subscribers", i2), false);
                } else {
                    yvaVar2.l(ki6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = bf2.t0(M02);
                boolean V2 = bf2.V(M02);
                yva yvaVar3 = this.h;
                if (V2) {
                    yvaVar3.l(ki6.M0(t0 ? 2131752282 : 2131752293, null).toLowerCase(), false);
                } else {
                    yvaVar3.l(ki6.M0(t0 ? 2131748356 : 2131748359, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = bf2.V(M02);
                yva yvaVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    yvaVar4.l(ki6.H(',', "Subscribers", i3), false);
                } else {
                    yvaVar4.l(ki6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(ki6.M0(2131747468, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        cyb cybVar = this.a;
        if (i >= 14) {
            ej7 ej7Var = oj7.s1(ilc.t0).H3;
            dj7 d = ej7Var != null ? ej7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                u0 = gyb.u0(gyb.j8[ad0.e(f)], cybVar);
                u02 = gyb.u0(gyb.k8[ad0.e(f)], cybVar);
            } else {
                long j = i;
                u0 = gyb.u0(gyb.j8[ad0.d(j)], cybVar);
                u02 = gyb.u0(gyb.k8[ad0.d(j)], cybVar);
            }
        } else {
            long j2 = i;
            u0 = gyb.u0(gyb.j8[ad0.d(j2)], cybVar);
            u02 = gyb.u0(gyb.k8[ad0.d(j2)], cybVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.v8));
        hashSet.add(Integer.valueOf(gyb.h6));
        hashSet.add(Integer.valueOf(gyb.ii));
        hashSet.add(Integer.valueOf(gyb.b8));
    }

    public void b(int i, boolean z) {
        ej7 ej7Var = oj7.s1(this.b).I3;
        c(ej7Var == null ? null : ej7Var.d(i), z);
    }

    public final void c(dj7 dj7Var, boolean z) {
        this.E = dj7Var;
        cyb cybVar = this.a;
        boolean a = cybVar != null ? cybVar.a() : gyb.I.o();
        ut1 ut1Var = this.f;
        yva yvaVar = this.h;
        om omVar = this.r;
        om omVar2 = this.s;
        om omVar3 = this.w;
        if (dj7Var != null) {
            int i = dj7Var.a;
            if (i != 0) {
                omVar3.k(Integer.valueOf(i));
            } else {
                omVar3.k(Integer.valueOf(ad8.A0(dj7Var.c(a))));
            }
            omVar2.k(Integer.valueOf(hp2.f(0.25f, dj7Var.m(gyb.I.o()), -1)));
            omVar.k(Integer.valueOf(hp2.f(0.25f, dj7Var.m(gyb.I.o()), -1)));
            int f = hp2.f(0.5f, dj7Var.m(a), dj7Var.n(a));
            int i2 = gyb.m8;
            if (gyb.c1(gyb.u0(i2, cybVar))) {
                yvaVar.setTextColor(gyb.z(a, gyb.u0(i2, cybVar), f, gyb.u0(gyb.b8, cybVar), f));
            } else {
                yvaVar.setTextColor(f);
            }
            ut1Var.setTextColor(-1);
        } else {
            int i3 = gyb.m8;
            if (bm.B(gyb.u0(i3, cybVar)) > 0.8f) {
                omVar3.k(Integer.valueOf(gyb.u0(gyb.h6, cybVar)));
            } else if (bm.B(gyb.u0(i3, cybVar)) < 0.2f) {
                omVar3.k(Integer.valueOf(gyb.p1(0.5f, gyb.u0(gyb.u8, cybVar))));
            } else {
                omVar3.k(Integer.valueOf(ad8.A0(gyb.u0(i3, cybVar))));
            }
            int i4 = gyb.ii;
            omVar2.k(Integer.valueOf(gyb.u0(i4, cybVar)));
            omVar.k(Integer.valueOf(gyb.u0(i4, cybVar)));
            yvaVar.setTextColor(gyb.u0(gyb.v8, cybVar));
            ut1Var.setTextColor(gyb.u0(gyb.u8, cybVar));
        }
        this.F = (byte) 0;
        this.x.c(dj7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        om omVar = this.w;
        if (j == 0) {
            omVar.g(null, z2);
        } else {
            omVar.j(j, z2);
        }
        cyb cybVar = this.a;
        boolean a = cybVar != null ? cybVar.a() : gyb.I.o();
        dj7 dj7Var = this.E;
        if (dj7Var != null) {
            int i = dj7Var.a;
            if (i != 0) {
                omVar.k(Integer.valueOf(i));
            } else {
                omVar.k(Integer.valueOf(ad8.A0(dj7Var.c(a))));
            }
        } else {
            int i2 = gyb.m8;
            if (bm.B(gyb.u0(i2, cybVar)) > 0.8f) {
                omVar.k(Integer.valueOf(gyb.u0(gyb.h6, cybVar)));
            } else if (bm.B(gyb.u0(i2, cybVar)) < 0.2f) {
                omVar.k(Integer.valueOf(gyb.p1(0.5f, gyb.v0(null, gyb.u8, false))));
            } else {
                omVar.k(Integer.valueOf(ad8.A0(gyb.v0(null, i2, false))));
            }
        }
        dj7 dj7Var2 = this.E;
        om omVar2 = this.s;
        if (dj7Var2 != null) {
            omVar2.k(Integer.valueOf(hp2.f(0.5f, dj7Var2.e(1, cybVar), this.E.e(this.E.o(a) ? 4 : 2, cybVar))));
        } else {
            omVar2.k(Integer.valueOf(gyb.u0(gyb.ii, cybVar)));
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
        r0b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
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
        cyb cybVar = this.a;
        boolean a = cybVar != null ? cybVar.a() : gyb.I.o();
        dj7 dj7Var = this.E;
        if (dj7Var != null) {
            int h = dj7Var.h(a);
            boolean o = this.E.o(a);
            dj7 dj7Var2 = this.E;
            if (o) {
                j2 = (a ? dj7Var2.h : dj7Var2.g)[4];
            } else {
                j2 = dj7Var2.j(a);
            }
            omVar.k(Integer.valueOf(hp2.f(0.5f, h, j2)));
        } else {
            omVar.k(Integer.valueOf(gyb.u0(gyb.ii, cybVar)));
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

    @Override // zxb
    public final void updateColors() {
        om omVar;
        om omVar2;
        ut1 ut1Var;
        yva yvaVar;
        int j;
        om omVar3 = this.w;
        if (omVar3 == null || (omVar = this.s) == null || (omVar2 = this.r) == null || (ut1Var = this.f) == null || (yvaVar = this.h) == null) {
            return;
        }
        cyb cybVar = this.a;
        try {
            boolean a = cybVar != null ? cybVar.a() : gyb.I.o();
            dj7 dj7Var = this.E;
            if (dj7Var != null) {
                int i = dj7Var.a;
                if (i != 0) {
                    omVar3.k(Integer.valueOf(i));
                } else {
                    omVar3.k(Integer.valueOf(ad8.A0(dj7Var.c(a))));
                }
                omVar2.k(Integer.valueOf(hp2.f(0.25f, this.E.m(gyb.I.o()), -1)));
                byte b = this.F;
                if (b == 1) {
                    int e = this.E.e(1, cybVar);
                    boolean o = this.E.o(a);
                    dj7 dj7Var2 = this.E;
                    omVar.k(Integer.valueOf(hp2.f(0.5f, e, o ? dj7Var2.e(4, cybVar) : dj7Var2.e(2, cybVar))));
                } else {
                    dj7 dj7Var3 = this.E;
                    if (b == 2) {
                        int h = dj7Var3.h(a);
                        boolean o2 = this.E.o(a);
                        dj7 dj7Var4 = this.E;
                        if (o2) {
                            j = (a ? dj7Var4.h : dj7Var4.g)[4];
                        } else {
                            j = dj7Var4.j(a);
                        }
                        omVar.k(Integer.valueOf(hp2.f(0.5f, h, j)));
                    } else {
                        omVar.k(Integer.valueOf(hp2.f(0.25f, dj7Var3.m(gyb.I.o()), -1)));
                    }
                }
                int f = hp2.f(0.5f, this.E.m(a), this.E.n(a));
                int i2 = gyb.m8;
                if (gyb.c1(gyb.u0(i2, cybVar))) {
                    yvaVar.setTextColor(gyb.z(a, gyb.u0(i2, cybVar), f, gyb.u0(gyb.b8, cybVar), f));
                } else {
                    yvaVar.setTextColor(f);
                }
                ut1Var.setTextColor(-1);
            } else {
                int i3 = gyb.m8;
                if (bm.B(gyb.u0(i3, cybVar)) > 0.8f) {
                    omVar3.k(Integer.valueOf(gyb.u0(gyb.h6, cybVar)));
                } else if (bm.B(gyb.u0(i3, cybVar)) < 0.2f) {
                    omVar3.k(Integer.valueOf(gyb.p1(0.5f, gyb.u0(gyb.u8, cybVar))));
                } else {
                    omVar3.k(Integer.valueOf(ad8.A0(gyb.u0(i3, cybVar))));
                }
                int i4 = gyb.ii;
                omVar.k(Integer.valueOf(gyb.u0(i4, cybVar)));
                omVar2.k(Integer.valueOf(gyb.u0(i4, cybVar)));
                yvaVar.setTextColor(gyb.u0(gyb.v8, cybVar));
                ut1Var.setTextColor(gyb.u0(gyb.u8, cybVar));
            }
            invalidate();
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }
}
