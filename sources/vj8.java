// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class vj8 extends FrameLayout implements ypd {
    public mp7 H;
    public byte I;
    public final RectF J;
    public final bqd a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final je0 e;
    public final cv1 f;
    public final j4b h;
    public boolean n;
    public final nn r;
    public final nn s;
    public final nn w;
    public final cpb x;
    public final go y;

    public vj8(int i, long j, bqd bqdVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        je0 je0Var = new je0((bqd) null);
        this.e = je0Var;
        this.w = new nn(an.M(20.0f), 13, this, false);
        this.x = new cpb(this);
        this.y = new go(320L, this, c93.h);
        this.J = new RectF();
        this.b = i;
        this.a = bqdVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        cv1 cv1Var = new cv1((byte) 2, context, this);
        this.f = cv1Var;
        this.r = new nn(an.M(17.0f), cv1Var);
        this.s = new nn(an.M(24.0f), cv1Var);
        cv1Var.setLeftDrawableOutside(true);
        cv1Var.setRightDrawableOutside(true);
        cv1Var.setTextColor(-1);
        cv1Var.setTextSize(20);
        cv1Var.setTypeface(an.o());
        cv1Var.setWidthWrapContent(true);
        addView(cv1Var, hyg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        j4b j4bVar = new j4b(context);
        this.h = j4bVar;
        j4bVar.setTextSize(14);
        j4bVar.setTextColor(-2130706433);
        j4bVar.setGravity(1);
        addView(j4bVar, hyg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.p0(an.M(96.0f));
        if (z) {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
            r = O0 == null ? "" : O0.title;
            je0Var.p(O0);
            imageReceiver.T(O0, je0Var, null);
            c = cm3.c(O0);
            if (O0 != null) {
                j2 = cm3.f(O0.emoji_status);
            }
        } else {
            TLRPC.User f = aee.h(i).f();
            r = nee.r(f);
            je0Var.q(f);
            imageReceiver.T(f, je0Var, null);
            c = cm3.c(f);
            if (f != null) {
                j2 = cm3.f(f.emoji_status);
            }
        }
        try {
            r = o24.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat O02 = wp7.w1(i).O0(Long.valueOf(j3));
            TLRPC.ChatFull P0 = wp7.w1(i).P0(j3);
            if (P0 != null && P0.participants_count > 0) {
                boolean V = xg2.V(O02);
                j4b j4bVar2 = this.h;
                int i2 = P0.participants_count;
                if (V) {
                    j4bVar2.l(oo6.H(',', "Subscribers", i2), false);
                } else {
                    j4bVar2.l(oo6.H(',', "Members", i2), false);
                }
            } else if (O02 == null || O02.participants_count <= 0) {
                boolean t0 = xg2.t0(O02);
                boolean V2 = xg2.V(O02);
                j4b j4bVar3 = this.h;
                if (V2) {
                    j4bVar3.l(oo6.M0(t0 ? 2131752247 : 2131752258, null).toLowerCase(), false);
                } else {
                    j4bVar3.l(oo6.M0(t0 ? 2131748277 : 2131748280, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = xg2.V(O02);
                j4b j4bVar4 = this.h;
                int i3 = O02.participants_count;
                if (V3) {
                    j4bVar4.l(oo6.H(',', "Subscribers", i3), false);
                } else {
                    j4bVar4.l(oo6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(oo6.M0(2131747391, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        bqd bqdVar = this.a;
        if (i >= 14) {
            np7 np7Var = wp7.w1(aee.w0).K3;
            mp7 d = np7Var != null ? np7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                u0 = fqd.u0(fqd.j8[je0.e(f)], bqdVar);
                u02 = fqd.u0(fqd.k8[je0.e(f)], bqdVar);
            } else {
                long j = i;
                u0 = fqd.u0(fqd.j8[je0.d(j)], bqdVar);
                u02 = fqd.u0(fqd.k8[je0.d(j)], bqdVar);
            }
        } else {
            long j2 = i;
            u0 = fqd.u0(fqd.j8[je0.d(j2)], bqdVar);
            u02 = fqd.u0(fqd.k8[je0.d(j2)], bqdVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.v8));
        hashSet.add(Integer.valueOf(fqd.h6));
        hashSet.add(Integer.valueOf(fqd.ii));
        hashSet.add(Integer.valueOf(fqd.b8));
    }

    public void b(int i, boolean z) {
        np7 np7Var = wp7.w1(this.b).L3;
        c(np7Var == null ? null : np7Var.d(i), z);
    }

    public final void c(mp7 mp7Var, boolean z) {
        this.H = mp7Var;
        bqd bqdVar = this.a;
        boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        cv1 cv1Var = this.f;
        j4b j4bVar = this.h;
        nn nnVar = this.r;
        nn nnVar2 = this.s;
        nn nnVar3 = this.w;
        if (mp7Var != null) {
            int i = mp7Var.a;
            if (i != 0) {
                nnVar3.k(Integer.valueOf(i));
            } else {
                nnVar3.k(Integer.valueOf(xj8.H0(mp7Var.c(a))));
            }
            nnVar2.k(Integer.valueOf(fr2.f(0.25f, mp7Var.m(fqd.I.o()), -1)));
            nnVar.k(Integer.valueOf(fr2.f(0.25f, mp7Var.m(fqd.I.o()), -1)));
            int f = fr2.f(0.5f, mp7Var.m(a), mp7Var.n(a));
            int i2 = fqd.m8;
            if (fqd.d1(fqd.u0(i2, bqdVar))) {
                j4bVar.setTextColor(fqd.z(a, fqd.u0(i2, bqdVar), f, fqd.u0(fqd.b8, bqdVar), f));
            } else {
                j4bVar.setTextColor(f);
            }
            cv1Var.setTextColor(-1);
        } else {
            int i3 = fqd.m8;
            if (an.B(fqd.u0(i3, bqdVar)) > 0.8f) {
                nnVar3.k(Integer.valueOf(fqd.u0(fqd.h6, bqdVar)));
            } else if (an.B(fqd.u0(i3, bqdVar)) < 0.2f) {
                nnVar3.k(Integer.valueOf(fqd.q1(0.5f, fqd.u0(fqd.u8, bqdVar))));
            } else {
                nnVar3.k(Integer.valueOf(xj8.H0(fqd.u0(i3, bqdVar))));
            }
            int i4 = fqd.ii;
            nnVar2.k(Integer.valueOf(fqd.u0(i4, bqdVar)));
            nnVar.k(Integer.valueOf(fqd.u0(i4, bqdVar)));
            j4bVar.setTextColor(fqd.u0(fqd.v8, bqdVar));
            cv1Var.setTextColor(fqd.u0(fqd.u8, bqdVar));
        }
        this.I = (byte) 0;
        this.x.c(mp7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        nn nnVar = this.w;
        if (j == 0) {
            nnVar.g(null, z2);
        } else {
            nnVar.j(j, z2);
        }
        bqd bqdVar = this.a;
        boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        mp7 mp7Var = this.H;
        if (mp7Var != null) {
            int i = mp7Var.a;
            if (i != 0) {
                nnVar.k(Integer.valueOf(i));
            } else {
                nnVar.k(Integer.valueOf(xj8.H0(mp7Var.c(a))));
            }
        } else {
            int i2 = fqd.m8;
            if (an.B(fqd.u0(i2, bqdVar)) > 0.8f) {
                nnVar.k(Integer.valueOf(fqd.u0(fqd.h6, bqdVar)));
            } else if (an.B(fqd.u0(i2, bqdVar)) < 0.2f) {
                nnVar.k(Integer.valueOf(fqd.q1(0.5f, fqd.v0(null, fqd.u8, false))));
            } else {
                nnVar.k(Integer.valueOf(xj8.H0(fqd.v0(null, i2, false))));
            }
        }
        mp7 mp7Var2 = this.H;
        nn nnVar2 = this.s;
        if (mp7Var2 != null) {
            nnVar2.k(Integer.valueOf(fr2.f(0.5f, mp7Var2.e(1, bqdVar), this.H.e(this.H.o(a) ? 4 : 2, bqdVar))));
        } else {
            nnVar2.k(Integer.valueOf(fqd.u0(fqd.ii, bqdVar)));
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
        a9b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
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
        bqd bqdVar = this.a;
        boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        mp7 mp7Var = this.H;
        if (mp7Var != null) {
            int h = mp7Var.h(a);
            boolean o = this.H.o(a);
            mp7 mp7Var2 = this.H;
            if (o) {
                j2 = (a ? mp7Var2.h : mp7Var2.g)[4];
            } else {
                j2 = mp7Var2.j(a);
            }
            nnVar.k(Integer.valueOf(fr2.f(0.5f, h, j2)));
        } else {
            nnVar.k(Integer.valueOf(fqd.u0(fqd.ii, bqdVar)));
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

    @Override // ypd
    public final void updateColors() {
        nn nnVar;
        nn nnVar2;
        cv1 cv1Var;
        j4b j4bVar;
        int j;
        nn nnVar3 = this.w;
        if (nnVar3 == null || (nnVar = this.s) == null || (nnVar2 = this.r) == null || (cv1Var = this.f) == null || (j4bVar = this.h) == null) {
            return;
        }
        bqd bqdVar = this.a;
        try {
            boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
            mp7 mp7Var = this.H;
            if (mp7Var != null) {
                int i = mp7Var.a;
                if (i != 0) {
                    nnVar3.k(Integer.valueOf(i));
                } else {
                    nnVar3.k(Integer.valueOf(xj8.H0(mp7Var.c(a))));
                }
                nnVar2.k(Integer.valueOf(fr2.f(0.25f, this.H.m(fqd.I.o()), -1)));
                byte b = this.I;
                if (b == 1) {
                    int e = this.H.e(1, bqdVar);
                    boolean o = this.H.o(a);
                    mp7 mp7Var2 = this.H;
                    nnVar.k(Integer.valueOf(fr2.f(0.5f, e, o ? mp7Var2.e(4, bqdVar) : mp7Var2.e(2, bqdVar))));
                } else {
                    mp7 mp7Var3 = this.H;
                    if (b == 2) {
                        int h = mp7Var3.h(a);
                        boolean o2 = this.H.o(a);
                        mp7 mp7Var4 = this.H;
                        if (o2) {
                            j = (a ? mp7Var4.h : mp7Var4.g)[4];
                        } else {
                            j = mp7Var4.j(a);
                        }
                        nnVar.k(Integer.valueOf(fr2.f(0.5f, h, j)));
                    } else {
                        nnVar.k(Integer.valueOf(fr2.f(0.25f, mp7Var3.m(fqd.I.o()), -1)));
                    }
                }
                int f = fr2.f(0.5f, this.H.m(a), this.H.n(a));
                int i2 = fqd.m8;
                if (fqd.d1(fqd.u0(i2, bqdVar))) {
                    j4bVar.setTextColor(fqd.z(a, fqd.u0(i2, bqdVar), f, fqd.u0(fqd.b8, bqdVar), f));
                } else {
                    j4bVar.setTextColor(f);
                }
                cv1Var.setTextColor(-1);
            } else {
                int i3 = fqd.m8;
                if (an.B(fqd.u0(i3, bqdVar)) > 0.8f) {
                    nnVar3.k(Integer.valueOf(fqd.u0(fqd.h6, bqdVar)));
                } else if (an.B(fqd.u0(i3, bqdVar)) < 0.2f) {
                    nnVar3.k(Integer.valueOf(fqd.q1(0.5f, fqd.u0(fqd.u8, bqdVar))));
                } else {
                    nnVar3.k(Integer.valueOf(xj8.H0(fqd.u0(i3, bqdVar))));
                }
                int i4 = fqd.ii;
                nnVar.k(Integer.valueOf(fqd.u0(i4, bqdVar)));
                nnVar2.k(Integer.valueOf(fqd.u0(i4, bqdVar)));
                j4bVar.setTextColor(fqd.u0(fqd.v8, bqdVar));
                cv1Var.setTextColor(fqd.u0(fqd.u8, bqdVar));
            }
            invalidate();
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }
}
