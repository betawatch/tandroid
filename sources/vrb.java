// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vrb implements no5, a99, jyc, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ftb b;

    public /* synthetic */ vrb(ftb ftbVar, byte b) {
        this.a = b;
        this.b = ftbVar;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        if (view instanceof ec2) {
            ec2 ec2Var = (ec2) view;
            boolean E2 = ec2Var.E2(f);
            ftb ftbVar = this.b;
            if (!E2) {
                ftbVar.c1(2, true);
            } else if (ec2Var.getMessageObject().O3()) {
                ftbVar.c1(3, true);
            } else {
                ftbVar.c1(1, true);
            }
        }
    }

    @Override // jyc
    public final void e(int i, int i2) {
        ftb ftbVar = this.b;
        if (ftbVar.G1) {
            ftbVar.z0.getBackground();
            float scaleX = ftbVar.D0 != null ? (ftbVar.z0.getScaleX() - 1.0f) / (ftbVar.A1 - 1.0f) : 1.0f;
            ftbVar.z0.setTranslationX(i * scaleX);
            ftbVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // no5
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ftb ftbVar = this.b;
        if (ftbVar.D1 instanceof uyc) {
            return;
        }
        Drawable t = imageReceiver.t();
        if (!z || t == null) {
            return;
        }
        gsb gsbVar = ftbVar.a;
        gl.q(t);
        gsbVar.k(ftbVar.P0(t), t, Float.valueOf(ftbVar.n1));
        if (!z2 && ftbVar.H1 && ftbVar.y1 == null) {
            ftbVar.z0.getImageReceiver().B0 = false;
            ftbVar.m1();
            ftbVar.z0.getImageReceiver().B0 = true;
        }
        ftbVar.W0();
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        ftb ftbVar = this.b;
        switch (b) {
            case 3:
                ftbVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                ftbVar.O0(false);
                break;
            case 5:
                nqb nqbVar = ftbVar.w;
                if (nqbVar.j == 4294967296L) {
                    nqbVar.j = 0L;
                    nqbVar.k = 0L;
                    nqbVar.l = 0L;
                    nqbVar.m = 0L;
                    ftbVar.q1(false);
                    pqb.r1(false, false);
                }
                ftbVar.x = true;
                pqb.t1(true);
                ftbVar.c1(2, false);
                break;
            case 6:
                nqb nqbVar2 = ftbVar.w;
                if (pqb.a1() && pqb.I.j0.d != 0) {
                    jqb jqbVar = nqbVar2.y;
                    nqbVar2.j = jqbVar.d;
                    nqbVar2.k = jqbVar.e;
                    nqbVar2.l = jqbVar.f;
                    nqbVar2.m = jqbVar.g;
                    nqbVar2.n = jqbVar.h;
                    String str = jqbVar.c;
                    nqbVar2.o = str;
                    float f = jqbVar.k;
                    nqbVar2.p = f;
                    ftbVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        ftbVar.Y0 = null;
                    } else {
                        int size = ftbVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) ftbVar.W0.get(i2);
                                if (tL_wallPaper.pattern && nqbVar2.o.equals(tL_wallPaper.slug)) {
                                    ftbVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    ftbVar.x = true;
                    ftbVar.L0[1].a(ftbVar.Y0 != null, true);
                    ftbVar.q1(false);
                    pqb.r1(false, false);
                }
                Drawable background = ftbVar.z0.getBackground();
                if (background instanceof pi7) {
                    pi7 pi7Var = (pi7) background;
                    pi7Var.r(100, null);
                    boolean o = pqb.I.o();
                    float f2 = ftbVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            ftbVar.z0.getImageReceiver().W(pi7Var.k);
                        }
                        cz0 cz0Var = ftbVar.V0;
                        if (cz0Var != null) {
                            cz0Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        ftbVar.n1 = -f2;
                    }
                }
                cz0 cz0Var2 = ftbVar.V0;
                if (cz0Var2 != null) {
                    cz0Var2.setProgress(ftbVar.n1);
                }
                pqb.t1(true);
                ftbVar.c1(2, false);
                break;
            default:
                nqb nqbVar3 = ftbVar.w;
                if (nqbVar3.j == 4294967296L) {
                    nqbVar3.j = 0L;
                    nqbVar3.k = 0L;
                    nqbVar3.l = 0L;
                    nqbVar3.m = 0L;
                    ftbVar.q1(false);
                    pqb.r1(false, false);
                }
                ftbVar.x = true;
                pqb.t1(true);
                ftbVar.c1(2, false);
                break;
        }
    }

    @Override // no5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // no5
    public final void z(int i, Drawable drawable) {
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
