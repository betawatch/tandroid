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
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wq0(yq0 yq0Var, TL_stories.PrepaidGiveaway prepaidGiveaway, long j, e eVar) {
        this.a = (byte) 0;
        this.c = yq0Var;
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
                yq0 yq0Var = (yq0) obj3;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = yq0Var.Y1;
                ArrayList arrayList2 = yq0Var.W1;
                TLRPC.Chat chat = yq0Var.V1;
                ArrayList arrayList3 = yq0Var.X1;
                ArrayList arrayList4 = yq0Var.Z1;
                p8 p8Var = yq0Var.k2;
                if (!p8Var.a.U) {
                    byte b2 = 8;
                    if (yq0Var.Z0()) {
                        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway ? (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway : null;
                        d55 d55Var = new d55((Object) yq0Var, (TLObject) prepaidGiveaway, (TLObject) tL_prepaidStarsGiveaway, this.b, tL_prepaidStarsGiveaway != null ? tL_prepaidStarsGiveaway.stars : 0L, (byte) 2);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = uo6.M0(2131753146, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            efVar.X = cn.W2(uo6.M0(2131753147, null));
                            alertDialog$Builder.j(uo6.M0(2131744368, null), new wg0(d55Var, b2));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), new oo0((byte) 3));
                            alertDialog$Builder.o();
                            break;
                        }
                    } else {
                        int i3 = yq0Var.b2;
                        int i4 = nq0.w;
                        byte b3 = 4;
                        byte b4 = 2;
                        if (i3 != 3) {
                            byte b5 = 4;
                            if (yq0Var.c2 == 1) {
                                ArrayList c = mq0.c(arrayList3.size(), arrayList4);
                                for (int i5 = 0; i5 < c.size(); i5++) {
                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i5);
                                    if (tL_premiumGiftCodeOption.months == yq0Var.f2 && arrayList3.size() > 0) {
                                        if (mq0.j()) {
                                            Context context = yq0Var.getContext();
                                            z6c z6cVar = yq0Var.K0;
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
                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, z6cVar, context);
                                                String M02 = uo6.M0(2131753257, "BoostingReduceQuantity");
                                                ef efVar2 = alertDialog$Builder2.a;
                                                efVar2.V = M02;
                                                efVar2.X = cn.W2(uo6.G(i7, "BoostingReduceUsersTextPlural", join));
                                                alertDialog$Builder2.j(uo6.M0(2131747396, "OK"), new wfa((byte) 8));
                                                alertDialog$Builder2.o();
                                                break;
                                            }
                                        }
                                        p8Var.b(true);
                                        mq0.m(arrayList3, tL_premiumGiftCodeOption, yq0Var.V1, null, eVar, new rq0(yq0Var, (byte) 0), new rq0(yq0Var, (byte) 1));
                                        break;
                                    }
                                }
                                break;
                            } else {
                                ArrayList c2 = mq0.c(yq0Var.V0(), arrayList4);
                                int i8 = 0;
                                while (i8 < c2.size()) {
                                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption3 = (TLRPC.TL_premiumGiftCodeOption) c2.get(i8);
                                    if (tL_premiumGiftCodeOption3.months == yq0Var.f2) {
                                        if (mq0.j()) {
                                            List list = yq0Var.S1;
                                            Context context2 = yq0Var.getContext();
                                            z6c z6cVar2 = yq0Var.K0;
                                            rq0 rq0Var = new rq0(yq0Var, b4);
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
                                                String G = uo6.G(tL_premiumGiftCodeOption5.months, "GiftMonths", new Object[0]);
                                                int i13 = tL_premiumGiftCodeOption3.users;
                                                int i14 = tL_premiumGiftCodeOption5.users;
                                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, z6cVar2, context2);
                                                String M03 = uo6.M0(2131753257, "BoostingReduceQuantity");
                                                ef efVar3 = alertDialog$Builder3.a;
                                                efVar3.V = M03;
                                                efVar3.X = cn.W2(uo6.G(i13, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i14)));
                                                alertDialog$Builder3.j(uo6.M0(2131745905, "Reduce"), new n(rq0Var, tL_premiumGiftCodeOption5, (byte) 20));
                                                alertDialog$Builder3.g(uo6.M0(2131752532, "Cancel"), new wfa((byte) 8));
                                                alertDialog$Builder3.o();
                                                break;
                                            }
                                        }
                                        int i15 = yq0Var.d2;
                                        int i16 = ee8.w;
                                        boolean z = i15 == 1;
                                        int n = mq0.n(yq0Var.g2);
                                        p8Var.b(true);
                                        boolean z2 = yq0Var.r2;
                                        boolean z3 = yq0Var.q2;
                                        String str2 = yq0Var.p2;
                                        rq0 rq0Var2 = new rq0(yq0Var, (byte) 3);
                                        rq0 rq0Var3 = new rq0(yq0Var, b5);
                                        boolean j = mq0.j();
                                        int i17 = yuc.w0;
                                        if (j) {
                                            cq7 w1 = cq7.w1(i17);
                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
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
                                                int i20 = i19 + 1;
                                                TLObject tLObject = (TLObject) obj7;
                                                if (tLObject instanceof TLRPC.Chat) {
                                                    i = i20;
                                                    tL_inputStorePaymentPremiumGiveaway.additional_peers.add(w1.n1(-((TLRPC.Chat) tLObject).id));
                                                } else {
                                                    i = i20;
                                                }
                                                i19 = i;
                                            }
                                            tL_inputStorePaymentPremiumGiveaway.boost_peer = w1.n1(-chat.id);
                                            int size5 = arrayList.size();
                                            int i21 = 0;
                                            while (i21 < size5) {
                                                Object obj8 = arrayList.get(i21);
                                                i21++;
                                                tL_inputStorePaymentPremiumGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj8)).iso2);
                                            }
                                            x53 x53Var = new x53();
                                            x53Var.c = "inapp";
                                            x53Var.b = tL_premiumGiftCodeOption3.store_product;
                                            yk0.h().o(Arrays.asList(x53Var.a()), new fj((Object) tL_inputStorePaymentPremiumGiveaway, (Object) tL_premiumGiftCodeOption3, (Object) connectionsManager, (Object) rq0Var3, (Object) rq0Var2, (Object) eVar, (byte) 3));
                                            break;
                                        } else {
                                            cq7 w12 = cq7.w1(i17);
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(yuc.w0);
                                            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                                            TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
                                            TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway2 = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                            tL_inputStorePaymentPremiumGiveaway2.only_new_subscribers = z;
                                            tL_inputStorePaymentPremiumGiveaway2.winners_are_visible = z2;
                                            tL_inputStorePaymentPremiumGiveaway2.prize_description = str2;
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
                                                    tL_inputStorePaymentPremiumGiveaway2.additional_peers.add(w12.n1(-((TLRPC.Chat) tLObject2).id));
                                                } else {
                                                    i2 = i24;
                                                }
                                                i23 = i2;
                                            }
                                            tL_inputStorePaymentPremiumGiveaway2.boost_peer = w12.n1(-chat.id);
                                            tL_inputStorePaymentPremiumGiveaway2.boost_peer = w12.n1(-chat.id);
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
                                            JSONObject u = rz0.u(eVar.getResourceProvider(), false);
                                            if (u != null) {
                                                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                                                tL_dataJSON.data = u.toString();
                                            }
                                            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftCode;
                                            connectionsManager2.sendRequest(tLMethod_payments_getPaymentForm, new gq0((Object) rq0Var3, (Object) w12, (Object) tL_inputInvoicePremiumGiftCode, (Object) eVar, (Object) rq0Var2, (byte) 0));
                                            break;
                                        }
                                    } else {
                                        i8++;
                                        b5 = b5;
                                    }
                                }
                                break;
                            }
                        } else {
                            Activity X = cn.X(yq0Var.getContext());
                            if (X == null) {
                                X = LaunchActivity.N1;
                            }
                            if (X != null && !X.isFinishing()) {
                                TL_stars.TL_starsGiveawayOption X0 = yq0Var.X0(yq0Var.j2);
                                int V0 = yq0Var.V0();
                                if (X0 != null) {
                                    p8Var.a.setLoading(true);
                                    int i26 = yq0Var.d2;
                                    int i27 = ee8.w;
                                    boolean z4 = i26 == 1;
                                    zfb v = zfb.v(yq0Var.a, false);
                                    int n2 = mq0.n(yq0Var.g2);
                                    boolean z5 = yq0Var.r2;
                                    boolean z6 = yq0Var.q2;
                                    String str3 = yq0Var.p2;
                                    cj2 cj2Var = new cj2(yq0Var, X0, b3);
                                    int i28 = v.a;
                                    if (cq7.w1(i28).o5()) {
                                        TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                                        tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z4;
                                        tL_inputStorePaymentStarsGiveaway.winners_are_visible = z5;
                                        tL_inputStorePaymentStarsGiveaway.stars = X0.stars;
                                        cq7.w1(i28);
                                        tL_inputStorePaymentStarsGiveaway.boost_peer = cq7.p1(chat);
                                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                                            tL_inputStorePaymentStarsGiveaway.flags |= 2;
                                            int size8 = arrayList2.size();
                                            int i29 = 0;
                                            while (i29 < size8) {
                                                Object obj11 = arrayList2.get(i29);
                                                i29++;
                                                Activity activity = X;
                                                ArrayList<TLRPC.InputPeer> arrayList7 = tL_inputStorePaymentStarsGiveaway.additional_peers;
                                                cq7.w1(i28);
                                                arrayList7.add(cq7.o1((TLObject) obj11));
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
                                            tL_inputStorePaymentStarsGiveaway.prize_description = str3;
                                        }
                                        epa.B(i28);
                                        tL_inputStorePaymentStarsGiveaway.random_id = epa.D();
                                        tL_inputStorePaymentStarsGiveaway.until_date = n2;
                                        tL_inputStorePaymentStarsGiveaway.currency = X0.currency;
                                        tL_inputStorePaymentStarsGiveaway.amount = X0.amount;
                                        tL_inputStorePaymentStarsGiveaway.users = V0;
                                        if (!e41.b() && yk0.h().j() && (str = X0.store_product) != null) {
                                            x53 x53Var2 = new x53();
                                            x53Var2.c = "inapp";
                                            x53Var2.b = str;
                                            yk0.h().o(Arrays.asList(x53Var2.a()), new ov((Object) v, (Object) cj2Var, (Object) tL_inputStorePaymentStarsGiveaway, (Object) activity2, (byte) 24));
                                            break;
                                        } else {
                                            TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                            tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGiveaway;
                                            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm2 = new TLMethod_payments_getPaymentForm();
                                            JSONObject u2 = rz0.u(zfb.F(), false);
                                            if (u2 != null) {
                                                TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                                                tLMethod_payments_getPaymentForm2.theme_params = tL_dataJSON2;
                                                tL_dataJSON2.data = u2.toString();
                                            }
                                            tLMethod_payments_getPaymentForm2.invoice = tL_inputInvoiceStars;
                                            ConnectionsManager.getInstance(i28).sendRequest(tLMethod_payments_getPaymentForm2, new q39(v, cj2Var, tL_inputInvoiceStars, (byte) 22));
                                            break;
                                        }
                                    } else {
                                        e R2 = LaunchActivity.R();
                                        if (R2 != null && R2.getContext() != null) {
                                            zfb.d0(R2.getContext(), R2.getResourceProvider());
                                            break;
                                        } else {
                                            zfb.d0(X, null);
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
                w63 w63Var = (w63) obj3;
                d81 d81Var = (d81) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, w63Var.K0, (Context) obj2);
                String M04 = uo6.M0(2131748437, null);
                ef efVar4 = alertDialog$Builder4.a;
                efVar4.V = M04;
                efVar4.X = uo6.M0(2131748438, null);
                alertDialog$Builder4.j(uo6.M0(2131745585, null), new lv0((Object) w63Var, (Object) d81Var, this.b, (byte) 2));
                alertDialog$Builder4.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                break;
            default:
                eq3 eq3Var = (eq3) obj3;
                eq3Var.finishPreviewFragment();
                cn.h3(new bn7((Object) eq3Var, obj2, obj, this.b, (byte) 7), 100L);
                break;
        }
    }

    public /* synthetic */ wq0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
