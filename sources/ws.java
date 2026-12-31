// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws implements fb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ws(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (ss7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // fb9
    public final void f(int i, View view) {
        b7a b7aVar;
        s8d user;
        tcd tcdVar;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        ss7 ss7Var = this.b;
        boolean z = false;
        z = false;
        byte b4 = 1;
        switch (b) {
            case 0:
                ct ctVar = (ct) ss7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                bt btVar = (bt) view;
                u56 u56Var = (u56) ctVar.i3.get(i);
                if (!u56Var.e || zhf.n()) {
                    if (!f2i.a(u56Var)) {
                        zs zsVar = new zs(context);
                        zsVar.a = i;
                        ctVar.j3.v0(zsVar);
                        f2i.b(u56Var);
                        int i2 = bt.h;
                        btVar.b(true, true);
                        for (int i3 = 0; i3 < ctVar.getChildCount(); i3++) {
                            bt btVar2 = (bt) ctVar.getChildAt(i3);
                            if (btVar2 != btVar) {
                                btVar2.b(false, true);
                            }
                        }
                        ws7.e().k(ws7.Y4, 5, u56Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new gq8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                i15 i15Var = (i15) ss7Var;
                LinkedHashMap linkedHashMap = i15Var.Y1;
                p39 p39Var = (p39) obj;
                oh2 oh2Var = (oh2) obj2;
                jy0 jy0Var = i15Var.c;
                aff G = i15Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (p39Var != null) {
                            if (G.J(g15.class)) {
                                i15Var.e1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof s8d) {
                                    i15Var.e1(((s8d) obj3).id);
                                    break;
                                } else if (obj3 instanceof iqb) {
                                    i15Var.e1(-((iqb) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof s8d) {
                                if (oh2Var != null) {
                                    s8d s8dVar = (s8d) obj4;
                                    rb9 rb9Var = i15Var.m1;
                                    if (linkedHashMap.remove(Long.valueOf(s8dVar.id)) == null) {
                                        int size = linkedHashMap.size();
                                        i15Var.T1.getClass();
                                        if (size >= 10) {
                                            new j41(jy0Var, i15Var.K0).Q(R.raw.chats_infotip, 36, rf6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                jy0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(s8dVar.id), s8dVar);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(s8dVar.id));
                                    for (int i4 = 0; i4 < i15Var.h2.H.size(); i4++) {
                                        aff G2 = i15Var.h2.G(i4);
                                        if (G2 != null && (G2.H instanceof s8d) && G2.y == s8dVar.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < rb9Var.getChildCount(); i5++) {
                                        View childAt = rb9Var.getChildAt(i5);
                                        if ((childAt instanceof b7a) && (user = (b7aVar = (b7a) childAt).getUser()) != null && user.id == s8dVar.id) {
                                            b7aVar.c(containsKey, true);
                                        }
                                    }
                                    k61 k61Var = i15Var.Z1;
                                    if (k61Var != null) {
                                        k61Var.c(linkedHashMap.size(), true);
                                        k61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    s8d s8dVar2 = (s8d) obj4;
                                    pm.x1(i15Var.o2);
                                    if (i15Var.R1) {
                                        y1b y1bVar = new y1b(i15Var.getContext(), i15Var.K0, s8dVar2, new z05(i15Var, b3));
                                        if (!pm.S1()) {
                                            y1bVar.U(i15Var.i1);
                                        }
                                        y1bVar.show();
                                        break;
                                    } else if (iif.b(s8dVar2.id)) {
                                        c50.w(rf6.a0(null, null, 2131743155, nth.s(s8dVar2.id)), new j41(jy0Var, i15Var.K0), R.raw.error, 36);
                                        break;
                                    } else {
                                        d25 d25Var = new d25(i15Var.getContext(), i15Var.a, s8dVar2.id, fp0.d(fp0.c(1, i15Var.g2)), new a15(i15Var, b3));
                                        long j = s8dVar2.id;
                                        r7g r7gVar = i15Var.S1;
                                        if (r7gVar != null && r7gVar.j(j)) {
                                            z = true;
                                        }
                                        d25Var.W0(z);
                                        d25Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        sk.l(i15Var.getContext(), rf6.M0(2131751161, null), rf6.M0(2131751166, null), null, new a15(i15Var, false ? (byte) 1 : (byte) 0), new z05(i15Var, b4), false, false, i15Var.K0).u();
                        break;
                    }
                }
                break;
            case 2:
                ra8 ra8Var = (ra8) ss7Var;
                tc6 tc6Var = (tc6) view;
                yc6 yc6Var = tc6Var.O;
                wx5 I = wx5.I((ueb) obj, new j63(), view);
                I.p(15, -1, rf6.a0(null, null, 2131748444, rf6.x(yc6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, rf6.M0(2131747318, null), new b36((efb) obj2, yc6Var, (byte) 19), false);
                I.l(R.drawable.msg_copy, rf6.M0(2131751690, null), new b36(ra8Var, tc6Var, (byte) 20), !yc6Var.e);
                I.l(R.drawable.msg_delete, rf6.M0(2131751521, null), new b36(ra8Var, yc6Var, (byte) 21), ra8Var.Q == zhf.h(ra8Var.R).e() || ra8Var.e());
                I.c0();
                break;
            case 3:
                ((d09) ss7Var).v0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                u5a u5aVar = (u5a) ss7Var;
                yjf yjfVar = (yjf) obj;
                j63 j63Var = (j63) obj2;
                if (view instanceof mia) {
                    z77 message = ((mia) view).getMessage();
                    if (message != null) {
                        ls3.q(u5aVar.a).v(u5aVar);
                        if (u5aVar.a2 != null) {
                            le4.I(u5aVar.a).g(u5aVar.a2.I0());
                            u5aVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                u5aVar.a2 = message;
                                ls3.q(u5aVar.a).a(W0, message, u5aVar);
                                le4.I(u5aVar.a).a0(message.I0(), message, 1, 0);
                                break;
                            }
                        } else {
                            u5aVar.Z1.a(message);
                            u5a u5aVar2 = u5aVar.U1;
                            if (u5aVar2 != null) {
                                u5aVar2.dismiss();
                            }
                            u5aVar.dismiss();
                            break;
                        }
                    }
                } else {
                    aff G3 = u5aVar.i2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new u5a(u5aVar.getContext(), true, u5aVar, yjfVar, j63Var).show();
                            break;
                        } else if (i6 == 2) {
                            u5aVar.Y1.b();
                            break;
                        } else if (i6 == 3) {
                            u5aVar.Y0();
                            break;
                        } else if (i6 == 4) {
                            u5aVar.X0();
                            break;
                        }
                    }
                }
                break;
            default:
                qbb qbbVar = (qbb) ss7Var;
                Context context2 = (Context) obj2;
                deb debVar = (deb) obj;
                zv3 zv3Var = qbbVar.T1;
                zv3 zv3Var2 = qbbVar.S1;
                aff G4 = qbbVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(obb.class) && (tcdVar = qbbVar.a2) != null && !qbb.X0(tcdVar)) {
                        kbb kbbVar = new kbb(context2, qbbVar.a);
                        r96 r96Var = new r96();
                        r96Var.c = zv3Var2.d.getText().toString();
                        r96Var.b = qbbVar.g2 ? zv3Var.d.getText().toString() : null;
                        tcd tcdVar2 = qbbVar.a2;
                        r96Var.d = tcdVar2;
                        r96Var.e = qbbVar.i2;
                        r96Var.f = qbbVar.h2;
                        pk9 pk9Var = new pk9(qbbVar, b2);
                        kbbVar.K = r96Var;
                        int i7 = (tcdVar2 == null || (tcdVar2.photo == null && !z77.Y4(tcdVar2.document))) ? 8 : 0;
                        x87 x87Var = kbbVar.y;
                        x87Var.setVisibility(i7);
                        kbbVar.f.b(kbbVar.a, r96Var, false);
                        kbbVar.x.a(!r96Var.f, false);
                        x87Var.a(!r96Var.e, false);
                        kbbVar.L = pk9Var;
                        kbbVar.e.setImageDrawable(new vj5(debVar, (byte) 7));
                        kbbVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof vre)) {
                        boolean z2 = !qbbVar.g2;
                        qbbVar.g2 = z2;
                        ((vre) view).setChecked(z2);
                        qbbVar.R1.O(true);
                        if (qbbVar.g2) {
                            zv3Var.requestFocus();
                            break;
                        } else {
                            zv3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ws(ss7 ss7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = ss7Var;
        this.d = context;
        this.c = obj;
    }
}
