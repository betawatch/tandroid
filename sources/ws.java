// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws implements o79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fq7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ws(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (fq7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // o79
    public final void f(int i, View view) {
        p2a p2aVar;
        w8d user;
        xcd xcdVar;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        fq7 fq7Var = this.b;
        boolean z = false;
        z = false;
        byte b4 = 1;
        switch (b) {
            case 0:
                ct ctVar = (ct) fq7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                bt btVar = (bt) view;
                p36 p36Var = (p36) ctVar.i3.get(i);
                if (!p36Var.e || yhf.n()) {
                    if (!e2i.a(p36Var)) {
                        zs zsVar = new zs(context);
                        zsVar.a = i;
                        ctVar.j3.v0(zsVar);
                        e2i.b(p36Var);
                        int i2 = bt.h;
                        btVar.b(true, true);
                        for (int i3 = 0; i3 < ctVar.getChildCount(); i3++) {
                            bt btVar2 = (bt) ctVar.getChildAt(i3);
                            if (btVar2 != btVar) {
                                btVar2.b(false, true);
                            }
                        }
                        jq7.e().k(jq7.Y4, 5, p36Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new gn8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                mz4 mz4Var = (mz4) fq7Var;
                LinkedHashMap linkedHashMap = mz4Var.Y1;
                g09 g09Var = (g09) obj;
                qg2 qg2Var = (qg2) obj2;
                ey0 ey0Var = mz4Var.c;
                zef G = mz4Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (g09Var != null) {
                            if (G.J(kz4.class)) {
                                mz4Var.e1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof w8d) {
                                    mz4Var.e1(((w8d) obj3).id);
                                    break;
                                } else if (obj3 instanceof jlb) {
                                    mz4Var.e1(-((jlb) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof w8d) {
                                if (qg2Var != null) {
                                    w8d w8dVar = (w8d) obj4;
                                    a89 a89Var = mz4Var.m1;
                                    if (linkedHashMap.remove(Long.valueOf(w8dVar.id)) == null) {
                                        int size = linkedHashMap.size();
                                        mz4Var.T1.getClass();
                                        if (size >= 10) {
                                            new d41(ey0Var, mz4Var.K0).Q(R.raw.chats_infotip, 36, md6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                ey0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(w8dVar.id), w8dVar);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(w8dVar.id));
                                    for (int i4 = 0; i4 < mz4Var.h2.H.size(); i4++) {
                                        zef G2 = mz4Var.h2.G(i4);
                                        if (G2 != null && (G2.H instanceof w8d) && G2.y == w8dVar.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < a89Var.getChildCount(); i5++) {
                                        View childAt = a89Var.getChildAt(i5);
                                        if ((childAt instanceof p2a) && (user = (p2aVar = (p2a) childAt).getUser()) != null && user.id == w8dVar.id) {
                                            p2aVar.c(containsKey, true);
                                        }
                                    }
                                    e61 e61Var = mz4Var.Z1;
                                    if (e61Var != null) {
                                        e61Var.c(linkedHashMap.size(), true);
                                        e61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    w8d w8dVar2 = (w8d) obj4;
                                    pm.x1(mz4Var.o2);
                                    if (mz4Var.R1) {
                                        zwa zwaVar = new zwa(mz4Var.getContext(), mz4Var.K0, w8dVar2, new dz4(mz4Var, b3));
                                        if (!pm.S1()) {
                                            zwaVar.U(mz4Var.i1);
                                        }
                                        zwaVar.show();
                                        break;
                                    } else if (hif.b(w8dVar2.id)) {
                                        b50.w(md6.a0(null, null, 2131743093, pth.s(w8dVar2.id)), new d41(ey0Var, mz4Var.K0), R.raw.error, 36);
                                        break;
                                    } else {
                                        h05 h05Var = new h05(mz4Var.getContext(), mz4Var.a, w8dVar2.id, cp0.d(cp0.c(1, mz4Var.g2)), new ez4(mz4Var, b3));
                                        long j = w8dVar2.id;
                                        m7g m7gVar = mz4Var.S1;
                                        if (m7gVar != null && m7gVar.q(j)) {
                                            z = true;
                                        }
                                        h05Var.W0(z);
                                        h05Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        sk.l(mz4Var.getContext(), md6.M0(2131751161, null), md6.M0(2131751166, null), null, new ez4(mz4Var, false ? (byte) 1 : (byte) 0), new dz4(mz4Var, b4), false, false, mz4Var.K0).K();
                        break;
                    }
                }
                break;
            case 2:
                y78 y78Var = (y78) fq7Var;
                ra6 ra6Var = (ra6) view;
                wa6 wa6Var = ra6Var.O;
                uv5 I = uv5.I((l9b) obj, new e53(), view);
                I.p(15, -1, md6.a0(null, null, 2131748444, md6.x(wa6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, md6.M0(2131747318, null), new y06((v9b) obj2, wa6Var, (byte) 19), false);
                I.l(R.drawable.msg_copy, md6.M0(2131751690, null), new y06(y78Var, ra6Var, (byte) 20), !wa6Var.e);
                I.l(R.drawable.msg_delete, md6.M0(2131751521, null), new y06(y78Var, wa6Var, (byte) 21), y78Var.Q == yhf.h(y78Var.R).e() || y78Var.e());
                I.c0();
                break;
            case 3:
                ((uw8) fq7Var).w0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                h1a h1aVar = (h1a) fq7Var;
                xjf xjfVar = (xjf) obj;
                e53 e53Var = (e53) obj2;
                if (view instanceof wda) {
                    n57 message = ((wda) view).getMessage();
                    if (message != null) {
                        cr3.q(h1aVar.a).v(h1aVar);
                        if (h1aVar.a2 != null) {
                            sc4.I(h1aVar.a).g(h1aVar.a2.I0());
                            h1aVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                h1aVar.a2 = message;
                                cr3.q(h1aVar.a).a(W0, message, h1aVar);
                                sc4.I(h1aVar.a).a0(message.I0(), message, 1, 0);
                                break;
                            }
                        } else {
                            h1aVar.Z1.a(message);
                            h1a h1aVar2 = h1aVar.U1;
                            if (h1aVar2 != null) {
                                h1aVar2.dismiss();
                            }
                            h1aVar.dismiss();
                            break;
                        }
                    }
                } else {
                    zef G3 = h1aVar.i2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new h1a(h1aVar.getContext(), true, h1aVar, xjfVar, e53Var).show();
                            break;
                        } else if (i6 == 2) {
                            h1aVar.Y1.b();
                            break;
                        } else if (i6 == 3) {
                            h1aVar.Y0();
                            break;
                        } else if (i6 == 4) {
                            h1aVar.X0();
                            break;
                        }
                    }
                }
                break;
            default:
                h6b h6bVar = (h6b) fq7Var;
                Context context2 = (Context) obj2;
                u8b u8bVar = (u8b) obj;
                qu3 qu3Var = h6bVar.T1;
                qu3 qu3Var2 = h6bVar.S1;
                zef G4 = h6bVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(f6b.class) && (xcdVar = h6bVar.a2) != null && !h6b.X0(xcdVar)) {
                        b6b b6bVar = new b6b(context2, h6bVar.a);
                        o76 o76Var = new o76();
                        o76Var.c = qu3Var2.d.getText().toString();
                        o76Var.b = h6bVar.g2 ? qu3Var.d.getText().toString() : null;
                        xcd xcdVar2 = h6bVar.a2;
                        o76Var.d = xcdVar2;
                        o76Var.e = h6bVar.i2;
                        o76Var.f = h6bVar.h2;
                        tg9 tg9Var = new tg9(h6bVar, b2);
                        b6bVar.K = o76Var;
                        int i7 = (xcdVar2 == null || (xcdVar2.photo == null && !n57.Y4(xcdVar2.document))) ? 8 : 0;
                        j67 j67Var = b6bVar.y;
                        j67Var.setVisibility(i7);
                        b6bVar.f.b(b6bVar.a, o76Var, false);
                        b6bVar.x.a(!o76Var.f, false);
                        j67Var.a(!o76Var.e, false);
                        b6bVar.L = tg9Var;
                        b6bVar.e.setImageDrawable(new xh5(u8bVar, (byte) 7));
                        b6bVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof ase)) {
                        boolean z2 = !h6bVar.g2;
                        h6bVar.g2 = z2;
                        ((ase) view).setChecked(z2);
                        h6bVar.R1.O(true);
                        if (h6bVar.g2) {
                            qu3Var.requestFocus();
                            break;
                        } else {
                            qu3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ws(fq7 fq7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = fq7Var;
        this.d = context;
        this.c = obj;
    }
}
