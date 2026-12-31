// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo2 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ss7 c;

    public /* synthetic */ xo2(ss7 ss7Var, boolean z, byte b) {
        this.a = b;
        this.c = ss7Var;
        this.b = z;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        xpa xpaVar;
        TLRPC.PhotoSize y;
        byte b = this.a;
        int i = 0;
        boolean z = this.b;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                fp2 fp2Var = (fp2) ss7Var;
                jxb jxbVar = (jxb) obj2;
                if (jxbVar == null) {
                    qoh.f(new j41((FrameLayout) fp2Var.b, fp2Var.K0), 1, z);
                    fp2Var.m1.C(0);
                    break;
                } else {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", jxbVar.text);
                    ViewGroup viewGroup = fp2Var.b;
                    if (!equals) {
                        qp8.v((FrameLayout) viewGroup, fp2Var.K0, jxbVar, false);
                        break;
                    } else {
                        qoh.f(new j41((FrameLayout) viewGroup, fp2Var.K0), 2, z);
                        fp2Var.m1.C(0);
                        break;
                    }
                }
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) ss7Var;
                Integer num = (Integer) obj;
                jxb jxbVar2 = (jxb) obj2;
                RectF rectF = ProfileActivity.o7;
                if (!profileActivity.i2()) {
                    if (j41.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            j41.l(null, profileActivity, z).j();
                        } else if (num.intValue() == 2) {
                            j41.l(nth.s(profileActivity.h1), profileActivity, z).j();
                        } else if (jxbVar2 != null) {
                            j41.c0(jxbVar2);
                        }
                    }
                    k44 k44Var = profileActivity.b2;
                    if (k44Var != null) {
                        k44Var.j();
                        break;
                    }
                }
                break;
            default:
                neb nebVar = (neb) ss7Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = nebVar.c;
                if (obj != null && nebVar.t2 == null && !nebVar.a0 && nebVar.I()) {
                    if (!z) {
                        nebVar.i0(false, true);
                        nebVar.U0.a(nebVar.S1);
                        ka9 ka9Var = nebVar.S0;
                        boolean z2 = nebVar.S1 == 1;
                        ka9Var.r0 = -1.0f;
                        ka9Var.s0 = z2;
                        ka9Var.invalidate();
                        nebVar.d(false);
                        boolean z3 = obj instanceof ds6;
                        if (!z3) {
                            if (obj instanceof bbb) {
                                bbb bbbVar = (bbb) obj;
                                if (bbbVar.L == null && !bbbVar.v()) {
                                    nebVar.i1.c("Failed to load draft");
                                    gg7.w1(i2).S1().w.b(bbbVar);
                                    break;
                                } else {
                                    bbbVar.J0 = nebVar.z0;
                                    bbbVar.K0 = nebVar.A0;
                                    nebVar.S1 = bbbVar.K ? 1 : 0;
                                    bbbVar.M0 = bitmap;
                                    nebVar.P1 = false;
                                    nebVar.E0.n(bbbVar);
                                    nebVar.O1 = bbbVar;
                                    if (z3) {
                                        ra1.a(i2, bbbVar);
                                    }
                                    nebVar.J(1, true);
                                }
                            }
                        } else {
                            ds6 ds6Var = (ds6) obj;
                            if (ds6Var.b && !ds6Var.d()) {
                                i = 1;
                            }
                            nebVar.S1 = i;
                            bbb l = bbb.l(ds6Var);
                            l.M0 = bitmap;
                            l.J0 = nebVar.z0;
                            l.K0 = nebVar.A0;
                            l.z();
                            nebVar.P1 = true;
                            if (nebVar.E0.i()) {
                                nebVar.K1 = null;
                                l.P = 1.0f;
                                if (nebVar.E0.l(l)) {
                                    nebVar.O1 = bbb.a(nebVar.E0.getLayout(), nebVar.E0.getContent());
                                }
                                nebVar.m0(true);
                            } else {
                                l.A();
                                nebVar.O1 = l;
                                if (z3) {
                                    ra1.a(i2, l);
                                }
                                nebVar.J(1, true);
                            }
                        }
                    } else if (nebVar.O1 != null) {
                        nebVar.t();
                        nebVar.O1.j = true;
                        if (obj instanceof ds6) {
                            sdb sdbVar = nebVar.z1;
                            sdbVar.U(sdbVar.b0(((ds6) obj).I, false));
                        } else if (obj instanceof TLObject) {
                            sdb sdbVar2 = nebVar.z1;
                            TLObject tLObject = (TLObject) obj;
                            sdbVar2.V1 = true;
                            c38 c38Var = sdbVar2.v0;
                            float f = (!(tLObject instanceof TLRPC.Photo) || (y = le4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) == null) ? 1.0f : y.w / y.h;
                            if (f > 1.0f) {
                                float floor = (float) Math.floor(Math.max(sdbVar2.x1, c38Var.getMeasuredWidth()) * 0.5d);
                                xpaVar = new xpa(floor, floor / f);
                            } else {
                                float floor2 = (float) Math.floor(Math.max(sdbVar2.y1, c38Var.getMeasuredHeight()) * 0.5d);
                                xpaVar = new xpa(f * floor2, floor2);
                            }
                            bf8 bf8Var = new bf8(sdbVar2.getContext(), sdbVar2.V(), xpaVar, tLObject);
                            bf8Var.setDelegate(sdbVar2);
                            c38Var.addView(bf8Var);
                            sdbVar2.W();
                            sdbVar2.U(bf8Var);
                        }
                        nebVar.d(false);
                    }
                    uw4 uw4Var = nebVar.Q0;
                    if (uw4Var != null) {
                        nebVar.p2 = uw4Var.e.d0();
                        nebVar.q2 = nebVar.Q0.getSelectedAlbum();
                        break;
                    }
                }
                break;
        }
    }
}
