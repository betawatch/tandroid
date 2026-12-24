// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z1c implements ku5, qh9, z9d, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k3c b;

    public /* synthetic */ z1c(k3c k3cVar, byte b) {
        this.a = b;
        this.b = k3cVar;
    }

    @Override // z9d
    public final void e(int i, int i2) {
        k3c k3cVar = this.b;
        if (k3cVar.G1) {
            k3cVar.z0.getBackground();
            float scaleX = k3cVar.D0 != null ? (k3cVar.z0.getScaleX() - 1.0f) / (k3cVar.A1 - 1.0f) : 1.0f;
            k3cVar.z0.setTranslationX(i * scaleX);
            k3cVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            boolean N2 = yd2Var.N2(f);
            k3c k3cVar = this.b;
            if (!N2) {
                k3cVar.e1(2, true);
            } else if (yd2Var.getMessageObject().Y3()) {
                k3cVar.e1(3, true);
            } else {
                k3cVar.e1(1, true);
            }
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        k3c k3cVar = this.b;
        switch (b) {
            case 3:
                k3cVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                k3cVar.Q0(false);
                break;
            case 5:
                n0c n0cVar = k3cVar.w;
                if (n0cVar.j == 4294967296L) {
                    n0cVar.j = 0L;
                    n0cVar.k = 0L;
                    n0cVar.l = 0L;
                    n0cVar.m = 0L;
                    k3cVar.s1(false);
                    p0c.r1(false, false);
                }
                k3cVar.x = true;
                p0c.t1(true);
                k3cVar.e1(2, false);
                break;
            case 6:
                n0c n0cVar2 = k3cVar.w;
                if (p0c.b1() && p0c.I.j0.d != 0) {
                    j0c j0cVar = n0cVar2.y;
                    n0cVar2.j = j0cVar.d;
                    n0cVar2.k = j0cVar.e;
                    n0cVar2.l = j0cVar.f;
                    n0cVar2.m = j0cVar.g;
                    n0cVar2.n = j0cVar.h;
                    String str = j0cVar.c;
                    n0cVar2.o = str;
                    float f = j0cVar.k;
                    n0cVar2.p = f;
                    k3cVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        k3cVar.Y0 = null;
                    } else {
                        int size = k3cVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) k3cVar.W0.get(i2);
                                if (tL_wallPaper.pattern && n0cVar2.o.equals(tL_wallPaper.slug)) {
                                    k3cVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    k3cVar.x = true;
                    k3cVar.L0[1].a(k3cVar.Y0 != null, true);
                    k3cVar.s1(false);
                    p0c.r1(false, false);
                }
                Drawable background = k3cVar.z0.getBackground();
                if (background instanceof cp7) {
                    cp7 cp7Var = (cp7) background;
                    cp7Var.v(100, null);
                    boolean o = p0c.I.o();
                    float f2 = k3cVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            k3cVar.z0.getImageReceiver().U(cp7Var.h);
                        }
                        h01 h01Var = k3cVar.V0;
                        if (h01Var != null) {
                            h01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        k3cVar.n1 = -f2;
                    }
                }
                h01 h01Var2 = k3cVar.V0;
                if (h01Var2 != null) {
                    h01Var2.setProgress(k3cVar.n1);
                }
                p0c.t1(true);
                k3cVar.e1(2, false);
                break;
            default:
                n0c n0cVar3 = k3cVar.w;
                if (n0cVar3.j == 4294967296L) {
                    n0cVar3.j = 0L;
                    n0cVar3.k = 0L;
                    n0cVar3.l = 0L;
                    n0cVar3.m = 0L;
                    k3cVar.s1(false);
                    p0c.r1(false, false);
                }
                k3cVar.x = true;
                p0c.t1(true);
                k3cVar.e1(2, false);
                break;
        }
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        k3c k3cVar = this.b;
        if (k3cVar.D1 instanceof kad) {
            return;
        }
        Drawable s = imageReceiver.s();
        if (!z || s == null) {
            return;
        }
        l2c l2cVar = k3cVar.a;
        bm.q(s);
        l2cVar.k(k3cVar.R0(s), s, Float.valueOf(k3cVar.n1));
        if (!z2 && k3cVar.H1 && k3cVar.y1 == null) {
            k3cVar.z0.getImageReceiver().B0 = false;
            k3cVar.o1();
            k3cVar.z0.getImageReceiver().B0 = true;
        }
        k3cVar.Y0();
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
