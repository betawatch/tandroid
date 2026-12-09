// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class zb8 extends FrameLayout implements fwb {
    public ni7 E;
    public byte F;
    public final RectF G;
    public final iwb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final zc0 e;
    public final xt1 f;
    public final qua h;
    public boolean n;
    public final om r;
    public final om s;
    public final om w;
    public final ffb x;
    public final gn y;

    public zb8(int i, long j, iwb iwbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        zc0 zc0Var = new zc0((iwb) null);
        this.e = zc0Var;
        this.w = new om(bm.M(20.0f), 13, this, false);
        this.x = new ffb(this);
        this.y = new gn(320L, this, t63.h);
        this.G = new RectF();
        this.b = i;
        this.a = iwbVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        xt1 xt1Var = new xt1((byte) 2, context, this);
        this.f = xt1Var;
        this.r = new om(bm.M(17.0f), xt1Var);
        this.s = new om(bm.M(24.0f), xt1Var);
        xt1Var.setLeftDrawableOutside(true);
        xt1Var.setRightDrawableOutside(true);
        xt1Var.setTextColor(-1);
        xt1Var.setTextSize(20);
        xt1Var.setTypeface(bm.o());
        xt1Var.setWidthWrapContent(true);
        addView(xt1Var, k1f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        qua quaVar = new qua(context);
        this.h = quaVar;
        quaVar.setTextSize(14);
        quaVar.setTextColor(-2130706433);
        quaVar.setGravity(1);
        addView(quaVar, k1f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(bm.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            zc0Var.p(M0);
            imageReceiver.U(M0, zc0Var, null);
            c = gi3.c(M0);
            if (M0 != null) {
                j2 = gi3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = njc.h(i).f();
            r = bkc.r(f);
            zc0Var.q(f);
            imageReceiver.U(f, zc0Var, null);
            c = gi3.c(f);
            if (f != null) {
                j2 = gi3.f(f.emoji_status);
            }
        }
        try {
            r = dy3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = xi7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = xi7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = we2.V(M02);
                qua quaVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    quaVar2.l(kh6.H(',', "Subscribers", i2), false);
                } else {
                    quaVar2.l(kh6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = we2.t0(M02);
                boolean V2 = we2.V(M02);
                qua quaVar3 = this.h;
                if (V2) {
                    quaVar3.l(kh6.M0(t0 ? 2131752281 : 2131752292, null).toLowerCase(), false);
                } else {
                    quaVar3.l(kh6.M0(t0 ? 2131748373 : 2131748376, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = we2.V(M02);
                qua quaVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    quaVar4.l(kh6.H(',', "Subscribers", i3), false);
                } else {
                    quaVar4.l(kh6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(kh6.M0(2131747492, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int w0;
        int w02;
        iwb iwbVar = this.a;
        if (i >= 14) {
            oi7 oi7Var = xi7.s1(njc.t0).H3;
            ni7 d = oi7Var != null ? oi7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                w0 = nwb.w0(nwb.p8[zc0.e(f)], iwbVar);
                w02 = nwb.w0(nwb.q8[zc0.e(f)], iwbVar);
            } else {
                long j = i;
                w0 = nwb.w0(nwb.p8[zc0.d(j)], iwbVar);
                w02 = nwb.w0(nwb.q8[zc0.d(j)], iwbVar);
            }
        } else {
            long j2 = i;
            w0 = nwb.w0(nwb.p8[zc0.d(j2)], iwbVar);
            w02 = nwb.w0(nwb.q8[zc0.d(j2)], iwbVar);
        }
        this.e.h(w0, w02);
        invalidate();
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.B8));
        hashSet.add(Integer.valueOf(nwb.n6));
        hashSet.add(Integer.valueOf(nwb.oi));
        hashSet.add(Integer.valueOf(nwb.h8));
    }

    public void b(int i, boolean z) {
        oi7 oi7Var = xi7.s1(this.b).I3;
        c(oi7Var == null ? null : oi7Var.d(i), z);
    }

    public final void c(ni7 ni7Var, boolean z) {
        this.E = ni7Var;
        iwb iwbVar = this.a;
        boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
        xt1 xt1Var = this.f;
        qua quaVar = this.h;
        om omVar = this.r;
        om omVar2 = this.s;
        om omVar3 = this.w;
        if (ni7Var != null) {
            int i = ni7Var.a;
            if (i != 0) {
                omVar3.k(Integer.valueOf(i));
            } else {
                omVar3.k(Integer.valueOf(bc8.z0(ni7Var.c(b))));
            }
            omVar2.k(Integer.valueOf(vo2.f(0.25f, ni7Var.m(nwb.I.o()), -1)));
            omVar.k(Integer.valueOf(vo2.f(0.25f, ni7Var.m(nwb.I.o()), -1)));
            int f = vo2.f(0.5f, ni7Var.m(b), ni7Var.n(b));
            int i2 = nwb.s8;
            if (nwb.e1(nwb.w0(i2, iwbVar))) {
                quaVar.setTextColor(nwb.C(b, nwb.w0(i2, iwbVar), f, nwb.w0(nwb.h8, iwbVar), f));
            } else {
                quaVar.setTextColor(f);
            }
            xt1Var.setTextColor(-1);
        } else {
            int i3 = nwb.s8;
            if (bm.B(nwb.w0(i3, iwbVar)) > 0.8f) {
                omVar3.k(Integer.valueOf(nwb.w0(nwb.n6, iwbVar)));
            } else if (bm.B(nwb.w0(i3, iwbVar)) < 0.2f) {
                omVar3.k(Integer.valueOf(nwb.r1(0.5f, nwb.w0(nwb.A8, iwbVar))));
            } else {
                omVar3.k(Integer.valueOf(bc8.z0(nwb.w0(i3, iwbVar))));
            }
            int i4 = nwb.oi;
            omVar2.k(Integer.valueOf(nwb.w0(i4, iwbVar)));
            omVar.k(Integer.valueOf(nwb.w0(i4, iwbVar)));
            quaVar.setTextColor(nwb.w0(nwb.B8, iwbVar));
            xt1Var.setTextColor(nwb.w0(nwb.A8, iwbVar));
        }
        this.F = (byte) 0;
        this.x.c(ni7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        om omVar = this.w;
        if (j == 0) {
            omVar.g(null, z2);
        } else {
            omVar.j(j, z2);
        }
        iwb iwbVar = this.a;
        boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
        ni7 ni7Var = this.E;
        if (ni7Var != null) {
            int i = ni7Var.a;
            if (i != 0) {
                omVar.k(Integer.valueOf(i));
            } else {
                omVar.k(Integer.valueOf(bc8.z0(ni7Var.c(b))));
            }
        } else {
            int i2 = nwb.s8;
            if (bm.B(nwb.w0(i2, iwbVar)) > 0.8f) {
                omVar.k(Integer.valueOf(nwb.w0(nwb.n6, iwbVar)));
            } else if (bm.B(nwb.w0(i2, iwbVar)) < 0.2f) {
                omVar.k(Integer.valueOf(nwb.r1(0.5f, nwb.x0(null, nwb.A8, false))));
            } else {
                omVar.k(Integer.valueOf(bc8.z0(nwb.x0(null, i2, false))));
            }
        }
        ni7 ni7Var2 = this.E;
        om omVar2 = this.s;
        if (ni7Var2 != null) {
            omVar2.k(Integer.valueOf(vo2.f(0.5f, ni7Var2.e(1, iwbVar), this.E.e(this.E.o(b) ? 4 : 2, iwbVar))));
        } else {
            omVar2.k(Integer.valueOf(nwb.w0(nwb.oi, iwbVar)));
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
        hza.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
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
        iwb iwbVar = this.a;
        boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
        ni7 ni7Var = this.E;
        if (ni7Var != null) {
            int h = ni7Var.h(b);
            boolean o = this.E.o(b);
            ni7 ni7Var2 = this.E;
            if (o) {
                j2 = (b ? ni7Var2.h : ni7Var2.g)[4];
            } else {
                j2 = ni7Var2.j(b);
            }
            omVar.k(Integer.valueOf(vo2.f(0.5f, h, j2)));
        } else {
            omVar.k(Integer.valueOf(nwb.w0(nwb.oi, iwbVar)));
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

    @Override // fwb
    public final void updateColors() {
        om omVar;
        om omVar2;
        xt1 xt1Var;
        qua quaVar;
        int j;
        om omVar3 = this.w;
        if (omVar3 == null || (omVar = this.s) == null || (omVar2 = this.r) == null || (xt1Var = this.f) == null || (quaVar = this.h) == null) {
            return;
        }
        iwb iwbVar = this.a;
        try {
            boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
            ni7 ni7Var = this.E;
            if (ni7Var != null) {
                int i = ni7Var.a;
                if (i != 0) {
                    omVar3.k(Integer.valueOf(i));
                } else {
                    omVar3.k(Integer.valueOf(bc8.z0(ni7Var.c(b))));
                }
                omVar2.k(Integer.valueOf(vo2.f(0.25f, this.E.m(nwb.I.o()), -1)));
                byte b2 = this.F;
                if (b2 == 1) {
                    int e = this.E.e(1, iwbVar);
                    boolean o = this.E.o(b);
                    ni7 ni7Var2 = this.E;
                    omVar.k(Integer.valueOf(vo2.f(0.5f, e, o ? ni7Var2.e(4, iwbVar) : ni7Var2.e(2, iwbVar))));
                } else {
                    ni7 ni7Var3 = this.E;
                    if (b2 == 2) {
                        int h = ni7Var3.h(b);
                        boolean o2 = this.E.o(b);
                        ni7 ni7Var4 = this.E;
                        if (o2) {
                            j = (b ? ni7Var4.h : ni7Var4.g)[4];
                        } else {
                            j = ni7Var4.j(b);
                        }
                        omVar.k(Integer.valueOf(vo2.f(0.5f, h, j)));
                    } else {
                        omVar.k(Integer.valueOf(vo2.f(0.25f, ni7Var3.m(nwb.I.o()), -1)));
                    }
                }
                int f = vo2.f(0.5f, this.E.m(b), this.E.n(b));
                int i2 = nwb.s8;
                if (nwb.e1(nwb.w0(i2, iwbVar))) {
                    quaVar.setTextColor(nwb.C(b, nwb.w0(i2, iwbVar), f, nwb.w0(nwb.h8, iwbVar), f));
                } else {
                    quaVar.setTextColor(f);
                }
                xt1Var.setTextColor(-1);
            } else {
                int i3 = nwb.s8;
                if (bm.B(nwb.w0(i3, iwbVar)) > 0.8f) {
                    omVar3.k(Integer.valueOf(nwb.w0(nwb.n6, iwbVar)));
                } else if (bm.B(nwb.w0(i3, iwbVar)) < 0.2f) {
                    omVar3.k(Integer.valueOf(nwb.r1(0.5f, nwb.w0(nwb.A8, iwbVar))));
                } else {
                    omVar3.k(Integer.valueOf(bc8.z0(nwb.w0(i3, iwbVar))));
                }
                int i4 = nwb.oi;
                omVar.k(Integer.valueOf(nwb.w0(i4, iwbVar)));
                omVar2.k(Integer.valueOf(nwb.w0(i4, iwbVar)));
                quaVar.setTextColor(nwb.w0(nwb.B8, iwbVar));
                xt1Var.setTextColor(nwb.w0(nwb.A8, iwbVar));
            }
            invalidate();
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }
}
