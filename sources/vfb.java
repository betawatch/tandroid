// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vfb(WalletEngine2 walletEngine2, fyc fycVar, TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = fycVar;
        this.e = tLMethod_wallet_sendTransfer;
        this.d = str;
        this.f = str2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:164|165|(1:174)(5:167|168|(1:170)|171|172)|173)|161|162) */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0458, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0459, code lost:
    
        r5 = r6;
        r1 = r13;
        r4 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v5, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        int i;
        long j2;
        int i2;
        String str;
        byte b = this.a;
        byte b2 = 4;
        SQLiteCursor sQLiteCursor = null;
        sQLiteCursor = null;
        JSONObject jSONObject = null;
        r3 = null;
        TL_stars.SavedStarGift savedStarGift = null;
        p pVar = null;
        boolean z = true;
        ?? r5 = 0;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        Object obj4 = this.b;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((boolean[]) obj5)[0] = true;
                ((ygb) obj4).Z((String) obj2, (TLRPC.ChatInvite) obj3, new ee5((dyc) obj, (byte) 1));
                return;
            case 1:
                et7 et7Var = (et7) obj4;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj3;
                wka wkaVar = (wka) obj;
                try {
                    try {
                        sQLiteCursor = et7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
                        int i3 = 0;
                        long j3 = 0;
                        while (sQLiteCursor.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    TL_stars.StarGift TLdeserialize = TL_stars.StarGift.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    if (TLdeserialize != null) {
                                        arrayList.add(TLdeserialize);
                                    }
                                    byteBufferValue.reuse();
                                    i3 = (int) sQLiteCursor.longValue(1);
                                    j3 = sQLiteCursor.longValue(2);
                                }
                            } catch (Exception e) {
                                e = e;
                                i = i3;
                                j = j3;
                                tk4.g(e, z);
                                j2 = j;
                                i2 = i;
                                cn.g3(new dg(wkaVar, arrayList, i2, j2, arrayList3, arrayList2));
                                return;
                            }
                        }
                        long j4 = 0;
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj6 = arrayList.get(i4);
                            i4++;
                            long j5 = j4;
                            TLRPC.Peer peer = ((TL_stars.StarGift) obj6).released_by;
                            if (peer != null) {
                                long n = km3.n(peer);
                                if (n > j5) {
                                    arrayList4.add(Long.valueOf(n));
                                } else if (n < j5) {
                                    arrayList5.add(Long.valueOf(-n));
                                }
                            }
                            j4 = j5;
                        }
                        if (!arrayList5.isEmpty()) {
                            et7Var.R(TextUtils.join(",", arrayList5), arrayList2);
                        }
                        if (!arrayList4.isEmpty()) {
                            et7Var.m0(arrayList4, arrayList3, false);
                        }
                        sQLiteCursor.dispose();
                        j2 = j3;
                        i2 = i3;
                    } catch (Exception e2) {
                        e = e2;
                        j = 0;
                        z = true;
                        i = 0;
                    }
                    cn.g3(new dg(wkaVar, arrayList, i2, j2, arrayList3, arrayList2));
                    return;
                } finally {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
            case 2:
                ygb ygbVar = (ygb) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                dyc dycVar = (dyc) obj;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj3;
                if (tL_error != null) {
                    dycVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                    paymentForm.invoice.recurring = true;
                    pq7.v1(ygbVar.a).o4(paymentForm.users, false);
                    pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject);
                }
                if (pVar == null) {
                    dycVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                    return;
                }
                pVar.d1 = new wka(dycVar, (byte) 14);
                e R = LaunchActivity.R();
                if (R != null) {
                    if (!cn.w1(R)) {
                        R.presentFragment(pVar);
                        return;
                    }
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    R.showAsSheet(pVar, wi0Var);
                    return;
                }
                return;
            case 3:
                List list = (List) obj4;
                dyc dycVar2 = (dyc) obj;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj5;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj3;
                if (list.isEmpty()) {
                    tk4.b("StarsController.buy queryProductDetails done: no products");
                    cn.g3(new be5(dycVar2, b2));
                    return;
                }
                b69 b69Var = (b69) list.get(0);
                y59 a = b69Var.a();
                if (a == null) {
                    tk4.b("StarsController.buy queryProductDetails done: no details");
                    cn.g3(new be5(dycVar2, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                yk0.h().c(b69Var.c, new gy(dycVar2, (byte) 17));
                yk0.h().h = new be5(dycVar2, (byte) 6);
                tk4.b("StarsController.buy launchBillingFlow");
                yk0 h = yk0.h();
                k5 a2 = k5.a(hwc.w0);
                bm2 bm2Var = new bm2((byte) 8, (boolean) r5);
                bm2Var.c0((b69) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(bm2Var.C()));
                return;
            case 4:
                TLObject tLObject2 = (TLObject) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj3;
                kyc kycVar = (kyc) obj;
                int i5 = ((ygb) obj4).a;
                ((ef) obj5).dismiss();
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    pq7.v1(i5).o4(tL_payments_savedStarGifts.users, false);
                    pq7.v1(i5).h4(tL_payments_savedStarGifts.chats, false);
                    while (r5 < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift2 = tL_payments_savedStarGifts.gifts.get(r5);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift2.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift2.saved_id)) {
                            savedStarGift = savedStarGift2;
                        } else {
                            r5++;
                        }
                    }
                }
                kycVar.a(savedStarGift);
                return;
            case 5:
                iob iobVar = (iob) obj4;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                TextView textView = (TextView) obj;
                iobVar.i2 = 0;
                String str3 = iobVar.h2;
                if (str3 == null || !str3.equals(str2)) {
                    return;
                }
                if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    textView.setText(xo6.M0(2131748874, null));
                    n9c.X(textView, l8c.q6, iobVar.K0);
                    iobVar.j2 = true;
                    return;
                } else {
                    textView.setText(xo6.M0(2131748869, null));
                    n9c.X(textView, l8c.j7, iobVar.K0);
                    iobVar.j2 = false;
                    return;
                }
            case 6:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList6 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLMethod_messages_getStickers) obj5).emoticon;
                pob pobVar = ((oob) obj4).a;
                if (str4.equals(pobVar.V)) {
                    pobVar.S = 0;
                    if (tLObject4 instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject4;
                        int size2 = arrayList6.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i6 = 0; i6 < size3; i6++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i6);
                            if (longSparseArray.indexOfKey(document.id) < 0) {
                                arrayList6.add(document);
                            }
                        }
                        if (size2 != arrayList6.size()) {
                            pobVar.M.put(arrayList6, pobVar.V);
                            if (size2 == 0) {
                                pobVar.N.add(arrayList6);
                            }
                            pobVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                rtb rtbVar = (rtb) obj4;
                TLObject tLObject5 = (TLObject) obj2;
                TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = (TLMethod_phone_getGroupCallStreamRtmpUrl) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                wtb wtbVar = rtbVar.d0;
                ((ef) obj5).dismiss();
                if (!(tLObject5 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    if (tL_error3 != null) {
                        zz0 zz0Var = wtbVar.c;
                        int i7 = wtb.W1;
                        new d61(zz0Var, wtbVar.K0).g0(tL_error3, true);
                        return;
                    }
                    return;
                }
                y63[] y63VarArr = new y63[1];
                Context context = rtbVar.getContext();
                int i8 = wtb.W1;
                y63 y63Var = new y63(context, wtbVar.a, tLMethod_phone_getGroupCallStreamRtmpUrl, (TL_phone.groupCallStreamRtmpUrl) tLObject5, wtbVar.E1 ? null : new vh9(rtbVar, y63VarArr, (byte) 24), new cb3());
                y63VarArr[0] = y63Var;
                y63Var.show();
                return;
            case 8:
                dzb dzbVar = (dzb) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        w51 I = d61.b0(T).I(R.raw.gift, xo6.M0(2131746419, null), xo6.M0(2131746418, null));
                        I.j = 5000;
                        I.j();
                        return;
                    }
                    if (userFull != null) {
                        int i9 = userFull.flags2;
                        if (tL_birthday == null) {
                            userFull.flags2 = i9 & (-33);
                        } else {
                            userFull.flags2 = i9 | 32;
                        }
                        userFull.birthday = tL_birthday;
                        et7.a0(dzbVar.a).p2(userFull, false);
                    }
                    if (tL_error4 == null || (str = tL_error4.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                        ax2.v(null, 2131743325, d61.b0(T), R.raw.error, 36);
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dzbVar.b.getContext());
                    String M0 = xo6.M0(2131746415, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131746416, null);
                    y50.v(null, 2131747393, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                ((kdc) obj4).k((ViewGroup) obj5, (h8c) obj2, (to0) obj3, (gvb) obj);
                return;
            case 10:
                imc imcVar = (imc) obj4;
                pq7 pq7Var = (pq7) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                g76 g76Var = (g76) obj3;
                g76 g76Var2 = (g76) obj;
                yx1 yx1Var = imcVar.s;
                if (!pq7Var.s2(imcVar.f, tL_forumTopic.id, null)) {
                    g76Var.N(g76Var2);
                    return;
                }
                g76Var.v();
                h58.n(imcVar.e).G(imcVar.f, tL_forumTopic.id, false);
                if (d61.a(yx1Var)) {
                    d61.z(yx1Var, 4, 0, imcVar.h).j();
                    return;
                }
                return;
            case 11:
                hqc hqcVar = (hqc) obj4;
                fi7 fi7Var = (fi7) obj5;
                String str5 = (String) obj2;
                w41 w41Var = (w41) obj3;
                fi7Var.k.originalLanguage = str5;
                hqcVar.getMessagesStorage().c2(w41Var.a, fi7Var.k);
                hqcVar.P.remove(w41Var);
                ((st2) obj).a(str5);
                return;
            case 12:
                ((WalletEngine2) obj4).lambda$emulateSendNFT$22((AtomicBoolean) obj5, (dyc) obj, (TL_wallet.walletTransaction) obj3, (String) obj2);
                return;
            case 13:
                ((WalletEngine2) obj4).lambda$prepareSend$52((fyc) obj5, (TLMethod_wallet_sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                p89 p89Var = (p89) obj3;
                String str6 = (String) obj2;
                dx0 dx0Var = (dx0) obj;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                boolean z2 = g41.a;
                webView.onPause();
                webView.destroy();
                cn.F2(webView);
                cn.F2(p89Var);
                try {
                    jSONObject = new JSONObject(str6);
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
                dx0Var.a(jSONObject);
                return;
        }
    }

    public /* synthetic */ vfb(iob iobVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = iobVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public /* synthetic */ vfb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ vfb(List list, dyc dycVar, TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup, TL_stars.TL_starsTopupOption tL_starsTopupOption, Activity activity) {
        this.a = (byte) 3;
        this.b = list;
        this.f = dycVar;
        this.c = tL_inputStorePaymentStarsTopup;
        this.d = tL_starsTopupOption;
        this.e = activity;
    }

    public /* synthetic */ vfb(ygb ygbVar, TLRPC.TL_error tL_error, dyc dycVar, TLObject tLObject, TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars) {
        this.a = (byte) 2;
        this.b = ygbVar;
        this.c = tL_error;
        this.f = dycVar;
        this.d = tLObject;
        this.e = tL_inputInvoiceStars;
    }

    public /* synthetic */ vfb(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, dyc dycVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = dycVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public /* synthetic */ vfb(boolean[] zArr, WebView webView, p89 p89Var, String str, dx0 dx0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = p89Var;
        this.d = str;
        this.f = dx0Var;
    }
}
