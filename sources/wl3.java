// default package

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl3 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wl3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fkc
    public final void a(Object obj) {
        hvb hvbVar;
        hvb hvbVar2;
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((cm3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                kh7.s1(((jm3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                z3a z3aVar = (z3a) ((qn3) obj2);
                yk3 yk3Var = z3aVar.L0;
                if (user != null) {
                    rl3 rl3Var = yk3Var.M0;
                    if (rl3Var != null) {
                        rl3Var.g3();
                    }
                    kh7.s1(yk3Var.K0).H3(null, user, null, 0, null, false, false);
                    z3aVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                dp3 dp3Var = (dp3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (dp3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(dp3Var.B())) {
                            if (dp3Var.J == null) {
                                dp3Var.J = dp3Var.B();
                            }
                            dp3Var.G(false);
                            dp3Var.y(charSequence2);
                            dp3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    dp3Var.getClass();
                    break;
                }
                break;
            case 4:
                fs3 fs3Var = (fs3) obj2;
                emc emcVar = (emc) obj;
                e97 e97Var = fs3Var.c;
                if (e97Var != null) {
                    e97Var.r0 = emcVar;
                    MediaController.z().j0(fs3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                zx3 zx3Var = (zx3) obj2;
                if (zx3Var != null) {
                    zx3Var.run();
                    break;
                }
                break;
            case 7:
                l54 l54Var = (l54) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (l54Var.e ? 2 : l54Var.d ? 0 : 1)) {
                    l54Var.d = intValue == 0;
                    l54Var.e = intValue == 2;
                    op0 op0Var = l54Var.h;
                    if (op0Var != null) {
                        op0Var.a(Boolean.valueOf(l54Var.c), Boolean.valueOf(l54Var.d), Boolean.valueOf(l54Var.e));
                    }
                    if (l54Var.d && l54Var.getParentLayout() != null) {
                        for (e eVar : l54Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof rl3) {
                                jk3 jk3Var = ((rl3) eVar).H3;
                                if (jk3Var.c()) {
                                    jk3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((nk4) obj2).e.g0(true);
                break;
            case 9:
                tn4 tn4Var = (tn4) obj2;
                tn4Var.h(-1.0f);
                pl.f3(new vh4(tn4Var, (Runnable) obj, (byte) 7), 80L);
                break;
            case 10:
                ((cx4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + pl.M(80.0f)).setDuration(250L).setInterpolator(hb.w).start();
                break;
            case 11:
                ((jz4) obj2).F((TLObject) obj);
                break;
            case 12:
                ((p15) obj2).a();
                break;
            case 13:
                ((sa) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 14:
                String str = (String) obj;
                b95.m("approve session", str);
                ((p85) obj2).a(str);
                break;
            case 15:
                s95 s95Var = (s95) obj2;
                s95Var.w = s95Var.d[((Integer) obj).intValue()];
                s95Var.Z(true);
                break;
            case 16:
                ((cd5) obj2).c();
                break;
            case 17:
                ((ik5) obj2).c(true);
                break;
            case 18:
                rk5 rk5Var = (rk5) obj2;
                rk5Var.f = (ArrayList) obj;
                wa waVar = rk5Var.a;
                if (waVar.H) {
                    waVar.g3.O(true);
                    break;
                }
                break;
            case 19:
                du5 du5Var = (du5) obj2;
                oja ojaVar = (oja) obj;
                eh9 eh9Var = du5Var.a;
                if (ojaVar != null) {
                    float currentWeight = eh9Var.getCurrentWeight();
                    ojaVar.f = currentWeight;
                    double d = du5Var.p;
                    if (d > 0.0d) {
                        ojaVar.f = (float) ((d / du5Var.q) * currentWeight);
                    }
                    if (ojaVar.a.n() == 4) {
                        ojaVar.k *= ojaVar.f;
                    }
                }
                u38 painting = eh9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new p38(painting, ojaVar, b2));
                    break;
                }
                break;
            case 20:
                String str2 = LaunchActivity.C1;
                ((d56) obj2).run();
                break;
            case 21:
                ((u86) obj2).k1((HashMap) obj);
                break;
            case 22:
                na6 na6Var = (na6) obj2;
                Long l = (Long) obj;
                int i2 = na6Var.b;
                na6Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : kh7.s1(i2).X1(l);
                if (X1 == null || !X1.bot) {
                    wub.y(null, 2131747812, na6.d(), null);
                    break;
                } else {
                    ir0.a(LaunchActivity.S(), i2, X1);
                    break;
                }
                break;
            case 23:
                ((zc6) obj2).d0();
                break;
            case 24:
                ml6 ml6Var = (ml6) obj2;
                String str3 = (String) obj;
                ef4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    ml6Var.b.setLoading(false);
                    break;
                }
                break;
            case 25:
                cm6 cm6Var = (cm6) obj2;
                List list = (List) obj;
                if (cm6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        llc llcVar = (llc) list.get(0);
                        Context context = cm6Var.getContext();
                        ki0 a = gm4.a(context, llcVar);
                        dm6 dm6Var = cm6Var.h0;
                        hvbVar = ((e) dm6Var).resourceProvider;
                        rqb rqbVar = new rqb(context, hvbVar);
                        if (a.b != null) {
                            rqbVar.g(ag6.M0(2131750480, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            rqbVar.g(ag6.M0(2131750477, null), ag6.a0(null, null, 2131750476, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            rqbVar.g(ag6.M0(2131750478, null), a.c.startsWith("+") ? nd8.g().f(a.c) : a.c, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(rqbVar, j0f.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        hvbVar2 = ((e) dm6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, context);
                        String M0 = ag6.M0(2131750474, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131750475, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(ag6.M0(2131750479, null), new y54(cm6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        qdVar.setOnDismissListener(new lf(cm6Var, qdVar, zArr, (byte) 6));
                        cm6Var.d0 = qdVar;
                        qdVar.show();
                        break;
                    } else {
                        cm6Var.t(false);
                        break;
                    }
                }
                break;
            case 26:
                a38 a38Var = (a38) obj2;
                TextureView textureView = (TextureView) obj;
                a38Var.y0 = textureView;
                if (textureView != null) {
                    a38Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            case 27:
                ga7 ga7Var = (ga7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = ga7Var.e.a;
                l97 l97Var = ga7Var.f;
                if (((da7) arrayList.get(l97Var.getCurrentPosition())).a != num.intValue()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (((da7) arrayList.get(i3)).a == num.intValue()) {
                                i = i3;
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (l97Var.getCurrentPosition() != i) {
                        l97Var.D(i);
                        break;
                    }
                }
                break;
            case 28:
                aa7 aa7Var = (aa7) obj2;
                aa7Var.n.y(aa7Var.f.U((View) obj));
                break;
            default:
                eb7 eb7Var = (eb7) obj2;
                Integer num2 = (Integer) obj;
                eb7Var.getClass();
                boolean z = num2.intValue() - eb7Var.d.d > pl.M(20.0f);
                eb7Var.b0 = z;
                float f = eb7Var.c0;
                if (z) {
                    f = Math.min(f, (eb7Var.F.getHeight() - num2.intValue()) - eb7Var.d0.getMeasuredHeight());
                }
                eb7Var.d0.animate().translationY(f - eb7Var.d0.getTop()).setDuration(250L).setInterpolator(hb.w).start();
                break;
        }
    }
}
