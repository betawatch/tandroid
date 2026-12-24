// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v9c implements b06, jo9, pjd, we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hbc b;

    public /* synthetic */ v9c(hbc hbcVar, byte b) {
        this.a = b;
        this.b = hbcVar;
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            boolean N2 = eg2Var.N2(f);
            hbc hbcVar = this.b;
            if (!N2) {
                hbcVar.l1(2, true);
            } else if (eg2Var.getMessageObject().a4()) {
                hbcVar.l1(3, true);
            } else {
                hbcVar.l1(1, true);
            }
        }
    }

    @Override // pjd
    public final void j(int i, int i2) {
        hbc hbcVar = this.b;
        if (hbcVar.J1) {
            hbcVar.C0.getBackground();
            float scaleX = hbcVar.G0 != null ? (hbcVar.C0.getScaleX() - 1.0f) / (hbcVar.D1 - 1.0f) : 1.0f;
            hbcVar.C0.setTranslationX(i * scaleX);
            hbcVar.C0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        hbc hbcVar = this.b;
        if (hbcVar.G1 instanceof zjd) {
            return;
        }
        Drawable s = imageReceiver.s();
        if (!z || s == null) {
            return;
        }
        iac iacVar = hbcVar.a;
        cn.q(s);
        iacVar.k(hbcVar.Y0(s), s, Float.valueOf(hbcVar.q1));
        if (!z2 && hbcVar.K1 && hbcVar.B1 == null) {
            hbcVar.C0.getImageReceiver().E0 = false;
            hbcVar.v1();
            hbcVar.C0.getImageReceiver().E0 = true;
        }
        hbcVar.f1();
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        hbc hbcVar = this.b;
        switch (b) {
            case 3:
                hbcVar.x0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                hbcVar.X0(false);
                break;
            case 5:
                j8c j8cVar = hbcVar.w;
                if (j8cVar.j == 4294967296L) {
                    j8cVar.j = 0L;
                    j8cVar.k = 0L;
                    j8cVar.l = 0L;
                    j8cVar.m = 0L;
                    hbcVar.z1(false);
                    l8c.s1(false, false);
                }
                hbcVar.x = true;
                l8c.u1(true);
                hbcVar.l1(2, false);
                break;
            case 6:
                j8c j8cVar2 = hbcVar.w;
                if (l8c.c1() && l8c.I.m0.d != 0) {
                    g8c g8cVar = j8cVar2.y;
                    j8cVar2.j = g8cVar.d;
                    j8cVar2.k = g8cVar.e;
                    j8cVar2.l = g8cVar.f;
                    j8cVar2.m = g8cVar.g;
                    j8cVar2.n = g8cVar.h;
                    String str = g8cVar.c;
                    j8cVar2.o = str;
                    float f = g8cVar.k;
                    j8cVar2.p = f;
                    hbcVar.q1 = f;
                    if (str == null || "c".equals(str)) {
                        hbcVar.b1 = null;
                    } else {
                        int size = hbcVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) hbcVar.Z0.get(i2);
                                if (tL_wallPaper.pattern && j8cVar2.o.equals(tL_wallPaper.slug)) {
                                    hbcVar.b1 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    hbcVar.x = true;
                    hbcVar.O0[1].a(hbcVar.b1 != null, true);
                    hbcVar.z1(false);
                    l8c.s1(false, false);
                }
                Drawable background = hbcVar.C0.getBackground();
                if (background instanceof dv7) {
                    dv7 dv7Var = (dv7) background;
                    dv7Var.v(100, null);
                    boolean o = l8c.I.o();
                    float f2 = hbcVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            hbcVar.C0.getImageReceiver().V(dv7Var.h);
                        }
                        a21 a21Var = hbcVar.Y0;
                        if (a21Var != null) {
                            a21Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        hbcVar.q1 = -f2;
                    }
                }
                a21 a21Var2 = hbcVar.Y0;
                if (a21Var2 != null) {
                    a21Var2.setProgress(hbcVar.q1);
                }
                l8c.u1(true);
                hbcVar.l1(2, false);
                break;
            default:
                j8c j8cVar3 = hbcVar.w;
                if (j8cVar3.j == 4294967296L) {
                    j8cVar3.j = 0L;
                    j8cVar3.k = 0L;
                    j8cVar3.l = 0L;
                    j8cVar3.m = 0L;
                    hbcVar.z1(false);
                    l8c.s1(false, false);
                }
                hbcVar.x = true;
                l8c.u1(true);
                hbcVar.l1(2, false);
                break;
        }
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}
