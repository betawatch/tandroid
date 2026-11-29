// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yo0(ap0 ap0Var, TL_stories.PrepaidGiveaway prepaidGiveaway, long j, e eVar) {
        this.a = (byte) 0;
        this.c = ap0Var;
        this.d = prepaidGiveaway;
        this.b = j;
        this.e = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2;
        String str;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ap0 ap0Var = (ap0) obj3;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = ap0Var.Z1;
                ArrayList arrayList2 = ap0Var.X1;
                TLRPC.Chat chat = ap0Var.W1;
                ArrayList arrayList3 = ap0Var.Y1;
                ArrayList arrayList4 = ap0Var.a2;
                n8 n8Var = ap0Var.l2;
                if (!n8Var.a.R) {
                    if (ap0Var.e1()) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway ? (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway : null;
                        zw4 zw4Var = new zw4((Object) ap0Var, (TLObject) prepaidGiveaway, (TLObject) tL_prepaidStarsGiveaway, this.b, tL_prepaidStarsGiveaway != null ? tL_prepaidStarsGiveaway.stars : 0L, (byte) 2);
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = nd6.M0(2131753152, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            ieVar.U = hm.S2(nd6.M0(2131753153, null));
                            alertDialog$Builder.j(nd6.M0(2131744540, null), new zg0(zw4Var, (byte) 7));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), new rn0((byte) 1));
                            alertDialog$Builder.o();
                            break;
                        }
                    } else {
                        int i3 = ap0Var.c2;
                        int i4 = po0.w;
                        byte b2 = 4;
                        if (i3 != 3) {
                            byte b3 = 2;
                            if (ap0Var.d2 == 1) {
                                ArrayList c = oo0.c(arrayList3.size(), arrayList4);
                                for (int i5 = 0; i5 < c.size(); i5++) {
                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i5);
                                    if (tL_premiumGiftCodeOption.months == ap0Var.g2 && arrayList3.size() > 0) {
                                        if (oo0.j()) {
                                            Context context = ap0Var.getContext();
                                            wqb wqbVar = ap0Var.J0;
                                            if (tL_premiumGiftCodeOption.store_product == null) {
                                                ArrayList arrayList5 = new ArrayList();
                                                int size = arrayList4.size();
                                                int i6 = 0;
                                                while (i6 < size) {
                                                    Object obj4 = arrayList4.get(i6);
                                                    i6++;
                                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) obj4;
                                                    if (tL_premiumGiftCodeOption2.months == tL_premiumGiftCodeOption.months && tL_premiumGiftCodeOption2.store_product != null) {
                                                        arrayList5.add(Integer.valueOf(tL_premiumGiftCodeOption2.users));
                                                    }
                                                }
                                                String join = TextUtils.join(", ", arrayList5);
                                                int i7 = tL_premiumGiftCodeOption.users;
                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wqbVar, context);
                                                String M02 = nd6.M0(2131753263, "BoostingReduceQuantity");
                                                ie ieVar2 = alertDialog$Builder2.a;
                                                ieVar2.S = M02;
                                                ieVar2.U = hm.S2(nd6.G(i7, "BoostingReduceUsersTextPlural", join));
                                                alertDialog$Builder2.j(nd6.M0(2131747526, "OK"), new ou9((byte) 22));
                                                alertDialog$Builder2.o();
                                                break;
                                            }
                                        }
                                        n8Var.b(true);
                                        oo0.m(arrayList3, tL_premiumGiftCodeOption, ap0Var.W1, null, eVar, new to0(ap0Var, (byte) 0), new to0(ap0Var, (byte) 1));
                                        break;
                                    }
                                }
                                break;
                            } else {
                                ArrayList c2 = oo0.c(ap0Var.a1(), arrayList4);
                                for (int i8 = 0; i8 < c2.size(); i8++) {
                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption3 = (TLRPC.TL_premiumGiftCodeOption) c2.get(i8);
                                    if (tL_premiumGiftCodeOption3.months == ap0Var.g2) {
                                        if (oo0.j()) {
                                            List list = ap0Var.T1;
                                            Context context2 = ap0Var.getContext();
                                            wqb wqbVar2 = ap0Var.J0;
                                            to0 to0Var = new to0(ap0Var, b3);
                                            if (tL_premiumGiftCodeOption3.store_product == null) {
                                                ArrayList arrayList6 = new ArrayList();
                                                int size2 = arrayList4.size();
                                                int i9 = 0;
                                                while (i9 < size2) {
                                                    Object obj5 = arrayList4.get(i9);
                                                    i9++;
                                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption4 = (TLRPC.TL_premiumGiftCodeOption) obj5;
                                                    if (tL_premiumGiftCodeOption4.months == tL_premiumGiftCodeOption3.months && tL_premiumGiftCodeOption4.store_product != null && list.contains(Integer.valueOf(tL_premiumGiftCodeOption4.users))) {
                                                        arrayList6.add(tL_premiumGiftCodeOption4);
                                                    }
                                                }
                                                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption5 = (TLRPC.TL_premiumGiftCodeOption) arrayList6.get(0);
                                                int size3 = arrayList6.size();
                                                int i10 = 0;
                                                while (i10 < size3) {
                                                    Object obj6 = arrayList6.get(i10);
                                                    i10++;
                                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption6 = (TLRPC.TL_premiumGiftCodeOption) obj6;
                                                    int i11 = tL_premiumGiftCodeOption3.users;
                                                    int i12 = tL_premiumGiftCodeOption6.users;
                                                    if (i11 > i12 && i12 > tL_premiumGiftCodeOption5.users) {
                                                        tL_premiumGiftCodeOption5 = tL_premiumGiftCodeOption6;
                                                    }
                                                }
                                                String G = nd6.G(tL_premiumGiftCodeOption5.months, "GiftMonths", new Object[0]);
                                                int i13 = tL_premiumGiftCodeOption3.users;
                                                int i14 = tL_premiumGiftCodeOption5.users;
                                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wqbVar2, context2);
                                                String M03 = nd6.M0(2131753263, "BoostingReduceQuantity");
                                                ie ieVar3 = alertDialog$Builder3.a;
                                                ieVar3.S = M03;
                                                ieVar3.U = hm.S2(nd6.G(i13, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i14)));
                                                alertDialog$Builder3.j(nd6.M0(2131746036, "Reduce"), new o(to0Var, tL_premiumGiftCodeOption5, (byte) 20));
                                                alertDialog$Builder3.g(nd6.M0(2131752538, "Cancel"), new ou9((byte) 22));
                                                alertDialog$Builder3.o();
                                                break;
                                            }
                                        }
                                        int i15 = ap0Var.e2;
                                        int i16 = t08.w;
                                        boolean z = i15 == 1;
                                        int n = oo0.n(ap0Var.h2);
                                        n8Var.b(true);
                                        boolean z2 = ap0Var.s2;
                                        boolean z3 = ap0Var.r2;
                                        String str2 = ap0Var.q2;
                                        to0 to0Var2 = new to0(ap0Var, (byte) 3);
                                        to0 to0Var3 = new to0(ap0Var, b2);
                                        boolean j = oo0.j();
                                        int i17 = aec.t0;
                                        if (j) {
                                            ye7 t1 = ye7.t1(i17);
                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aec.t0);
                                            TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                            tL_inputStorePaymentPremiumGiveaway.only_new_subscribers = z;
                                            tL_inputStorePaymentPremiumGiveaway.winners_are_visible = z2;
                                            tL_inputStorePaymentPremiumGiveaway.prize_description = str2;
                                            tL_inputStorePaymentPremiumGiveaway.until_date = n;
                                            int i18 = tL_inputStorePaymentPremiumGiveaway.flags;
                                            tL_inputStorePaymentPremiumGiveaway.flags = i18 | 6;
                                            if (z3) {
                                                tL_inputStorePaymentPremiumGiveaway.flags = i18 | 22;
                                            }
                                            tL_inputStorePaymentPremiumGiveaway.random_id = System.currentTimeMillis();
                                            tL_inputStorePaymentPremiumGiveaway.additional_peers = new ArrayList<>();
                                            int size4 = arrayList2.size();
                                            int i19 = 0;
                                            while (i19 < size4) {
                                                Object obj7 = arrayList2.get(i19);
                                                i19++;
                                                TLObject tLObject = (TLObject) obj7;
                                                if (tLObject instanceof TLRPC.Chat) {
                                                    tL_inputStorePaymentPremiumGiveaway.additional_peers.add(t1.k1(-((TLRPC.Chat) tLObject).id));
                                                }
                                            }
                                            tL_inputStorePaymentPremiumGiveaway.boost_peer = t1.k1(-chat.id);
                                            int size5 = arrayList.size();
                                            int i20 = 0;
                                            while (i20 < size5) {
                                                Object obj8 = arrayList.get(i20);
                                                i20++;
                                                tL_inputStorePaymentPremiumGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj8)).iso2);
                                            }
                                            j5 j5Var = new j5();
                                            j5Var.b = "inapp";
                                            j5Var.a = tL_premiumGiftCodeOption3.store_product;
                                            dj0.h().o(Arrays.asList(j5Var.a()), new ki((Object) tL_inputStorePaymentPremiumGiveaway, (Object) tL_premiumGiftCodeOption3, (Object) connectionsManager, (Object) to0Var3, (Object) to0Var2, (Object) eVar, (byte) 3));
                                            break;
                                        } else {
                                            ye7 t12 = ye7.t1(i17);
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(aec.t0);
                                            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                            TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
                                            TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway2 = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                            tL_inputStorePaymentPremiumGiveaway2.only_new_subscribers = z;
                                            tL_inputStorePaymentPremiumGiveaway2.winners_are_visible = z2;
                                            tL_inputStorePaymentPremiumGiveaway2.prize_description = str2;
                                            tL_inputStorePaymentPremiumGiveaway2.until_date = n;
                                            int i21 = tL_inputStorePaymentPremiumGiveaway2.flags;
                                            tL_inputStorePaymentPremiumGiveaway2.flags = i21 | 6;
                                            if (z3) {
                                                tL_inputStorePaymentPremiumGiveaway2.flags = i21 | 22;
                                            }
                                            tL_inputStorePaymentPremiumGiveaway2.random_id = System.currentTimeMillis();
                                            tL_inputStorePaymentPremiumGiveaway2.additional_peers = new ArrayList<>();
                                            int size6 = arrayList2.size();
                                            int i22 = 0;
                                            while (i22 < size6) {
                                                Object obj9 = arrayList2.get(i22);
                                                int i23 = i22 + 1;
                                                TLObject tLObject2 = (TLObject) obj9;
                                                if (tLObject2 instanceof TLRPC.Chat) {
                                                    i = size6;
                                                    i2 = i23;
                                                    tL_inputStorePaymentPremiumGiveaway2.additional_peers.add(t12.k1(-((TLRPC.Chat) tLObject2).id));
                                                } else {
                                                    i = size6;
                                                    i2 = i23;
                                                }
                                                size6 = i;
                                                i22 = i2;
                                            }
                                            tL_inputStorePaymentPremiumGiveaway2.boost_peer = t12.k1(-chat.id);
                                            tL_inputStorePaymentPremiumGiveaway2.boost_peer = t12.k1(-chat.id);
                                            tL_inputStorePaymentPremiumGiveaway2.currency = tL_premiumGiftCodeOption3.currency;
                                            tL_inputStorePaymentPremiumGiveaway2.amount = tL_premiumGiftCodeOption3.amount;
                                            int size7 = arrayList.size();
                                            int i24 = 0;
                                            while (i24 < size7) {
                                                Object obj10 = arrayList.get(i24);
                                                i24++;
                                                tL_inputStorePaymentPremiumGiveaway2.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj10)).iso2);
                                            }
                                            tL_inputInvoicePremiumGiftCode.purpose = tL_inputStorePaymentPremiumGiveaway2;
                                            tL_inputInvoicePremiumGiftCode.option = tL_premiumGiftCodeOption3;
                                            JSONObject u = wx0.u(eVar.getResourceProvider(), false);
                                            if (u != null) {
                                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                                tL_dataJSON.data = u.toString();
                                                tL_payments_getPaymentForm.flags |= 1;
                                            }
                                            tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftCode;
                                            connectionsManager2.sendRequest(tL_payments_getPaymentForm, new io0((Object) to0Var3, (Object) t12, (Object) tL_inputInvoicePremiumGiftCode, (Object) eVar, (Object) to0Var2, (byte) 0));
                                            break;
                                        }
                                    }
                                }
                                break;
                            }
                        } else {
                            Activity W = hm.W(ap0Var.getContext());
                            if (W == null) {
                                W = LaunchActivity.H1;
                            }
                            if (W != null && !W.isFinishing()) {
                                TL_stars.TL_starsGiveawayOption c1 = ap0Var.c1(ap0Var.k2);
                                int a1 = ap0Var.a1();
                                if (c1 != null) {
                                    n8Var.a.setLoading(true);
                                    int i25 = ap0Var.e2;
                                    int i26 = t08.w;
                                    boolean z4 = i25 == 1;
                                    e0b v = e0b.v(ap0Var.a, false);
                                    int n2 = oo0.n(ap0Var.h2);
                                    boolean z5 = ap0Var.s2;
                                    boolean z6 = ap0Var.r2;
                                    String str3 = ap0Var.q2;
                                    wf2 wf2Var = new wf2(ap0Var, c1, b2);
                                    int i27 = v.a;
                                    if (ye7.t1(i27).j5()) {
                                        TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                                        tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z4;
                                        tL_inputStorePaymentStarsGiveaway.winners_are_visible = z5;
                                        boolean z7 = 4;
                                        tL_inputStorePaymentStarsGiveaway.stars = c1.stars;
                                        ye7.t1(i27);
                                        tL_inputStorePaymentStarsGiveaway.boost_peer = ye7.m1(chat);
                                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                                            tL_inputStorePaymentStarsGiveaway.flags |= 2;
                                            int size8 = arrayList2.size();
                                            int i28 = 0;
                                            while (i28 < size8) {
                                                Object obj11 = arrayList2.get(i28);
                                                i28++;
                                                boolean z8 = z7;
                                                ArrayList<TLRPC.InputPeer> arrayList7 = tL_inputStorePaymentStarsGiveaway.additional_peers;
                                                ye7.t1(i27);
                                                arrayList7.add(ye7.l1((TLObject) obj11));
                                                z7 = z8;
                                            }
                                        }
                                        int size9 = arrayList.size();
                                        int i29 = 0;
                                        while (i29 < size9) {
                                            Object obj12 = arrayList.get(i29);
                                            i29++;
                                            tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj12)).iso2);
                                        }
                                        if (!tL_inputStorePaymentStarsGiveaway.countries_iso2.isEmpty()) {
                                            tL_inputStorePaymentStarsGiveaway.flags |= 4;
                                        }
                                        if (z6) {
                                            tL_inputStorePaymentStarsGiveaway.flags |= 16;
                                            tL_inputStorePaymentStarsGiveaway.prize_description = str3;
                                        }
                                        jaa.B(i27);
                                        tL_inputStorePaymentStarsGiveaway.random_id = jaa.D();
                                        tL_inputStorePaymentStarsGiveaway.until_date = n2;
                                        tL_inputStorePaymentStarsGiveaway.currency = c1.currency;
                                        tL_inputStorePaymentStarsGiveaway.amount = c1.amount;
                                        tL_inputStorePaymentStarsGiveaway.users = a1;
                                        if (!f21.b() && dj0.h().j() && (str = c1.store_product) != null) {
                                            j5 j5Var2 = new j5();
                                            j5Var2.b = "inapp";
                                            j5Var2.a = str;
                                            dj0.h().o(Arrays.asList(j5Var2.a()), new ou((Object) v, (Object) wf2Var, (Object) tL_inputStorePaymentStarsGiveaway, (Object) W, (byte) 24));
                                            break;
                                        } else {
                                            TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                            tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGiveaway;
                                            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                                            JSONObject u2 = wx0.u(e0b.F(), false);
                                            if (u2 != null) {
                                                TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                                                tL_payments_getPaymentForm2.theme_params = tL_dataJSON2;
                                                tL_dataJSON2.data = u2.toString();
                                                tL_payments_getPaymentForm2.flags |= 1;
                                            }
                                            tL_payments_getPaymentForm2.invoice = tL_inputInvoiceStars;
                                            ConnectionsManager.getInstance(i27).sendRequest(tL_payments_getPaymentForm2, new dq8((Object) v, (Object) wf2Var, (Object) tL_inputInvoiceStars, (byte) 19));
                                            break;
                                        }
                                    } else {
                                        e Q2 = LaunchActivity.Q();
                                        if (Q2 != null && Q2.getContext() != null) {
                                            e0b.d0(Q2.getContext(), Q2.getResourceProvider());
                                            break;
                                        } else {
                                            e0b.d0(W, null);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                e33 e33Var = (e33) obj3;
                c61 c61Var = (c61) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, e33Var.J0, (Context) obj2);
                String M04 = nd6.M0(2131748520, null);
                ie ieVar4 = alertDialog$Builder4.a;
                ieVar4.S = M04;
                ieVar4.U = nd6.M0(2131748521, null);
                alertDialog$Builder4.j(nd6.M0(2131745719, null), new qt0((Object) e33Var, (Object) c61Var, this.b, (byte) 2));
                alertDialog$Builder4.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                break;
            default:
                bl3 bl3Var = (bl3) obj3;
                bl3Var.finishPreviewFragment();
                hm.d3(new gc7((Object) bl3Var, obj2, obj, this.b, (byte) 7), 100L);
                break;
        }
    }

    public /* synthetic */ yo0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
