// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ywb implements xr5, rd9, a4d, td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jyb b;

    public /* synthetic */ ywb(jyb jybVar, byte b) {
        this.a = b;
        this.b = jybVar;
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            boolean C2 = qd2Var.C2(f);
            jyb jybVar = this.b;
            if (!C2) {
                jybVar.d1(2, true);
            } else if (qd2Var.getMessageObject().P3()) {
                jybVar.d1(3, true);
            } else {
                jybVar.d1(1, true);
            }
        }
    }

    @Override // a4d
    public final void h(int i, int i2) {
        jyb jybVar = this.b;
        if (jybVar.G1) {
            jybVar.z0.getBackground();
            float scaleX = jybVar.D0 != null ? (jybVar.z0.getScaleX() - 1.0f) / (jybVar.A1 - 1.0f) : 1.0f;
            jybVar.z0.setTranslationX(i * scaleX);
            jybVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        jyb jybVar = this.b;
        switch (b) {
            case 3:
                jybVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                jybVar.P0(false);
                break;
            case 5:
                qvb qvbVar = jybVar.w;
                if (qvbVar.j == 4294967296L) {
                    qvbVar.j = 0L;
                    qvbVar.k = 0L;
                    qvbVar.l = 0L;
                    qvbVar.m = 0L;
                    jybVar.r1(false);
                    svb.t1(false, false);
                }
                jybVar.x = true;
                svb.v1(true);
                jybVar.d1(2, false);
                break;
            case 6:
                qvb qvbVar2 = jybVar.w;
                if (svb.c1() && svb.I.j0.d != 0) {
                    mvb mvbVar = qvbVar2.y;
                    qvbVar2.j = mvbVar.d;
                    qvbVar2.k = mvbVar.e;
                    qvbVar2.l = mvbVar.f;
                    qvbVar2.m = mvbVar.g;
                    qvbVar2.n = mvbVar.h;
                    String str = mvbVar.c;
                    qvbVar2.o = str;
                    float f = mvbVar.k;
                    qvbVar2.p = f;
                    jybVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        jybVar.Y0 = null;
                    } else {
                        int size = jybVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) jybVar.W0.get(i2);
                                if (tL_wallPaper.pattern && qvbVar2.o.equals(tL_wallPaper.slug)) {
                                    jybVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    jybVar.x = true;
                    jybVar.L0[1].a(jybVar.Y0 != null, true);
                    jybVar.r1(false);
                    svb.t1(false, false);
                }
                Drawable background = jybVar.z0.getBackground();
                if (background instanceof em7) {
                    em7 em7Var = (em7) background;
                    em7Var.u(100, null);
                    boolean o = svb.I.o();
                    float f2 = jybVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            jybVar.z0.getImageReceiver().W(em7Var.h);
                        }
                        f01 f01Var = jybVar.V0;
                        if (f01Var != null) {
                            f01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        jybVar.n1 = -f2;
                    }
                }
                f01 f01Var2 = jybVar.V0;
                if (f01Var2 != null) {
                    f01Var2.setProgress(jybVar.n1);
                }
                svb.v1(true);
                jybVar.d1(2, false);
                break;
            default:
                qvb qvbVar3 = jybVar.w;
                if (qvbVar3.j == 4294967296L) {
                    qvbVar3.j = 0L;
                    qvbVar3.k = 0L;
                    qvbVar3.l = 0L;
                    qvbVar3.m = 0L;
                    jybVar.r1(false);
                    svb.t1(false, false);
                }
                jybVar.x = true;
                svb.v1(true);
                jybVar.d1(2, false);
                break;
        }
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        jyb jybVar = this.b;
        if (jybVar.D1 instanceof k4d) {
            return;
        }
        Drawable t = imageReceiver.t();
        if (!z || t == null) {
            return;
        }
        kxb kxbVar = jybVar.a;
        ul.q(t);
        kxbVar.a(jybVar.Q0(t), t, Float.valueOf(jybVar.n1));
        if (!z2 && jybVar.H1 && jybVar.y1 == null) {
            jybVar.z0.getImageReceiver().B0 = false;
            jybVar.n1();
            jybVar.z0.getImageReceiver().B0 = true;
        }
        jybVar.X0();
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
