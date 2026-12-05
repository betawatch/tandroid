// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr implements hd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vr(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (nt7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // hd9
    public final void c(int i, View view) {
        w9a w9aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 15;
        byte b4 = 3;
        byte b5 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        nt7 nt7Var = this.b;
        boolean z = false;
        z = false;
        byte b6 = 1;
        switch (b) {
            case 0:
                bs bsVar = (bs) nt7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                as asVar = (as) view;
                n66 n66Var = (n66) bsVar.f3.get(i);
                if (!n66Var.e || nic.n()) {
                    if (!i0f.a(n66Var)) {
                        yr yrVar = new yr(context);
                        yrVar.a = i;
                        bsVar.g3.v0(yrVar);
                        i0f.b(n66Var);
                        int i2 = as.h;
                        asVar.b(true, true);
                        for (int i3 = 0; i3 < bsVar.getChildCount(); i3++) {
                            as asVar2 = (as) bsVar.getChildAt(i3);
                            if (asVar2 != asVar) {
                                asVar2.b(false, true);
                            }
                        }
                        rt7.e().k(rt7.U4, 5, n66Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new mr8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                t05 t05Var = (t05) nt7Var;
                LinkedHashMap linkedHashMap = t05Var.V1;
                r05 r05Var = (r05) obj;
                p05 p05Var = (p05) obj2;
                cy0 cy0Var = t05Var.c;
                rfc G = t05Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (r05Var != null) {
                            if (G.I(q05.class)) {
                                t05Var.c1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    t05Var.c1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    t05Var.c1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (p05Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    td9 td9Var = t05Var.j1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        t05Var.Q1.getClass();
                                        if (size >= 10) {
                                            new c41(cy0Var, t05Var.H0).Q(R.raw.chats_infotip, 36, ag6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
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
                                    for (int i4 = 0; i4 < t05Var.e2.E.size(); i4++) {
                                        rfc G2 = t05Var.e2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < td9Var.getChildCount(); i5++) {
                                        View childAt = td9Var.getChildAt(i5);
                                        if ((childAt instanceof w9a) && (user = (w9aVar = (w9a) childAt).getUser()) != null && user.id == user2.id) {
                                            w9aVar.c(containsKey, true);
                                        }
                                    }
                                    b61 b61Var = t05Var.W1;
                                    if (b61Var != null) {
                                        b61Var.c(linkedHashMap.size(), true);
                                        b61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    pl.v1(t05Var.l2);
                                    if (t05Var.O1) {
                                        d6b d6bVar = new d6b(t05Var.getContext(), t05Var.H0, user3, new i05(t05Var, b6));
                                        if (!pl.Q1()) {
                                            d6bVar.U(t05Var.f1);
                                        }
                                        d6bVar.show();
                                        break;
                                    } else if (bjc.b(user3.id)) {
                                        a10.v(ag6.a0(null, null, 2131743338, uh3.s(user3.id)), new c41(cy0Var, t05Var.H0), R.raw.error, 36);
                                        break;
                                    } else {
                                        q15 q15Var = new q15(t05Var.getContext(), t05Var.a, user3.id, mo0.d(mo0.c(1, t05Var.d2)), new j05(t05Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        mk0 mk0Var = t05Var.P1;
                                        if (mk0Var != null && mk0Var.a(j)) {
                                            z = true;
                                        }
                                        q15Var.V0(z);
                                        q15Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        rj.l(t05Var.getContext(), ag6.M0(2131751195, null), ag6.M0(2131751200, null), null, new j05(t05Var, b5), new i05(t05Var, b4), false, false, t05Var.H0).W0();
                        break;
                    }
                }
                break;
            case 2:
                kb8 kb8Var = (kb8) nt7Var;
                td6 td6Var = (td6) view;
                yd6 yd6Var = td6Var.L;
                ny5 I = ny5.I((jjb) obj, new w73(), view);
                I.p(15, -1, ag6.a0(null, null, 2131748551, ag6.x(yd6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, ag6.M0(2131747460, null), new e86((ujb) obj2, yd6Var, (byte) 7), false);
                I.l(R.drawable.msg_copy, ag6.M0(2131751724, null), new e86(kb8Var, td6Var, b2), !yd6Var.e);
                I.l(R.drawable.msg_delete, ag6.M0(2131751555, null), new e86(kb8Var, yd6Var, (byte) 9), kb8Var.N == nic.h(kb8Var.O).e() || kb8Var.e());
                I.c0();
                break;
            case 3:
                ((r19) nt7Var).o0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                k8a k8aVar = (k8a) nt7Var;
                fkc fkcVar = (fkc) obj;
                w73 w73Var = (w73) obj2;
                if (view instanceof qla) {
                    e97 message = ((qla) view).getMessage();
                    if (message != null) {
                        os3.q(k8aVar.a).v(k8aVar);
                        if (k8aVar.X1 != null) {
                            ze4.H(k8aVar.a).g(k8aVar.X1.F0());
                            k8aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                k8aVar.X1 = message;
                                os3.q(k8aVar.a).a(T0, message, k8aVar);
                                ze4.H(k8aVar.a).Z(message.F0(), message, 1, 0);
                                break;
                            }
                        } else {
                            k8aVar.W1.a(message);
                            k8a k8aVar2 = k8aVar.R1;
                            if (k8aVar2 != null) {
                                k8aVar2.dismiss();
                            }
                            k8aVar.dismiss();
                            break;
                        }
                    }
                } else {
                    rfc G3 = k8aVar.f2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new k8a(k8aVar.getContext(), true, k8aVar, fkcVar, w73Var).show();
                            break;
                        } else if (i6 == 2) {
                            k8aVar.V1.b();
                            break;
                        } else if (i6 == 3) {
                            k8aVar.X0();
                            break;
                        } else if (i6 == 4) {
                            k8aVar.W0();
                            break;
                        }
                    }
                }
                break;
            default:
                agb agbVar = (agb) nt7Var;
                Context context2 = (Context) obj2;
                qib qibVar = (qib) obj;
                dw3 dw3Var = agbVar.Q1;
                dw3 dw3Var2 = agbVar.P1;
                rfc G4 = agbVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(yfb.class) && (webPage = agbVar.X1) != null && !agb.W0(webPage)) {
                        ufb ufbVar = new ufb(context2, agbVar.a);
                        pa6 pa6Var = new pa6();
                        pa6Var.c = dw3Var2.d.getText().toString();
                        pa6Var.b = agbVar.d2 ? dw3Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = agbVar.X1;
                        pa6Var.d = webPage2;
                        pa6Var.e = agbVar.f2;
                        pa6Var.f = agbVar.e2;
                        pw9 pw9Var = new pw9(agbVar, b3);
                        ufbVar.H = pa6Var;
                        if (webPage2 != null && (webPage2.photo != null || e97.K4(webPage2.document))) {
                            b2 = 0;
                        }
                        fa7 fa7Var = ufbVar.y;
                        fa7Var.setVisibility(b2);
                        ufbVar.f.b(ufbVar.a, pa6Var, false);
                        ufbVar.x.a(!pa6Var.f, false);
                        fa7Var.a(!pa6Var.e, false);
                        ufbVar.I = pw9Var;
                        ufbVar.e.setImageDrawable(new nk5(qibVar, (byte) 6));
                        ufbVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof hsb)) {
                        boolean z2 = !agbVar.d2;
                        agbVar.d2 = z2;
                        ((hsb) view).setChecked(z2);
                        agbVar.O1.O(true);
                        if (agbVar.d2) {
                            dw3Var.requestFocus();
                            break;
                        } else {
                            dw3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ vr(nt7 nt7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.d = context;
        this.c = obj;
    }
}
