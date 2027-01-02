// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn2 implements vjf, vu7, wjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo2 b;

    public /* synthetic */ zn2(jo2 jo2Var, byte b) {
        this.a = b;
        this.b = jo2Var;
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = jo2.O1;
        Object obj = zefVar.H;
        boolean z4 = obj instanceof jlb;
        jo2 jo2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof w8d) {
                w8d w8dVar = (w8d) obj;
                long j2 = w8dVar.id;
                boolean v = hif.v(w8dVar);
                jlb jlbVar = jo2Var.o1;
                z = jlbVar != null && ((w8dVar.bot && w8dVar.bot_can_edit) || lc2.y(27, jlbVar));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        jlb jlbVar2 = (jlb) obj;
        long j3 = -jlbVar2.id;
        boolean V = lc2.V(jlbVar2);
        jlb jlbVar3 = jo2Var.o1;
        z = jlbVar3 != null && (jlbVar2.creator || lc2.y(27, jlbVar3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            uv5 I = uv5.I(jo2Var.c, null, view);
            I.b(R.drawable.msg_cancel, md6.M0(2131751838, null), new om1(jo2Var, z2, z3, j, (byte) 2), true);
            I.Z(jo2Var.t1.d.c1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        jlb jlbVar;
        byte b = this.a;
        jo2 jo2Var = this.b;
        zef zefVar = (zef) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                jo2Var.C0(zefVar);
                break;
            case 1:
            default:
                int i = jo2.O1;
                jo2Var.z0(zefVar);
                break;
            case 2:
                int i2 = jo2.O1;
                jo2Var.C0(zefVar);
                break;
            case 3:
                int i3 = jo2.O1;
                e eVar = jo2Var.s1;
                if (!jo2Var.z0(zefVar)) {
                    int i4 = zefVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = zefVar.H;
                            if (obj3 instanceof jlb) {
                                jlb jlbVar2 = (jlb) obj3;
                                z = lc2.V(jlbVar2);
                                j = -jlbVar2.id;
                                jlbVar = jlbVar2;
                            } else if (obj3 instanceof w8d) {
                                j = ((w8d) obj3).id;
                                jlbVar = null;
                            }
                            int b2 = noh.b(jo2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        sr2.u(null, z ? 2131751853 : 2131751850, new d41((FrameLayout) jo2Var.b, jo2Var.K0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    ux5 ux5Var = new ux5(jo2Var.getContext(), jlbVar, null, jo2Var.s1, jo2Var.K0);
                                    ux5Var.r1 = new d41((FrameLayout) jo2Var.b, jo2Var.K0);
                                    ux5Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof ku1) {
                                    ku1 ku1Var = (ku1) eVar;
                                    jlb jlbVar3 = ku1Var.e;
                                    w8d l = ku1Var.l();
                                    if ((jlbVar3 != null && jlbVar3.id == (-j)) || (l != null && l.id == j)) {
                                        jo2Var.dismiss();
                                        break;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                if (j > 0) {
                                    bundle.putLong("user_id", j);
                                } else {
                                    bundle.putLong("chat_id", -j);
                                }
                                if (!lc2.c0(jlbVar)) {
                                    eVar.presentFragment(new ku1(bundle));
                                } else if (lc2.a(jlbVar)) {
                                    ku1 ku1Var2 = new ku1(bundle);
                                    dp4.a(ku1Var2, gg7.a(j, rd7.w1(jo2Var.a).d4.getLong(tm6.o(jlbVar.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(ku1Var2);
                                } else {
                                    eVar.presentFragment(new n6f(bundle));
                                }
                                jo2Var.dismiss();
                                break;
                            }
                        } else {
                            jo2Var.m1.E(1);
                            jo2Var.F1.e();
                            break;
                        }
                    } else {
                        jo2Var.p1 = !jo2Var.p1;
                        rd7.w1(jo2Var.a).x5(jo2Var.n1, jo2Var.p1);
                        if (!(view instanceof zre)) {
                            jo2Var.t1.d.j3.O(false);
                            break;
                        } else {
                            ((zre) view).getCheckBox().c(jo2Var.p1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        jbg jbgVar = mbgVar.a;
        wr5 f = jbgVar.f(527);
        jo2 jo2Var = this.b;
        jo2Var.M1 = f;
        jo2Var.N1 = jbgVar.f(519);
        jo2Var.y1.j(pm.M(56.0f) + jo2Var.M1.b, jo2Var.M1.d, false);
        jo2Var.A1.invalidate();
        return mbg.b;
    }
}
