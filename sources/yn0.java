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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yn0(ao0 ao0Var, TL_stories.PrepaidGiveaway prepaidGiveaway, long j, e eVar) {
        this.a = (byte) 0;
        this.c = ao0Var;
        this.d = prepaidGiveaway;
        this.b = j;
        this.e = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        String str;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ao0 ao0Var = (ao0) obj3;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = ao0Var.Z1;
                ArrayList arrayList2 = ao0Var.X1;
                TLRPC.Chat chat = ao0Var.W1;
                ArrayList arrayList3 = ao0Var.Y1;
                ArrayList arrayList4 = ao0Var.a2;
                n8 n8Var = ao0Var.l2;
                if (!n8Var.a.R) {
                    if (!ao0Var.e1()) {
                        int i2 = ao0Var.c2;
                        int i3 = pn0.w;
                        byte b2 = 4;
                        byte b3 = 2;
                        byte b4 = 16;
                        if (i2 != 3) {
                            if (ao0Var.d2 != 1) {
                                ArrayList c = on0.c(ao0Var.a1(), arrayList4);
                                int i4 = 0;
                                while (i4 < c.size()) {
                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i4);
                                    if (tL_premiumGiftCodeOption.months == ao0Var.g2) {
                                        if (on0.j()) {
                                            List list = ao0Var.T1;
                                            Context context = ao0Var.getContext();
                                            kqb kqbVar = ao0Var.J0;
                                            tn0 tn0Var = new tn0(ao0Var, b3);
                                            if (tL_premiumGiftCodeOption.store_product == null) {
                                                ArrayList arrayList5 = new ArrayList();
                                                int size = arrayList4.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj4 = arrayList4.get(i5);
                                                    i5++;
                                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) obj4;
                                                    if (tL_premiumGiftCodeOption2.months == tL_premiumGiftCodeOption.months && tL_premiumGiftCodeOption2.store_product != null && list.contains(Integer.valueOf(tL_premiumGiftCodeOption2.users))) {
                                                        arrayList5.add(tL_premiumGiftCodeOption2);
                                                    }
                                                }
                                                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption3 = (TLRPC.TL_premiumGiftCodeOption) arrayList5.get(0);
                                                int size2 = arrayList5.size();
                                                int i6 = 0;
                                                while (i6 < size2) {
                                                    Object obj5 = arrayList5.get(i6);
                                                    i6++;
                                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption4 = (TLRPC.TL_premiumGiftCodeOption) obj5;
                                                    int i7 = tL_premiumGiftCodeOption.users;
                                                    int i8 = tL_premiumGiftCodeOption4.users;
                                                    if (i7 > i8 && i8 > tL_premiumGiftCodeOption3.users) {
                                                        tL_premiumGiftCodeOption3 = tL_premiumGiftCodeOption4;
                                                    }
                                                }
                                                String G = sc6.G(tL_premiumGiftCodeOption3.months, "GiftMonths", new Object[0]);
                                                int i9 = tL_premiumGiftCodeOption.users;
                                                int i10 = tL_premiumGiftCodeOption3.users;
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                                                String M0 = sc6.M0(2131753287, "BoostingReduceQuantity");
                                                hd hdVar = alertDialog$Builder.a;
                                                hdVar.S = M0;
                                                hdVar.U = gl.T2(sc6.G(i9, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i10)));
                                                alertDialog$Builder.j(sc6.M0(2131746060, "Reduce"), new o(tn0Var, tL_premiumGiftCodeOption3, (byte) 20));
                                                alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), new eu9((byte) 16));
                                                alertDialog$Builder.o();
                                                break;
                                            }
                                        }
                                        int i11 = ao0Var.e2;
                                        int i12 = h08.w;
                                        boolean z = i11 == 1;
                                        int n = on0.n(ao0Var.h2);
                                        n8Var.b(true);
                                        boolean z2 = ao0Var.s2;
                                        boolean z3 = ao0Var.r2;
                                        String str2 = ao0Var.q2;
                                        tn0 tn0Var2 = new tn0(ao0Var, (byte) 3);
                                        tn0 tn0Var3 = new tn0(ao0Var, b2);
                                        boolean j = on0.j();
                                        int i13 = pdc.t0;
                                        if (!j) {
                                            ce7 s1 = ce7.s1(i13);
                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pdc.t0);
                                            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                            TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
                                            TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                            tL_inputStorePaymentPremiumGiveaway.only_new_subscribers = z;
                                            tL_inputStorePaymentPremiumGiveaway.winners_are_visible = z2;
                                            tL_inputStorePaymentPremiumGiveaway.prize_description = str2;
                                            tL_inputStorePaymentPremiumGiveaway.until_date = n;
                                            int i14 = tL_inputStorePaymentPremiumGiveaway.flags;
                                            tL_inputStorePaymentPremiumGiveaway.flags = i14 | 6;
                                            if (z3) {
                                                tL_inputStorePaymentPremiumGiveaway.flags = i14 | 22;
                                            }
                                            tL_inputStorePaymentPremiumGiveaway.random_id = System.currentTimeMillis();
                                            tL_inputStorePaymentPremiumGiveaway.additional_peers = new ArrayList<>();
                                            int size3 = arrayList2.size();
                                            int i15 = 0;
                                            while (i15 < size3) {
                                                Object obj6 = arrayList2.get(i15);
                                                int i16 = i15 + 1;
                                                TLObject tLObject = (TLObject) obj6;
                                                if (tLObject instanceof TLRPC.Chat) {
                                                    i = i16;
                                                    tL_inputStorePaymentPremiumGiveaway.additional_peers.add(s1.j1(-((TLRPC.Chat) tLObject).id));
                                                } else {
                                                    i = i16;
                                                }
                                                i15 = i;
                                            }
                                            tL_inputStorePaymentPremiumGiveaway.boost_peer = s1.j1(-chat.id);
                                            tL_inputStorePaymentPremiumGiveaway.boost_peer = s1.j1(-chat.id);
                                            tL_inputStorePaymentPremiumGiveaway.currency = tL_premiumGiftCodeOption.currency;
                                            tL_inputStorePaymentPremiumGiveaway.amount = tL_premiumGiftCodeOption.amount;
                                            int size4 = arrayList.size();
                                            int i17 = 0;
                                            while (i17 < size4) {
                                                Object obj7 = arrayList.get(i17);
                                                i17++;
                                                tL_inputStorePaymentPremiumGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj7)).iso2);
                                            }
                                            tL_inputInvoicePremiumGiftCode.purpose = tL_inputStorePaymentPremiumGiveaway;
                                            tL_inputInvoicePremiumGiftCode.option = tL_premiumGiftCodeOption;
                                            JSONObject u = xw0.u(eVar.getResourceProvider(), false);
                                            if (u != null) {
                                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                                tL_dataJSON.data = u.toString();
                                                tL_payments_getPaymentForm.flags |= 1;
                                            }
                                            tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftCode;
                                            connectionsManager.sendRequest(tL_payments_getPaymentForm, new in0((Object) tn0Var3, (Object) s1, (Object) tL_inputInvoicePremiumGiftCode, (Object) eVar, (Object) tn0Var2, (byte) 0));
                                            break;
                                        } else {
                                            ce7 s12 = ce7.s1(i13);
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(pdc.t0);
                                            TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway2 = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                            tL_inputStorePaymentPremiumGiveaway2.only_new_subscribers = z;
                                            tL_inputStorePaymentPremiumGiveaway2.winners_are_visible = z2;
                                            tL_inputStorePaymentPremiumGiveaway2.prize_description = str2;
                                            tL_inputStorePaymentPremiumGiveaway2.until_date = n;
                                            int i18 = tL_inputStorePaymentPremiumGiveaway2.flags;
                                            tL_inputStorePaymentPremiumGiveaway2.flags = i18 | 6;
                                            if (z3) {
                                                tL_inputStorePaymentPremiumGiveaway2.flags = i18 | 22;
                                            }
                                            tL_inputStorePaymentPremiumGiveaway2.random_id = System.currentTimeMillis();
                                            tL_inputStorePaymentPremiumGiveaway2.additional_peers = new ArrayList<>();
                                            int size5 = arrayList2.size();
                                            int i19 = 0;
                                            while (i19 < size5) {
                                                Object obj8 = arrayList2.get(i19);
                                                i19++;
                                                TLObject tLObject2 = (TLObject) obj8;
                                                if (tLObject2 instanceof TLRPC.Chat) {
                                                    tL_inputStorePaymentPremiumGiveaway2.additional_peers.add(s12.j1(-((TLRPC.Chat) tLObject2).id));
                                                }
                                            }
                                            tL_inputStorePaymentPremiumGiveaway2.boost_peer = s12.j1(-chat.id);
                                            int size6 = arrayList.size();
                                            int i20 = 0;
                                            while (i20 < size6) {
                                                Object obj9 = arrayList.get(i20);
                                                i20++;
                                                tL_inputStorePaymentPremiumGiveaway2.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj9)).iso2);
                                            }
                                            ff3 ff3Var = new ff3();
                                            ff3Var.b = "inapp";
                                            ff3Var.a = tL_premiumGiftCodeOption.store_product;
                                            di0.h().o(Arrays.asList(ff3Var.a()), new jh((Object) tL_inputStorePaymentPremiumGiveaway2, (Object) tL_premiumGiftCodeOption, (Object) connectionsManager2, (Object) tn0Var3, (Object) tn0Var2, (Object) eVar, (byte) 3));
                                            break;
                                        }
                                    } else {
                                        i4++;
                                        b3 = b3;
                                    }
                                }
                                break;
                            } else {
                                ArrayList c2 = on0.c(arrayList3.size(), arrayList4);
                                int i21 = 0;
                                while (i21 < c2.size()) {
                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption5 = (TLRPC.TL_premiumGiftCodeOption) c2.get(i21);
                                    if (tL_premiumGiftCodeOption5.months == ao0Var.g2 && arrayList3.size() > 0) {
                                        if (on0.j()) {
                                            Context context2 = ao0Var.getContext();
                                            kqb kqbVar2 = ao0Var.J0;
                                            if (tL_premiumGiftCodeOption5.store_product == null) {
                                                ArrayList arrayList6 = new ArrayList();
                                                int size7 = arrayList4.size();
                                                int i22 = 0;
                                                while (i22 < size7) {
                                                    Object obj10 = arrayList4.get(i22);
                                                    i22++;
                                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption6 = (TLRPC.TL_premiumGiftCodeOption) obj10;
                                                    if (tL_premiumGiftCodeOption6.months == tL_premiumGiftCodeOption5.months && tL_premiumGiftCodeOption6.store_product != null) {
                                                        arrayList6.add(Integer.valueOf(tL_premiumGiftCodeOption6.users));
                                                    }
                                                }
                                                String join = TextUtils.join(", ", arrayList6);
                                                int i23 = tL_premiumGiftCodeOption5.users;
                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, kqbVar2, context2);
                                                String M02 = sc6.M0(2131753287, "BoostingReduceQuantity");
                                                hd hdVar2 = alertDialog$Builder2.a;
                                                hdVar2.S = M02;
                                                hdVar2.U = gl.T2(sc6.G(i23, "BoostingReduceUsersTextPlural", join));
                                                alertDialog$Builder2.j(sc6.M0(2131747550, "OK"), new eu9(b4));
                                                alertDialog$Builder2.o();
                                                break;
                                            }
                                        }
                                        n8Var.b(true);
                                        on0.m(arrayList3, tL_premiumGiftCodeOption5, ao0Var.W1, null, eVar, new tn0(ao0Var, (byte) 0), new tn0(ao0Var, (byte) 1));
                                        break;
                                    } else {
                                        i21++;
                                        b4 = 16;
                                    }
                                }
                                break;
                            }
                        } else {
                            Activity X = gl.X(ao0Var.getContext());
                            if (X == null) {
                                X = LaunchActivity.H1;
                            }
                            if (X != null && !X.isFinishing()) {
                                TL_stars.TL_starsGiveawayOption c1 = ao0Var.c1(ao0Var.k2);
                                int a1 = ao0Var.a1();
                                if (c1 != null) {
                                    n8Var.a.setLoading(true);
                                    int i24 = ao0Var.e2;
                                    int i25 = h08.w;
                                    boolean z4 = i24 == 1;
                                    wza v = wza.v(ao0Var.a, false);
                                    int n2 = on0.n(ao0Var.h2);
                                    boolean z5 = ao0Var.s2;
                                    boolean z6 = ao0Var.r2;
                                    String str3 = ao0Var.q2;
                                    ze2 ze2Var = new ze2(ao0Var, c1, b3);
                                    int i26 = v.a;
                                    if (!ce7.s1(i26).i5()) {
                                        e Q = LaunchActivity.Q();
                                        if (Q != null && Q.getContext() != null) {
                                            wza.d0(Q.getContext(), Q.getResourceProvider());
                                            break;
                                        } else {
                                            wza.d0(X, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                                        tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z4;
                                        tL_inputStorePaymentStarsGiveaway.winners_are_visible = z5;
                                        tL_inputStorePaymentStarsGiveaway.stars = c1.stars;
                                        ce7.s1(i26);
                                        tL_inputStorePaymentStarsGiveaway.boost_peer = ce7.l1(chat);
                                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                                            tL_inputStorePaymentStarsGiveaway.flags |= 2;
                                            int size8 = arrayList2.size();
                                            int i27 = 0;
                                            while (i27 < size8) {
                                                Object obj11 = arrayList2.get(i27);
                                                i27++;
                                                ArrayList<TLRPC.InputPeer> arrayList7 = tL_inputStorePaymentStarsGiveaway.additional_peers;
                                                ce7.s1(i26);
                                                arrayList7.add(ce7.k1((TLObject) obj11));
                                            }
                                        }
                                        int size9 = arrayList.size();
                                        int i28 = 0;
                                        while (i28 < size9) {
                                            Object obj12 = arrayList.get(i28);
                                            i28++;
                                            tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj12)).iso2);
                                        }
                                        if (!tL_inputStorePaymentStarsGiveaway.countries_iso2.isEmpty()) {
                                            tL_inputStorePaymentStarsGiveaway.flags |= 4;
                                        }
                                        if (z6) {
                                            tL_inputStorePaymentStarsGiveaway.flags |= 16;
                                            tL_inputStorePaymentStarsGiveaway.prize_description = str3;
                                        }
                                        eaa.B(i26);
                                        tL_inputStorePaymentStarsGiveaway.random_id = eaa.D();
                                        tL_inputStorePaymentStarsGiveaway.until_date = n2;
                                        tL_inputStorePaymentStarsGiveaway.currency = c1.currency;
                                        tL_inputStorePaymentStarsGiveaway.amount = c1.amount;
                                        tL_inputStorePaymentStarsGiveaway.users = a1;
                                        if (!g11.b() && di0.h().j() && (str = c1.store_product) != null) {
                                            ff3 ff3Var2 = new ff3();
                                            ff3Var2.b = "inapp";
                                            ff3Var2.a = str;
                                            di0.h().o(Arrays.asList(ff3Var2.a()), new ot((Object) v, (Object) ze2Var, (Object) tL_inputStorePaymentStarsGiveaway, (Object) X, (byte) 24));
                                            break;
                                        } else {
                                            TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                            tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGiveaway;
                                            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                                            JSONObject u2 = xw0.u(wza.F(), false);
                                            if (u2 != null) {
                                                TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                                                tL_payments_getPaymentForm2.theme_params = tL_dataJSON2;
                                                tL_dataJSON2.data = u2.toString();
                                                tL_payments_getPaymentForm2.flags |= 1;
                                            }
                                            tL_payments_getPaymentForm2.invoice = tL_inputInvoiceStars;
                                            ConnectionsManager.getInstance(i26).sendRequest(tL_payments_getPaymentForm2, new qp8(v, ze2Var, tL_inputInvoiceStars, (byte) 20));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway ? (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway : null;
                        ew4 ew4Var = new ew4((Object) ao0Var, (TLObject) prepaidGiveaway, (TLObject) tL_prepaidStarsGiveaway, this.b, tL_prepaidStarsGiveaway != null ? tL_prepaidStarsGiveaway.stars : 0L, (byte) 2);
                        e Q2 = LaunchActivity.Q();
                        if (Q2 != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, Q2.getResourceProvider(), Q2.getContext());
                            String M03 = sc6.M0(2131753176, null);
                            hd hdVar3 = alertDialog$Builder3.a;
                            hdVar3.S = M03;
                            hdVar3.U = gl.T2(sc6.M0(2131753177, null));
                            alertDialog$Builder3.j(sc6.M0(2131744564, null), new tg0(ew4Var, (byte) 5));
                            alertDialog$Builder3.g(sc6.M0(2131752562, null), new rm0((byte) 1));
                            alertDialog$Builder3.o();
                            break;
                        }
                    }
                }
                break;
            case 1:
                h23 h23Var = (h23) obj3;
                d51 d51Var = (d51) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, h23Var.J0, (Context) obj2);
                String M04 = sc6.M0(2131748544, null);
                hd hdVar4 = alertDialog$Builder4.a;
                hdVar4.S = M04;
                hdVar4.U = sc6.M0(2131748545, null);
                alertDialog$Builder4.j(sc6.M0(2131745743, null), new ps0((Object) h23Var, (Object) d51Var, this.b, (byte) 2));
                alertDialog$Builder4.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                break;
            default:
                dk3 dk3Var = (dk3) obj3;
                dk3Var.finishPreviewFragment();
                gl.e3(new jb7((Object) dk3Var, obj2, obj, this.b, (byte) 7), 100L);
                break;
        }
    }

    public /* synthetic */ yn0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
