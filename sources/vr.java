// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr implements ac9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vr(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (as7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // ac9
    public final void c(int i, View view) {
        p8a p8aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 5;
        byte b3 = 6;
        byte b4 = 3;
        byte b5 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        as7 as7Var = this.b;
        boolean z = false;
        z = false;
        byte b6 = 1;
        switch (b) {
            case 0:
                bs bsVar = (bs) as7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                as asVar = (as) view;
                e66 e66Var = (e66) bsVar.f3.get(i);
                if (!e66Var.e || ygc.n()) {
                    if (!rye.a(e66Var)) {
                        yr yrVar = new yr(context);
                        yrVar.a = i;
                        bsVar.g3.v0(yrVar);
                        rye.b(e66Var);
                        int i2 = as.h;
                        asVar.b(true, true);
                        for (int i3 = 0; i3 < bsVar.getChildCount(); i3++) {
                            as asVar2 = (as) bsVar.getChildAt(i3);
                            if (asVar2 != asVar) {
                                asVar2.b(false, true);
                            }
                        }
                        es7.e().k(es7.S4, 5, e66Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new dq8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                l05 l05Var = (l05) as7Var;
                LinkedHashMap linkedHashMap = l05Var.V1;
                j05 j05Var = (j05) obj;
                h05 h05Var = (h05) obj2;
                cy0 cy0Var = l05Var.c;
                cec G = l05Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (j05Var != null) {
                            if (G.I(i05.class)) {
                                l05Var.c1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    l05Var.c1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    l05Var.c1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (h05Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    mc9 mc9Var = l05Var.j1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        l05Var.Q1.getClass();
                                        if (size >= 10) {
                                            new c41(cy0Var, l05Var.H0).Q(R.raw.chats_infotip, 36, qf6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                cy0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(user2.id), user2);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                    for (int i4 = 0; i4 < l05Var.e2.E.size(); i4++) {
                                        cec G2 = l05Var.e2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < mc9Var.getChildCount(); i5++) {
                                        View childAt = mc9Var.getChildAt(i5);
                                        if ((childAt instanceof p8a) && (user = (p8aVar = (p8a) childAt).getUser()) != null && user.id == user2.id) {
                                            p8aVar.c(containsKey, true);
                                        }
                                    }
                                    b61 b61Var = l05Var.W1;
                                    if (b61Var != null) {
                                        b61Var.c(linkedHashMap.size(), true);
                                        b61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    pl.v1(l05Var.l2);
                                    if (l05Var.O1) {
                                        r4b r4bVar = new r4b(l05Var.getContext(), l05Var.H0, user3, new a05(l05Var, b6));
                                        if (!pl.Q1()) {
                                            r4bVar.U(l05Var.f1);
                                        }
                                        r4bVar.show();
                                        break;
                                    } else if (mhc.b(user3.id)) {
                                        a10.v(qf6.a0(null, null, 2131743381, vh3.s(user3.id)), new c41(cy0Var, l05Var.H0), R.raw.error, 36);
                                        break;
                                    } else {
                                        i15 i15Var = new i15(l05Var.getContext(), l05Var.a, user3.id, mo0.d(mo0.c(1, l05Var.d2)), new b05(l05Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        mk0 mk0Var = l05Var.P1;
                                        if (mk0Var != null && mk0Var.a(j)) {
                                            z = true;
                                        }
                                        i15Var.V0(z);
                                        i15Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        rj.l(l05Var.getContext(), qf6.M0(2131751195, null), qf6.M0(2131751200, null), null, new b05(l05Var, b5), new a05(l05Var, b4), false, false, l05Var.H0).W0();
                        break;
                    }
                }
                break;
            case 2:
                ba8 ba8Var = (ba8) as7Var;
                jd6 jd6Var = (jd6) view;
                od6 od6Var = jd6Var.L;
                dy5 I = dy5.I((whb) obj, new x73(), view);
                I.p(15, -1, qf6.a0(null, null, 2131748551, qf6.x(od6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, qf6.M0(2131747500, null), new y96((hib) obj2, od6Var, b2), false);
                I.l(R.drawable.msg_copy, qf6.M0(2131751724, null), new y96(ba8Var, jd6Var, b3), !od6Var.e);
                I.l(R.drawable.msg_delete, qf6.M0(2131751555, null), new y96(ba8Var, od6Var, (byte) 7), ba8Var.N == ygc.h(ba8Var.O).e() || ba8Var.e());
                I.c0();
                break;
            case 3:
                ((k09) as7Var).o0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                c7a c7aVar = (c7a) as7Var;
                qic qicVar = (qic) obj;
                x73 x73Var = (x73) obj2;
                if (view instanceof kka) {
                    u87 message = ((kka) view).getMessage();
                    if (message != null) {
                        ns3.q(c7aVar.a).v(c7aVar);
                        if (c7aVar.X1 != null) {
                            qe4.H(c7aVar.a).g(c7aVar.X1.F0());
                            c7aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                c7aVar.X1 = message;
                                ns3.q(c7aVar.a).a(T0, message, c7aVar);
                                qe4.H(c7aVar.a).Z(message.F0(), message, 1, 0);
                                break;
                            }
                        } else {
                            c7aVar.W1.a(message);
                            c7a c7aVar2 = c7aVar.R1;
                            if (c7aVar2 != null) {
                                c7aVar2.dismiss();
                            }
                            c7aVar.dismiss();
                            break;
                        }
                    }
                } else {
                    cec G3 = c7aVar.f2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new c7a(c7aVar.getContext(), true, c7aVar, qicVar, x73Var).show();
                            break;
                        } else if (i6 == 2) {
                            c7aVar.V1.b();
                            break;
                        } else if (i6 == 3) {
                            c7aVar.X0();
                            break;
                        } else if (i6 == 4) {
                            c7aVar.W0();
                            break;
                        }
                    }
                }
                break;
            default:
                meb mebVar = (meb) as7Var;
                Context context2 = (Context) obj2;
                dhb dhbVar = (dhb) obj;
                cw3 cw3Var = mebVar.Q1;
                cw3 cw3Var2 = mebVar.P1;
                cec G4 = mebVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(keb.class) && (webPage = mebVar.X1) != null && !meb.W0(webPage)) {
                        feb febVar = new feb(context2, mebVar.a);
                        fa6 fa6Var = new fa6();
                        fa6Var.c = cw3Var2.d.getText().toString();
                        fa6Var.b = mebVar.d2 ? cw3Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = mebVar.X1;
                        fa6Var.d = webPage2;
                        fa6Var.e = mebVar.f2;
                        fa6Var.f = mebVar.e2;
                        bn9 bn9Var = new bn9(mebVar, (byte) 16);
                        febVar.H = fa6Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !u87.K4(webPage2.document))) ? 8 : 0;
                        v97 v97Var = febVar.y;
                        v97Var.setVisibility(i7);
                        febVar.f.b(febVar.a, fa6Var, false);
                        febVar.x.a(!fa6Var.f, false);
                        v97Var.a(!fa6Var.e, false);
                        febVar.I = bn9Var;
                        febVar.e.setImageDrawable(new fk5(dhbVar, b3));
                        febVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof uqb)) {
                        boolean z2 = !mebVar.d2;
                        mebVar.d2 = z2;
                        ((uqb) view).setChecked(z2);
                        mebVar.O1.O(true);
                        if (mebVar.d2) {
                            cw3Var.requestFocus();
                            break;
                        } else {
                            cw3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ vr(as7 as7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = as7Var;
        this.d = context;
        this.c = obj;
    }
}
