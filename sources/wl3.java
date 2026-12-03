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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl3 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wl3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pic
    public final void a(Object obj) {
        rtb rtbVar;
        rtb rtbVar2;
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((cm3) obj2).M((TLRPC.User) obj);
                break;
            case 1:
                yg7.s1(((jm3) obj2).Q).F3(null, (TLRPC.User) obj, null, 0, null, false, false);
                break;
            case 2:
                TLRPC.User user = (TLRPC.User) obj;
                r2a r2aVar = (r2a) ((qn3) obj2);
                yk3 yk3Var = r2aVar.L0;
                if (user != null) {
                    rl3 rl3Var = yk3Var.M0;
                    if (rl3Var != null) {
                        rl3Var.g3();
                    }
                    yg7.s1(yk3Var.K0).F3(null, user, null, 0, null, false, false);
                    r2aVar.Q(user.id, user);
                    break;
                }
                break;
            case 3:
                cp3 cp3Var = (cp3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (cp3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(cp3Var.B())) {
                            if (cp3Var.J == null) {
                                cp3Var.J = cp3Var.B();
                            }
                            cp3Var.G(false);
                            cp3Var.y(charSequence2);
                            cp3Var.w.setRevert(true);
                            break;
                        }
                    }
                } else {
                    cp3Var.getClass();
                    break;
                }
                break;
            case 4:
                ds3 ds3Var = (ds3) obj2;
                okc okcVar = (okc) obj;
                s87 s87Var = ds3Var.c;
                if (s87Var != null) {
                    s87Var.r0 = okcVar;
                    MediaController.y().i0(ds3Var.c, false, true, false);
                    break;
                }
                break;
            case 5:
                ((Runnable) obj2).run();
                break;
            case 6:
                xx3 xx3Var = (xx3) obj2;
                if (xx3Var != null) {
                    xx3Var.run();
                    break;
                }
                break;
            case 7:
                k54 k54Var = (k54) obj2;
                int intValue = ((Integer) obj).intValue();
                if (intValue != (k54Var.e ? 2 : k54Var.d ? 0 : 1)) {
                    k54Var.d = intValue == 0;
                    k54Var.e = intValue == 2;
                    np0 np0Var = k54Var.h;
                    if (np0Var != null) {
                        np0Var.a(Boolean.valueOf(k54Var.c), Boolean.valueOf(k54Var.d), Boolean.valueOf(k54Var.e));
                    }
                    if (k54Var.d && k54Var.getParentLayout() != null) {
                        for (e eVar : k54Var.getParentLayout().getFragmentStack()) {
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
                ((ck4) obj2).e.g0(true);
                break;
            case 9:
                in4 in4Var = (in4) obj2;
                in4Var.h(-1.0f);
                ol.e3(new ii4(in4Var, (Runnable) obj, (byte) 5), 80L);
                break;
            case 10:
                ((rw4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + ol.M(80.0f)).setDuration(250L).setInterpolator(hb.w).start();
                break;
            case 11:
                ((zy4) obj2).F((TLObject) obj);
                break;
            case 12:
                ((f15) obj2).a();
                break;
            case 13:
                ((sa) obj2).a(Boolean.valueOf(((String) obj) == null));
                break;
            case 14:
                String str = (String) obj;
                r85.m("approve session", str);
                ((f85) obj2).a(str);
                break;
            case 15:
                i95 i95Var = (i95) obj2;
                i95Var.w = i95Var.d[((Integer) obj).intValue()];
                i95Var.Z(true);
                break;
            case 16:
                ((sc5) obj2).c();
                break;
            case 17:
                ((yj5) obj2).c(true);
                break;
            case 18:
                hk5 hk5Var = (hk5) obj2;
                hk5Var.f = (ArrayList) obj;
                wa waVar = hk5Var.a;
                if (waVar.H) {
                    waVar.g3.O(true);
                    break;
                }
                break;
            case 19:
                ut5 ut5Var = (ut5) obj2;
                gia giaVar = (gia) obj;
                yf9 yf9Var = ut5Var.a;
                if (giaVar != null) {
                    float currentWeight = yf9Var.getCurrentWeight();
                    giaVar.f = currentWeight;
                    double d = ut5Var.p;
                    if (d > 0.0d) {
                        giaVar.f = (float) ((d / ut5Var.q) * currentWeight);
                    }
                    if (giaVar.a.n() == 4) {
                        giaVar.k *= giaVar.f;
                    }
                }
                l28 painting = yf9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new h28(painting, giaVar, b2));
                    break;
                }
                break;
            case 20:
                String str2 = LaunchActivity.C1;
                ((s46) obj2).run();
                break;
            case 21:
                ((i86) obj2).k1((HashMap) obj);
                break;
            case 22:
                ba6 ba6Var = (ba6) obj2;
                Long l = (Long) obj;
                int i2 = ba6Var.b;
                ba6Var.c();
                TLRPC.User X1 = (l == null || l.longValue() <= 0) ? null : yg7.s1(i2).X1(l);
                if (X1 == null || !X1.bot) {
                    ttb.x(null, 2131747852, ba6.d(), null);
                    break;
                } else {
                    hr0.a(LaunchActivity.S(), i2, X1);
                    break;
                }
                break;
            case 23:
                ((nc6) obj2).d0();
                break;
            case 24:
                zk6 zk6Var = (zk6) obj2;
                String str3 = (String) obj;
                ue4.b("LoginBilling purchased done " + str3);
                if ("CANCELLED".equalsIgnoreCase(str3)) {
                    zk6Var.b.setLoading(false);
                    break;
                }
                break;
            case 25:
                ql6 ql6Var = (ql6) obj2;
                List list = (List) obj;
                if (ql6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        vjc vjcVar = (vjc) list.get(0);
                        Context context = ql6Var.getContext();
                        ji0 a = wl4.a(context, vjcVar);
                        rl6 rl6Var = ql6Var.h0;
                        rtbVar = ((e) rl6Var).resourceProvider;
                        dpb dpbVar = new dpb(context, rtbVar);
                        if (a.b != null) {
                            dpbVar.g(of6.M0(2131750480, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            dpbVar.g(of6.M0(2131750477, null), of6.a0(null, null, 2131750476, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            dpbVar.g(of6.M0(2131750478, null), a.c.startsWith("+") ? ec8.g().f(a.c) : a.c, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(dpbVar, sye.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        rtbVar2 = ((e) rl6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar2, context);
                        String M0 = of6.M0(2131750474, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = of6.M0(2131750475, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(of6.M0(2131750479, null), new x54(ql6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        pdVar.setOnDismissListener(new kf(ql6Var, pdVar, zArr, (byte) 6));
                        ql6Var.d0 = pdVar;
                        pdVar.show();
                        break;
                    } else {
                        ql6Var.t(false);
                        break;
                    }
                }
                break;
            case 26:
                s18 s18Var = (s18) obj2;
                TextureView textureView = (TextureView) obj;
                s18Var.y0 = textureView;
                if (textureView != null) {
                    s18Var.s0.addView(textureView, 0);
                    break;
                }
                break;
            case 27:
                u97 u97Var = (u97) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList = u97Var.e.a;
                z87 z87Var = u97Var.f;
                if (((r97) arrayList.get(z87Var.getCurrentPosition())).a != num.intValue()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (((r97) arrayList.get(i3)).a == num.intValue()) {
                                i = i3;
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (z87Var.getCurrentPosition() != i) {
                        z87Var.D(i);
                        break;
                    }
                }
                break;
            case 28:
                o97 o97Var = (o97) obj2;
                o97Var.n.y(o97Var.f.U((View) obj));
                break;
            default:
                sa7 sa7Var = (sa7) obj2;
                Integer num2 = (Integer) obj;
                sa7Var.getClass();
                boolean z = num2.intValue() - sa7Var.d.d > ol.M(20.0f);
                sa7Var.b0 = z;
                float f = sa7Var.c0;
                if (z) {
                    f = Math.min(f, (sa7Var.F.getHeight() - num2.intValue()) - sa7Var.d0.getMeasuredHeight());
                }
                sa7Var.d0.animate().translationY(f - sa7Var.d0.getTop()).setDuration(250L).setInterpolator(hb.w).start();
                break;
        }
    }
}
