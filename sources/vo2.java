// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo2 implements wjf, lx7, xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fp2 b;

    public /* synthetic */ vo2(fp2 fp2Var, byte b) {
        this.a = b;
        this.b = fp2Var;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        nbg nbgVar = qbgVar.a;
        ut5 f = nbgVar.f(527);
        fp2 fp2Var = this.b;
        fp2Var.M1 = f;
        fp2Var.N1 = nbgVar.f(519);
        fp2Var.y1.j(pm.M(56.0f) + fp2Var.M1.b, fp2Var.M1.d, false);
        fp2Var.A1.invalidate();
        return qbg.b;
    }

    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = fp2.O1;
        Object obj = affVar.H;
        boolean z4 = obj instanceof iqb;
        fp2 fp2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof s8d) {
                s8d s8dVar = (s8d) obj;
                long j2 = s8dVar.id;
                boolean v = iif.v(s8dVar);
                iqb iqbVar = fp2Var.o1;
                z = iqbVar != null && ((s8dVar.bot && s8dVar.bot_can_edit) || gd2.y(27, iqbVar));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        iqb iqbVar2 = (iqb) obj;
        long j3 = -iqbVar2.id;
        boolean V = gd2.V(iqbVar2);
        iqb iqbVar3 = fp2Var.o1;
        z = iqbVar3 != null && (iqbVar2.creator || gd2.y(27, iqbVar3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            wx5 I = wx5.I(fp2Var.c, null, view);
            I.b(R.drawable.msg_cancel, rf6.M0(2131751838, null), new vm1(fp2Var, z2, z3, j, (byte) 2), true);
            I.Z(fp2Var.t1.d.c1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        iqb iqbVar;
        byte b = this.a;
        fp2 fp2Var = this.b;
        aff affVar = (aff) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                fp2Var.B0(affVar);
                break;
            case 1:
            default:
                int i = fp2.O1;
                fp2Var.y0(affVar);
                break;
            case 2:
                int i2 = fp2.O1;
                fp2Var.B0(affVar);
                break;
            case 3:
                int i3 = fp2.O1;
                e eVar = fp2Var.s1;
                if (!fp2Var.y0(affVar)) {
                    int i4 = affVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = affVar.H;
                            if (obj3 instanceof iqb) {
                                iqb iqbVar2 = (iqb) obj3;
                                z = gd2.V(iqbVar2);
                                j = -iqbVar2.id;
                                iqbVar = iqbVar2;
                            } else if (obj3 instanceof s8d) {
                                j = ((s8d) obj3).id;
                                iqbVar = null;
                            }
                            int b2 = qoh.b(fp2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        os2.v(null, z ? 2131751853 : 2131751850, new j41((FrameLayout) fp2Var.b, fp2Var.K0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    wz5 wz5Var = new wz5(fp2Var.getContext(), iqbVar, null, fp2Var.s1, fp2Var.K0);
                                    wz5Var.r1 = new j41((FrameLayout) fp2Var.b, fp2Var.K0);
                                    wz5Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof wu1) {
                                    wu1 wu1Var = (wu1) eVar;
                                    iqb iqbVar3 = wu1Var.e;
                                    s8d h = wu1Var.h();
                                    if ((iqbVar3 != null && iqbVar3.id == (-j)) || (h != null && h.id == j)) {
                                        fp2Var.dismiss();
                                        break;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                if (j > 0) {
                                    bundle.putLong("user_id", j);
                                } else {
                                    bundle.putLong("chat_id", -j);
                                }
                                if (!gd2.c0(iqbVar)) {
                                    eVar.presentFragment(new wu1(bundle));
                                } else if (gd2.a(iqbVar)) {
                                    wu1 wu1Var2 = new wu1(bundle);
                                    xq4.a(wu1Var2, vi7.a(j, gg7.w1(fp2Var.a).d4.getLong(zo6.n(iqbVar.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(wu1Var2);
                                } else {
                                    eVar.presentFragment(new l6f(bundle));
                                }
                                fp2Var.dismiss();
                                break;
                            }
                        } else {
                            fp2Var.m1.C(1);
                            fp2Var.F1.e();
                            break;
                        }
                    } else {
                        fp2Var.p1 = !fp2Var.p1;
                        gg7.w1(fp2Var.a).x5(fp2Var.n1, fp2Var.p1);
                        if (!(view instanceof ure)) {
                            fp2Var.t1.d.j3.O(false);
                            break;
                        } else {
                            ((ure) view).getCheckBox().c(fp2Var.p1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
