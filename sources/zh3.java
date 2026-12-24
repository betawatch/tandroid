// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.TextureView;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh3 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c2, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018f  */
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        vi0 vi0Var;
        k0c k0cVar;
        k0c k0cVar2;
        int i;
        TLRPC.User f;
        byte b = this.a;
        byte b2 = 6;
        int i2 = 0;
        byte b3 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ii3) obj2).j0(true);
                break;
            case 1:
                ((ym3) obj2).M((TLRPC.User) obj);
                break;
            case 2:
                pk7.u1(((fn3) obj2).Q).J3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 3:
                TLRPC.User user = (TLRPC.User) obj;
                b8a b8aVar = (b8a) ((mo3) obj2);
                ul3 ul3Var = b8aVar.L0;
                if (user != null) {
                    om3 om3Var = ul3Var.M0;
                    if (om3Var != null) {
                        om3Var.g3();
                    }
                    pk7.u1(ul3Var.K0).J3(null, user, null, 0, null, false, false);
                    b8aVar.Q(user.id, user);
                    break;
                }
                break;
            case 4:
                cq3 cq3Var = (cq3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (cq3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(cq3Var.B())) {
                            if (cq3Var.J == null) {
                                cq3Var.J = cq3Var.B();
                            }
                            cq3Var.G(false);
                            cq3Var.y(charSequence2);
                            cq3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    cq3Var.getClass();
                    break;
                }
                break;
            case 5:
                ft3 ft3Var = (ft3) obj2;
                fsc fscVar = (fsc) obj;
                fc7 fc7Var = ft3Var.c;
                if (fc7Var != null) {
                    fc7Var.r0 = fscVar;
                    MediaController.y().e0(ft3Var.c, false, true, false);
                    break;
                }
                break;
            case 6:
                ((Runnable) obj2).run();
                break;
            case 7:
                nz3 nz3Var = (nz3) obj2;
                if (nz3Var != null) {
                    nz3Var.run();
                    break;
                }
                break;
            case 8:
                g64 g64Var = (g64) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (g64Var.e ? 2 : g64Var.d ? 0 : 1)) {
                    g64Var.d = intValue == 0;
                    g64Var.e = intValue == 2;
                    xp0 xp0Var = g64Var.h;
                    if (xp0Var != null) {
                        xp0Var.a(Boolean.valueOf(g64Var.c), Boolean.valueOf(g64Var.d), Boolean.valueOf(g64Var.e));
                    }
                    if (g64Var.d && g64Var.getParentLayout() != null) {
                        for (e eVar : g64Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof om3) {
                                fl3 fl3Var = ((om3) eVar).H3;
                                if (fl3Var.c()) {
                                    fl3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 9:
                ((fl4) obj2).e.g0(true);
                break;
            case 10:
                no4 no4Var = (no4) obj2;
                no4Var.h(-1.0f);
                bm.h3(new pi4(no4Var, (Runnable) obj, b2), 80L);
                break;
            case 11:
                ((hy4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + bm.M(80.0f)).setDuration(250L).setInterpolator(kb.w).start();
                break;
            case 12:
                ((s05) obj2).F((TLObject) obj);
                break;
            case 13:
                a45 a45Var = (a45) obj2;
                List list = (List) obj;
                if (a45Var.getContext() != null && !a45Var.I) {
                    ArrayList c = vo0.c(1, list);
                    a45Var.Q1 = c;
                    List d = vo0.d(c);
                    a45Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        a45Var.X0();
                        jmc jmcVar = a45Var.P1;
                        if (jmcVar != null) {
                            jmcVar.O(true);
                            break;
                        }
                    }
                }
                break;
            case 14:
                ((z35) obj2).a();
                break;
            case 15:
                ((va) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 16:
                String str = (String) obj;
                pb5.m("approve session", str);
                ((db5) obj2).a(str);
                break;
            case 17:
                gc5 gc5Var = (gc5) obj2;
                gc5Var.w = gc5Var.d[((Integer) obj).intValue()];
                gc5Var.Z(true);
                break;
            case 18:
                ((yf5) obj2).c();
                break;
            case 19:
                ((cn5) obj2).c(true);
                break;
            case 20:
                ln5 ln5Var = (ln5) obj2;
                ln5Var.f = (ArrayList) obj;
                za zaVar = ln5Var.a;
                if (zaVar.H) {
                    zaVar.g3.O(true);
                    break;
                }
                break;
            case 21:
                xw5 xw5Var = (xw5) obj2;
                coa coaVar = (coa) obj;
                ml9 ml9Var = xw5Var.a;
                if (coaVar != null) {
                    float currentWeight = ml9Var.getCurrentWeight();
                    coaVar.f = currentWeight;
                    double d2 = xw5Var.p;
                    if (d2 > 0.0d) {
                        coaVar.f = (float) ((d2 / xw5Var.q) * currentWeight);
                    }
                    if (coaVar.a.n() == 4) {
                        coaVar.k *= coaVar.f;
                    }
                }
                v78 painting = ml9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new r78(painting, coaVar, b3));
                    break;
                }
                break;
            case 22:
                String str2 = LaunchActivity.G1;
                ((x76) obj2).run();
                break;
            case 23:
                ((qb6) obj2).l1((HashMap) obj);
                break;
            case 24:
                jd6 jd6Var = (jd6) obj2;
                Long l = (Long) obj;
                int i3 = jd6Var.b;
                jd6Var.c();
                TLRPC.User Z1 = (l == null || l.longValue() <= 0) ? null : pk7.u1(i3).Z1(l);
                if (Z1 == null || !Z1.bot) {
                    m0c.x(null, 2131747731, jd6.d(), null);
                    break;
                } else {
                    rr0.a(LaunchActivity.T(), i3, Z1);
                    break;
                }
                break;
            case 25:
                ((vf6) obj2).d0();
                break;
            case 26:
                ko6 ko6Var = (ko6) obj2;
                String str3 = (String) obj;
                zf4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    ko6Var.b.setLoading(false);
                    break;
                }
                break;
            case 27:
                bp6 bp6Var = (bp6) obj2;
                List list2 = (List) obj;
                cp6 cp6Var = bp6Var.j0;
                if (bp6Var.o()) {
                    if (list2 != null) {
                        int i4 = 0;
                        while (i4 < list2.size()) {
                            vi0Var = xm4.a(bp6Var.getContext(), (lrc) list2.get(i4));
                            String str4 = vi0Var.c;
                            if (str4 != null && str4.trim().startsWith("+")) {
                                String i5 = mh8.i(str4, false);
                                if (!TextUtils.isEmpty(i5)) {
                                    for (0; i < 4; i + 1) {
                                        znc h = znc.h(i);
                                        i = (h.o() && ConnectionsManager.getInstance(i).isTestBackend() == cp6Var.F && (f = h.f()) != null && i5.equals(mh8.i(f.phone, false))) ? 0 : i + 1;
                                    }
                                }
                            }
                            if (vi0Var == null) {
                                Context context = bp6Var.getContext();
                                k0cVar = ((e) cp6Var).resourceProvider;
                                vvb vvbVar = new vvb(context, k0cVar);
                                if (vi0Var.b != null) {
                                    vvbVar.g(wi6.M0(2131750479, null), vi0Var.b, null, null);
                                }
                                if (vi0Var.a >= 0) {
                                    vvbVar.g(wi6.M0(2131750476, null), wi6.a0(null, null, 2131750475, Integer.valueOf(vi0Var.a + 1)), null, null);
                                }
                                if (vi0Var.c != null) {
                                    vvbVar.g(wi6.M0(2131750477, null), vi0Var.c.startsWith("+") ? mh8.g().f(vi0Var.c) : vi0Var.c, null, null);
                                }
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.addView(vvbVar, o6f.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                                boolean[] zArr = new boolean[1];
                                k0cVar2 = ((e) cp6Var).resourceProvider;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, context);
                                String M0 = wi6.M0(2131750473, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = wi6.M0(2131750474, null);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(wi6.M0(2131750478, null), new t64(bp6Var, zArr, (byte) 28));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                deVar.setOnDismissListener(new xf(bp6Var, deVar, zArr, b2));
                                bp6Var.f0 = deVar;
                                deVar.show();
                                break;
                            } else {
                                bp6Var.t(false);
                                break;
                            }
                        }
                    }
                    vi0Var = null;
                    if (vi0Var == null) {
                    }
                }
                break;
            case 28:
                c78 c78Var = (c78) obj2;
                TextureView textureView = (TextureView) obj;
                c78Var.y0 = textureView;
                if (textureView != null) {
                    c78Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            default:
                hd7 hd7Var = (hd7) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = hd7Var.e.a;
                lc7 lc7Var = hd7Var.f;
                if (((ed7) arrayList.get(lc7Var.getCurrentPosition())).a != num.intValue()) {
                    int i6 = 0;
                    while (true) {
                        if (i6 < arrayList.size()) {
                            if (((ed7) arrayList.get(i6)).a == num.intValue()) {
                                i2 = i6;
                            } else {
                                i6++;
                            }
                        }
                    }
                    if (lc7Var.getCurrentPosition() != i2) {
                        lc7Var.E(i2);
                        break;
                    }
                }
                break;
        }
    }
}
