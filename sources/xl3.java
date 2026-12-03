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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xl3 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xl3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qic
    public final void a(Object obj) {
        stb stbVar;
        stb stbVar2;
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((dm3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                ah7.s1(((km3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                s2a s2aVar = (s2a) ((rn3) obj2);
                zk3 zk3Var = s2aVar.L0;
                if (user != null) {
                    sl3 sl3Var = zk3Var.M0;
                    if (sl3Var != null) {
                        sl3Var.g3();
                    }
                    ah7.s1(zk3Var.K0).H3(null, user, null, 0, null, false, false);
                    s2aVar.Q(user.id, user);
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
                es3 es3Var = (es3) obj2;
                pkc pkcVar = (pkc) obj;
                u87 u87Var = es3Var.c;
                if (u87Var != null) {
                    u87Var.r0 = pkcVar;
                    MediaController.z().j0(es3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                yx3 yx3Var = (yx3) obj2;
                if (yx3Var != null) {
                    yx3Var.run();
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
                            if (eVar instanceof sl3) {
                                kk3 kk3Var = ((sl3) eVar).H3;
                                if (kk3Var.c()) {
                                    kk3Var.a();
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 8:
                ((dk4) obj2).e.g0(true);
                break;
            case 9:
                kn4 kn4Var = (kn4) obj2;
                kn4Var.h(-1.0f);
                pl.f3(new ji4(kn4Var, (Runnable) obj, (byte) 5), 80L);
                break;
            case 10:
                ((tw4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + pl.M(80.0f)).setDuration(250L).setInterpolator(hb.w).start();
                break;
            case 11:
                ((bz4) obj2).F((TLObject) obj);
                break;
            case 12:
                ((h15) obj2).a();
                break;
            case 13:
                ((sa) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 14:
                String str = (String) obj;
                t85.m("approve session", str);
                ((h85) obj2).a(str);
                break;
            case 15:
                k95 k95Var = (k95) obj2;
                k95Var.w = k95Var.d[((Integer) obj).intValue()];
                k95Var.Z(true);
                break;
            case 16:
                ((uc5) obj2).c();
                break;
            case 17:
                ((ak5) obj2).c(true);
                break;
            case 18:
                jk5 jk5Var = (jk5) obj2;
                jk5Var.f = (ArrayList) obj;
                wa waVar = jk5Var.a;
                if (waVar.H) {
                    waVar.g3.O(true);
                    break;
                }
                break;
            case 19:
                wt5 wt5Var = (wt5) obj2;
                hia hiaVar = (hia) obj;
                zf9 zf9Var = wt5Var.a;
                if (hiaVar != null) {
                    float currentWeight = zf9Var.getCurrentWeight();
                    hiaVar.f = currentWeight;
                    double d = wt5Var.p;
                    if (d > 0.0d) {
                        hiaVar.f = (float) ((d / wt5Var.q) * currentWeight);
                    }
                    if (hiaVar.a.n() == 4) {
                        hiaVar.k *= hiaVar.f;
                    }
                }
                m28 painting = zf9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new i28(painting, hiaVar, b2));
                    break;
                }
                break;
            case 20:
                String str2 = LaunchActivity.C1;
                ((u46) obj2).run();
                break;
            case 21:
                ((k86) obj2).k1((HashMap) obj);
                break;
            case 22:
                da6 da6Var = (da6) obj2;
                Long l = (Long) obj;
                int i2 = da6Var.b;
                da6Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : ah7.s1(i2).X1(l);
                if (X1 == null || !X1.bot) {
                    zzb.x(null, 2131747852, da6.d(), null);
                    break;
                } else {
                    ir0.a(LaunchActivity.S(), i2, X1);
                    break;
                }
                break;
            case 23:
                ((pc6) obj2).d0();
                break;
            case 24:
                bl6 bl6Var = (bl6) obj2;
                String str3 = (String) obj;
                ve4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    bl6Var.b.setLoading(false);
                    break;
                }
                break;
            case 25:
                sl6 sl6Var = (sl6) obj2;
                List list = (List) obj;
                if (sl6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        wjc wjcVar = (wjc) list.get(0);
                        Context context = sl6Var.getContext();
                        ki0 a = xl4.a(context, wjcVar);
                        tl6 tl6Var = sl6Var.h0;
                        stbVar = ((e) tl6Var).resourceProvider;
                        epb epbVar = new epb(context, stbVar);
                        if (a.b != null) {
                            epbVar.g(qf6.M0(2131750480, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            epbVar.g(qf6.M0(2131750477, null), qf6.a0(null, null, 2131750476, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            epbVar.g(qf6.M0(2131750478, null), a.c.startsWith("+") ? fc8.g().f(a.c) : a.c, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(epbVar, sye.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        stbVar2 = ((e) tl6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, context);
                        String M0 = qf6.M0(2131750474, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = qf6.M0(2131750475, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(qf6.M0(2131750479, null), new y54(sl6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        qdVar.setOnDismissListener(new lf(sl6Var, qdVar, zArr, (byte) 6));
                        sl6Var.d0 = qdVar;
                        qdVar.show();
                        break;
                    } else {
                        sl6Var.t(false);
                        break;
                    }
                }
                break;
            case 26:
                t18 t18Var = (t18) obj2;
                TextureView textureView = (TextureView) obj;
                t18Var.y0 = textureView;
                if (textureView != null) {
                    t18Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            case 27:
                w97 w97Var = (w97) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = w97Var.e.a;
                b97 b97Var = w97Var.f;
                if (((t97) arrayList.get(b97Var.getCurrentPosition())).a != num.intValue()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (((t97) arrayList.get(i3)).a == num.intValue()) {
                                i = i3;
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (b97Var.getCurrentPosition() != i) {
                        b97Var.D(i);
                        break;
                    }
                }
                break;
            case 28:
                q97 q97Var = (q97) obj2;
                q97Var.n.y(q97Var.f.U((View) obj));
                break;
            default:
                ua7 ua7Var = (ua7) obj2;
                Integer num2 = (Integer) obj;
                ua7Var.getClass();
                boolean z = num2.intValue() - ua7Var.d.d > pl.M(20.0f);
                ua7Var.b0 = z;
                float f = ua7Var.c0;
                if (z) {
                    f = Math.min(f, (ua7Var.F.getHeight() - num2.intValue()) - ua7Var.d0.getMeasuredHeight());
                }
                ua7Var.d0.animate().translationY(f - ua7Var.d0.getTop()).setDuration(250L).setInterpolator(hb.w).start();
                break;
        }
    }
}
