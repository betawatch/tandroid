// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_getSimBindState;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yka(jwa jwaVar, TLObject tLObject, Context context) {
        this.a = (byte) 10;
        this.b = jwaVar;
        this.c = tLObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0102  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        byte b;
        b61 b0;
        int i;
        int i2;
        boolean isEmpty;
        TLRPC.Chat O0;
        byte b2 = 23;
        boolean z = false;
        switch (this.a) {
            case 0:
                zka zkaVar = (zka) this.b;
                String str = (String) this.c;
                zkaVar.f = null;
                mla mlaVar = zkaVar.h;
                mlaVar.U = false;
                mlaVar.S.c = str.toLowerCase();
                mlaVar.e();
                break;
            case 1:
                epa epaVar = (epa) this.b;
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                epaVar.getMessagesController().c4(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                break;
            case 2:
                epa epaVar2 = (epa) this.b;
                qh7 qh7Var = (qh7) this.c;
                if (qh7Var != null && (message = qh7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        epaVar2.getNotificationCenter().k(52, Long.valueOf(qh7.E0(qh7Var.k)), jz6.s(qh7Var));
                        break;
                    }
                }
                break;
            case 3:
                toa toaVar = (toa) this.b;
                String str2 = (String) this.c;
                voa voaVar = toaVar.b;
                HashSet hashSet = voaVar.c;
                hashSet.remove(str2);
                epa epaVar3 = voaVar.q;
                epaVar3.getNotificationCenter().k(v28.x1, Long.valueOf(voaVar.j));
                if (hashSet.isEmpty()) {
                    TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport = new TLMethod_messages_startHistoryImport();
                    tLMethod_messages_startHistoryImport.peer = voaVar.g;
                    tLMethod_messages_startHistoryImport.import_id = voaVar.k;
                    epaVar3.getConnectionsManager().sendRequest(tLMethod_messages_startHistoryImport, new uoa(voaVar, tLMethod_messages_startHistoryImport));
                    break;
                }
                break;
            case 4:
                zoa zoaVar = (zoa) this.b;
                String str3 = (String) this.c;
                HashMap hashMap = zoaVar.a;
                hashMap.remove(str3);
                zoaVar.o.getNotificationCenter().k(v28.y1, zoaVar.e);
                if (hashMap.isEmpty()) {
                    zoaVar.b();
                    break;
                }
                break;
            case 5:
                opa opaVar = (opa) this.b;
                wx1 wx1Var = (wx1) this.c;
                if (wx1Var != null) {
                    wx1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    opaVar.dismiss();
                    break;
                }
                break;
            case 6:
                ((WindowManager) this.c).removeView(((opa) this.b).C);
                break;
            case 7:
                ((wpa) this.b).i((Bitmap) this.c);
                break;
            case 8:
                rta rtaVar = (rta) this.b;
                cn.g((String) this.c);
                b61.b0(rtaVar).k(false).j();
                break;
            case 9:
                ((rta) this.b).n0((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 10:
                jwa jwaVar = (jwa) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    jwaVar.e2 = (TLRPC.TL_exportedMessageLink) tLObject;
                    jwaVar.R0();
                    if (jwaVar.g2) {
                        jwaVar.B0();
                    }
                }
                jwaVar.f2 = false;
                break;
            case 11:
                wza wzaVar = (wza) this.b;
                s79 s79Var = (s79) this.c;
                wzaVar.H = null;
                wzaVar.I = null;
                s79Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new k49(s79Var, b2)).start();
                break;
            case 12:
                qfb qfbVar = (qfb) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                qfbVar.e = !qfbVar.e;
                runnableArr[0].run();
                qfbVar.k(true);
                break;
            case 13:
                a1b a1bVar = (a1b) this.b;
                oob oobVar = (oob) this.c;
                gya gyaVar = a1bVar.P;
                if (gyaVar != null) {
                    int i3 = oobVar.a;
                    gyaVar.b.f(i3, gyaVar.d.i(i3));
                    break;
                }
                break;
            case 14:
                b61.b0(((nza) this.b).f.k1).Q(R.raw.contact_check, 36, uo6.a0(null, null, 2131742182, ((TLRPC.Chat) this.c).title)).k(true);
                break;
            case 15:
                xza xzaVar = (xza) this.b;
                String str4 = (String) this.c;
                if (!xzaVar.w.i1[xzaVar.r].a.isEmpty() && ((b = xzaVar.r) == 1 || b == 4)) {
                    qh7 qh7Var2 = (qh7) y50.g(1, xzaVar.w.i1[b].a);
                    int i1 = qh7Var2.i1();
                    long E0 = qh7.E0(qh7Var2.k);
                    a1b a1bVar2 = xzaVar.w;
                    xzaVar.F(i1, E0, a1bVar2.c1 == a1bVar2.k1.getUserConfig().e() ? qh7Var2.W1() : 0L, str4);
                } else if (xzaVar.r == 3) {
                    a1b a1bVar3 = xzaVar.w;
                    xzaVar.F(0, a1bVar3.c1, a1bVar3.d, str4);
                }
                byte b3 = xzaVar.r;
                if (b3 == 1 || b3 == 4) {
                    ArrayList arrayList = new ArrayList(xzaVar.w.i1[xzaVar.r].a);
                    xzaVar.s++;
                    Utilities.g.b(new pxa((Object) xzaVar, (Object) str4, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
            case 16:
                xza xzaVar2 = (xza) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                a1b a1bVar4 = xzaVar2.w;
                boolean z2 = a1bVar4.M0;
                wza[] wzaVarArr = a1bVar4.b0;
                if (z2) {
                    xzaVar2.s--;
                    int b4 = xzaVar2.b();
                    xzaVar2.d = arrayList2;
                    int b5 = xzaVar2.b();
                    if (xzaVar2.s == 0 || b5 != 0) {
                        a1bVar4.D1(false);
                    }
                    for (int i4 = 0; i4 < wzaVarArr.length; i4++) {
                        wza wzaVar2 = wzaVarArr[i4];
                        if (wzaVar2.y == xzaVar2.r) {
                            if (xzaVar2.s == 0 && b5 == 0) {
                                wzaVar2.r.d.setText(uo6.M0(2131747736, "NoResult"));
                                wzaVarArr[i4].r.f.setVisibility(8);
                                wzaVarArr[i4].r.e(false, true);
                            } else if (b4 == 0) {
                                a1bVar4.j(wzaVar2.h, 0, null);
                            }
                        }
                    }
                    xzaVar2.f();
                    break;
                }
                break;
            case 17:
                k3b k3bVar = (k3b) this.b;
                cxc cxcVar = (cxc) this.c;
                if (k3bVar.r()) {
                    k3bVar.V = true;
                    long d = k3bVar.d("recovery", true);
                    if (d == 0) {
                        k3bVar.l(2, cxcVar);
                        break;
                    } else {
                        k3bVar.K = d;
                        k3bVar.L = new i3b(k3bVar, cxcVar, d, false);
                        break;
                    }
                } else {
                    cn.g3(new hq0(cxcVar, (byte) 13));
                    break;
                }
            case 18:
                ((k3b) this.b).c(((TL_account.updateSimBindState) this.c).state, "update");
                break;
            case 19:
                ((ut9) this.b).a((String) this.c);
                break;
            case 20:
                ((uw1) this.b).a((Boolean) this.c);
                break;
            case 21:
                k3b k3bVar2 = (k3b) this.b;
                f3b f3bVar = (f3b) this.c;
                boolean z3 = f3bVar != null;
                if (!k3bVar2.H || z3) {
                    k3bVar2.H = true;
                    k3bVar2.getConnectionsManager().sendRequest(new TLMethod_account_getSimBindState(), new am1((Object) k3bVar2, z3, (Object) f3bVar, (byte) 15), 2);
                    break;
                }
            case 22:
                ((s4b) ((nl2) this.b).c).d.c((jzc) this.c);
                break;
            case 23:
                g7b g7bVar = (g7b) this.b;
                DictationAsr.F0(g7bVar.a, (String) this.c);
                g7bVar.f();
                break;
            case 24:
                h7b h7bVar = (h7b) this.b;
                g7b g7bVar2 = (g7b) this.c;
                View view = g7bVar2.y0;
                View view2 = h7bVar.fragmentView;
                if ((view2 instanceof ViewGroup) && view != null) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    w65 w65Var = new w65(h7bVar.getParentActivity(), view, h7bVar.getResourceProvider(), new cka(h7bVar, (byte) 9));
                    w65Var.P = cn.M(220.0f);
                    w65Var.n = cn.M(292.0f);
                    w65Var.O = 0;
                    w65Var.e0 = true;
                    int u0 = d7c.u0(d7c.A6, h7bVar.getResourceProvider());
                    String M0 = DictationAsr.M0(g7bVar2.L, g7bVar2.a);
                    for (String str5 : g7bVar2.x0) {
                        w65Var.a(new m7(h7bVar.getParentActivity(), st3.R(str5), null, u0, str5.equals(M0)), 44, new yka(g7bVar2, str5, b2));
                    }
                    w65Var.setFocusableInTouchMode(true);
                    w65Var.setOnKeyListener(new c12(w65Var, (byte) 4));
                    viewGroup.addView(w65Var, new FrameLayout.LayoutParams(-1, -1));
                    w65Var.requestFocus();
                    w65Var.g();
                    break;
                }
                break;
            case 25:
                e eVar = (e) this.b;
                new c9b(eVar.getContext(), eVar.getCurrentAccount(), eVar.getResourceProvider(), (x0) this.c).show();
                break;
            case 26:
                ef efVar = (ef) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                efVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tL_error == null || !"STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                        b0 = b61.b0(T);
                        i = R.raw.error;
                        i2 = 2131743330;
                    } else {
                        b0 = b61.b0(T);
                        i = R.raw.fire_on;
                        i2 = 2131743329;
                    }
                    yw2.v(null, i2, b0, i, 36);
                    break;
                }
                break;
            case 27:
                ndb ndbVar = (ndb) this.b;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.c;
                us9 us9Var = ndbVar.Q2;
                if (us9Var != null) {
                    ndbVar.dismiss();
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) ndbVar.q1();
                    zt9 zt9Var = us9Var.a;
                    ot9 ot9Var = zt9Var.d;
                    if (tL_starGiftUnique != null && starGiftAttribute != null) {
                        q65 q65Var = zt9Var.y;
                        if (q65Var != null) {
                            q65Var.x.F0(tL_starGiftUnique.gift_id);
                            zt9Var.y.j();
                        }
                        ot9Var.l.clear();
                        ot9Var.m.clear();
                        ot9Var.n.clear();
                        ot9Var.v(null);
                        zt9Var.P = null;
                        zt9Var.R = null;
                        if (ot9Var.m() || !ot9Var.k(tL_starGiftUnique.gift_id)) {
                            zt9Var.P = starGiftAttribute;
                            zt9Var.Q = tL_starGiftUnique.gift_id;
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(Long.valueOf(tL_starGiftUnique.gift_id));
                            ot9Var.t(arrayList3);
                        } else {
                            if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
                                isEmpty = ot9Var.h.isEmpty();
                            } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
                                isEmpty = ot9Var.i.isEmpty();
                            } else {
                                if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
                                    isEmpty = ot9Var.j.isEmpty();
                                }
                                if (z) {
                                    zt9Var.P = starGiftAttribute;
                                    zt9Var.Q = tL_starGiftUnique.gift_id;
                                    ot9Var.r();
                                } else if (!zt9Var.h0(starGiftAttribute)) {
                                    ot9Var.r();
                                }
                            }
                            z = !isEmpty;
                            if (z) {
                            }
                        }
                        zt9Var.J0();
                        break;
                    }
                }
                break;
            case 28:
                ndb ndbVar2 = (ndb) this.b;
                Long l = (Long) this.c;
                String str6 = (l.longValue() >= 0 || (O0 = cq7.w1(ndbVar2.a).O0(Long.valueOf(-l.longValue()))) == null) ? "" : O0.title;
                u51 Q = ndbVar2.j().Q(R.raw.contact_check, 36, cn.W2(TextUtils.isEmpty(str6) ? uo6.M0(2131749305, null) : uo6.a0(null, null, 2131749306, str6)));
                Q.u = true;
                Q.j();
                break;
            default:
                Runnable[] runnableArr2 = (Runnable[]) this.b;
                g56 g56Var = (g56) this.c;
                Runnable runnable = runnableArr2[0];
                if (runnable != null) {
                    runnable.run();
                }
                g56Var.a(0L);
                break;
        }
    }

    public /* synthetic */ yka(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
