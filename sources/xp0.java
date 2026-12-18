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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xp0(zp0 zp0Var, TL_stories.PrepaidGiveaway prepaidGiveaway, long j, e eVar) {
        this.a = (byte) 0;
        this.c = zp0Var;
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
                zp0 zp0Var = (zp0) obj3;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = zp0Var.Y1;
                ArrayList arrayList2 = zp0Var.W1;
                TLRPC.Chat chat = zp0Var.V1;
                ArrayList arrayList3 = zp0Var.X1;
                ArrayList arrayList4 = zp0Var.Z1;
                p8 p8Var = zp0Var.k2;
                if (!p8Var.a.U) {
                    if (zp0Var.Y0()) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway ? (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway : null;
                        b45 b45Var = new b45((Object) zp0Var, (TLObject) prepaidGiveaway, (TLObject) tL_prepaidStarsGiveaway, this.b, tL_prepaidStarsGiveaway != null ? tL_prepaidStarsGiveaway.stars : 0L, (byte) 2);
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = on6.M0(2131753178, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            eeVar.X = cm.V2(on6.M0(2131753179, null));
                            alertDialog$Builder.j(on6.M0(2131744439, null), new xh0(b45Var, (byte) 6));
                            alertDialog$Builder.g(on6.M0(2131752564, null), new pn0((byte) 3));
                            alertDialog$Builder.o();
                            break;
                        }
                    } else {
                        int i3 = zp0Var.b2;
                        int i4 = op0.w;
                        byte b2 = 2;
                        byte b3 = 4;
                        String str2 = "inapp";
                        if (i3 != 3) {
                            byte b4 = 2;
                            if (zp0Var.c2 == 1) {
                                ArrayList c = np0.c(arrayList3.size(), arrayList4);
                                for (int i5 = 0; i5 < c.size(); i5++) {
                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i5);
                                    if (tL_premiumGiftCodeOption.months == zp0Var.f2 && arrayList3.size() > 0) {
                                        if (np0.j()) {
                                            Context context = zp0Var.getContext();
                                            f6c f6cVar = zp0Var.K0;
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
                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, f6cVar, context);
                                                String M02 = on6.M0(2131753289, "BoostingReduceQuantity");
                                                ee eeVar2 = alertDialog$Builder2.a;
                                                eeVar2.V = M02;
                                                eeVar2.X = cm.V2(on6.G(i7, "BoostingReduceUsersTextPlural", join));
                                                alertDialog$Builder2.j(on6.M0(2131747437, "OK"), new ffa((byte) 8));
                                                alertDialog$Builder2.o();
                                                break;
                                            }
                                        }
                                        p8Var.b(true);
                                        np0.m(arrayList3, tL_premiumGiftCodeOption, zp0Var.V1, null, eVar, new sp0(zp0Var, (byte) 0), new sp0(zp0Var, (byte) 1));
                                        break;
                                    }
                                }
                                break;
                            } else {
                                ArrayList c2 = np0.c(zp0Var.U0(), arrayList4);
                                int i8 = 0;
                                while (i8 < c2.size()) {
                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption3 = (TLRPC.TL_premiumGiftCodeOption) c2.get(i8);
                                    if (tL_premiumGiftCodeOption3.months == zp0Var.f2) {
                                        if (np0.j()) {
                                            List list = zp0Var.S1;
                                            Context context2 = zp0Var.getContext();
                                            f6c f6cVar2 = zp0Var.K0;
                                            sp0 sp0Var = new sp0(zp0Var, b4);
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
                                                String G = on6.G(tL_premiumGiftCodeOption5.months, "GiftMonths", new Object[0]);
                                                int i13 = tL_premiumGiftCodeOption3.users;
                                                int i14 = tL_premiumGiftCodeOption5.users;
                                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, f6cVar2, context2);
                                                String M03 = on6.M0(2131753289, "BoostingReduceQuantity");
                                                ee eeVar3 = alertDialog$Builder3.a;
                                                eeVar3.V = M03;
                                                eeVar3.X = cm.V2(on6.G(i13, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i14)));
                                                alertDialog$Builder3.j(on6.M0(2131745947, "Reduce"), new n(sp0Var, tL_premiumGiftCodeOption5, (byte) 20));
                                                alertDialog$Builder3.g(on6.M0(2131752564, "Cancel"), new ffa((byte) 8));
                                                alertDialog$Builder3.o();
                                                break;
                                            }
                                        }
                                        int i15 = zp0Var.d2;
                                        int i16 = pd8.w;
                                        boolean z = i15 == 1;
                                        int n = np0.n(zp0Var.g2);
                                        p8Var.b(true);
                                        boolean z2 = zp0Var.r2;
                                        boolean z3 = zp0Var.q2;
                                        String str3 = zp0Var.p2;
                                        sp0 sp0Var2 = new sp0(zp0Var, (byte) 3);
                                        String str4 = str2;
                                        sp0 sp0Var3 = new sp0(zp0Var, b3);
                                        boolean j = np0.j();
                                        int i17 = ztc.w0;
                                        if (j) {
                                            ep7 s1 = ep7.s1(i17);
                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ztc.w0);
                                            TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                            tL_inputStorePaymentPremiumGiveaway.only_new_subscribers = z;
                                            tL_inputStorePaymentPremiumGiveaway.winners_are_visible = z2;
                                            tL_inputStorePaymentPremiumGiveaway.prize_description = str3;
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
                                                int i20 = i19 + 1;
                                                TLObject tLObject = (TLObject) obj7;
                                                if (tLObject instanceof TLRPC.Chat) {
                                                    i = i20;
                                                    tL_inputStorePaymentPremiumGiveaway.additional_peers.add(s1.j1(-((TLRPC.Chat) tLObject).id));
                                                } else {
                                                    i = i20;
                                                }
                                                i19 = i;
                                            }
                                            tL_inputStorePaymentPremiumGiveaway.boost_peer = s1.j1(-chat.id);
                                            int size5 = arrayList.size();
                                            int i21 = 0;
                                            while (i21 < size5) {
                                                Object obj8 = arrayList.get(i21);
                                                i21++;
                                                tL_inputStorePaymentPremiumGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj8)).iso2);
                                            }
                                            pa5 pa5Var = new pa5();
                                            pa5Var.c = str4;
                                            pa5Var.b = tL_premiumGiftCodeOption3.store_product;
                                            yj0.h().o(Arrays.asList(pa5Var.a()), new fi((Object) tL_inputStorePaymentPremiumGiveaway, (Object) tL_premiumGiftCodeOption3, (Object) connectionsManager, (Object) sp0Var3, (Object) sp0Var2, (Object) eVar, (byte) 3));
                                            break;
                                        } else {
                                            ep7 s12 = ep7.s1(i17);
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(ztc.w0);
                                            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                            TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
                                            TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway2 = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                            tL_inputStorePaymentPremiumGiveaway2.only_new_subscribers = z;
                                            tL_inputStorePaymentPremiumGiveaway2.winners_are_visible = z2;
                                            tL_inputStorePaymentPremiumGiveaway2.prize_description = str3;
                                            tL_inputStorePaymentPremiumGiveaway2.until_date = n;
                                            int i22 = tL_inputStorePaymentPremiumGiveaway2.flags;
                                            tL_inputStorePaymentPremiumGiveaway2.flags = i22 | 6;
                                            if (z3) {
                                                tL_inputStorePaymentPremiumGiveaway2.flags = i22 | 22;
                                            }
                                            tL_inputStorePaymentPremiumGiveaway2.random_id = System.currentTimeMillis();
                                            tL_inputStorePaymentPremiumGiveaway2.additional_peers = new ArrayList<>();
                                            int size6 = arrayList2.size();
                                            int i23 = 0;
                                            while (i23 < size6) {
                                                Object obj9 = arrayList2.get(i23);
                                                int i24 = i23 + 1;
                                                TLObject tLObject2 = (TLObject) obj9;
                                                if (tLObject2 instanceof TLRPC.Chat) {
                                                    i2 = i24;
                                                    tL_inputStorePaymentPremiumGiveaway2.additional_peers.add(s12.j1(-((TLRPC.Chat) tLObject2).id));
                                                } else {
                                                    i2 = i24;
                                                }
                                                i23 = i2;
                                            }
                                            tL_inputStorePaymentPremiumGiveaway2.boost_peer = s12.j1(-chat.id);
                                            tL_inputStorePaymentPremiumGiveaway2.boost_peer = s12.j1(-chat.id);
                                            tL_inputStorePaymentPremiumGiveaway2.currency = tL_premiumGiftCodeOption3.currency;
                                            tL_inputStorePaymentPremiumGiveaway2.amount = tL_premiumGiftCodeOption3.amount;
                                            int size7 = arrayList.size();
                                            int i25 = 0;
                                            while (i25 < size7) {
                                                Object obj10 = arrayList.get(i25);
                                                i25++;
                                                tL_inputStorePaymentPremiumGiveaway2.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj10)).iso2);
                                            }
                                            tL_inputInvoicePremiumGiftCode.purpose = tL_inputStorePaymentPremiumGiveaway2;
                                            tL_inputInvoicePremiumGiftCode.option = tL_premiumGiftCodeOption3;
                                            JSONObject u = ty0.u(eVar.getResourceProvider(), false);
                                            if (u != null) {
                                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                                tL_dataJSON.data = u.toString();
                                                tL_payments_getPaymentForm.flags |= 1;
                                            }
                                            tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftCode;
                                            connectionsManager2.sendRequest(tL_payments_getPaymentForm, new hp0((Object) sp0Var3, (Object) s12, (Object) tL_inputInvoicePremiumGiftCode, (Object) eVar, (Object) sp0Var2, (byte) 0));
                                            break;
                                        }
                                    } else {
                                        i8++;
                                        str2 = str2;
                                        b4 = b4;
                                    }
                                }
                                break;
                            }
                        } else {
                            Activity X = cm.X(zp0Var.getContext());
                            if (X == null) {
                                X = LaunchActivity.L1;
                            }
                            if (X != null && !X.isFinishing()) {
                                TL_stars.TL_starsGiveawayOption W0 = zp0Var.W0(zp0Var.j2);
                                int U0 = zp0Var.U0();
                                if (W0 != null) {
                                    p8Var.a.setLoading(true);
                                    int i26 = zp0Var.d2;
                                    int i27 = pd8.w;
                                    boolean z4 = i26 == 1;
                                    afb v = afb.v(zp0Var.a, false);
                                    int n2 = np0.n(zp0Var.g2);
                                    boolean z5 = zp0Var.r2;
                                    boolean z6 = zp0Var.q2;
                                    String str5 = zp0Var.p2;
                                    ai2 ai2Var = new ai2(zp0Var, W0, b2);
                                    int i28 = v.a;
                                    if (ep7.s1(i28).j5()) {
                                        TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                                        tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z4;
                                        tL_inputStorePaymentStarsGiveaway.winners_are_visible = z5;
                                        tL_inputStorePaymentStarsGiveaway.stars = W0.stars;
                                        ep7.s1(i28);
                                        tL_inputStorePaymentStarsGiveaway.boost_peer = ep7.l1(chat);
                                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                                            tL_inputStorePaymentStarsGiveaway.flags |= 2;
                                            int size8 = arrayList2.size();
                                            int i29 = 0;
                                            while (i29 < size8) {
                                                Object obj11 = arrayList2.get(i29);
                                                i29++;
                                                Activity activity = X;
                                                ArrayList<TLRPC.InputPeer> arrayList7 = tL_inputStorePaymentStarsGiveaway.additional_peers;
                                                ep7.s1(i28);
                                                arrayList7.add(ep7.k1((TLObject) obj11));
                                                X = activity;
                                            }
                                        }
                                        Activity activity2 = X;
                                        int size9 = arrayList.size();
                                        int i30 = 0;
                                        while (i30 < size9) {
                                            Object obj12 = arrayList.get(i30);
                                            i30++;
                                            tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj12)).iso2);
                                        }
                                        if (!tL_inputStorePaymentStarsGiveaway.countries_iso2.isEmpty()) {
                                            tL_inputStorePaymentStarsGiveaway.flags |= 4;
                                        }
                                        if (z6) {
                                            tL_inputStorePaymentStarsGiveaway.flags |= 16;
                                            tL_inputStorePaymentStarsGiveaway.prize_description = str5;
                                        }
                                        noa.B(i28);
                                        tL_inputStorePaymentStarsGiveaway.random_id = noa.D();
                                        tL_inputStorePaymentStarsGiveaway.until_date = n2;
                                        tL_inputStorePaymentStarsGiveaway.currency = W0.currency;
                                        tL_inputStorePaymentStarsGiveaway.amount = W0.amount;
                                        tL_inputStorePaymentStarsGiveaway.users = U0;
                                        if (!g31.b() && yj0.h().j() && (str = W0.store_product) != null) {
                                            pa5 pa5Var2 = new pa5();
                                            pa5Var2.c = "inapp";
                                            pa5Var2.b = str;
                                            yj0.h().o(Arrays.asList(pa5Var2.a()), new ou((Object) v, (Object) ai2Var, (Object) tL_inputStorePaymentStarsGiveaway, (Object) activity2, (byte) 24));
                                            break;
                                        } else {
                                            TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                            tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGiveaway;
                                            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                                            JSONObject u2 = ty0.u(afb.F(), false);
                                            if (u2 != null) {
                                                TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                                                tL_payments_getPaymentForm2.theme_params = tL_dataJSON2;
                                                tL_dataJSON2.data = u2.toString();
                                                tL_payments_getPaymentForm2.flags |= 1;
                                            }
                                            tL_payments_getPaymentForm2.invoice = tL_inputInvoiceStars;
                                            ConnectionsManager.getInstance(i28).sendRequest(tL_payments_getPaymentForm2, new nh8((Object) v, (Object) ai2Var, (Object) tL_inputInvoiceStars, (byte) 25));
                                            break;
                                        }
                                    } else {
                                        e Q2 = LaunchActivity.Q();
                                        if (Q2 != null && Q2.getContext() != null) {
                                            afb.d0(Q2.getContext(), Q2.getResourceProvider());
                                            break;
                                        } else {
                                            afb.d0(X, null);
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
                v53 v53Var = (v53) obj3;
                f71 f71Var = (f71) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, v53Var.K0, (Context) obj2);
                String M04 = on6.M0(2131748480, null);
                ee eeVar4 = alertDialog$Builder4.a;
                eeVar4.V = M04;
                eeVar4.X = on6.M0(2131748481, null);
                alertDialog$Builder4.j(on6.M0(2131745627, null), new mu0((Object) v53Var, (Object) f71Var, this.b, (byte) 2));
                alertDialog$Builder4.g(on6.M0(2131752564, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                break;
            default:
                bp3 bp3Var = (bp3) obj3;
                bp3Var.finishPreviewFragment();
                cm.g3(new jm7((Object) bp3Var, obj2, obj, this.b, (byte) 7), 100L);
                break;
        }
    }

    public /* synthetic */ xp0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
