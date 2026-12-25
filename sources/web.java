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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class web implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ web(WalletEngine2 walletEngine2, xwc xwcVar, TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = xwcVar;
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
                ((zfb) obj4).Z((String) obj2, (TLRPC.ChatInvite) obj3, new ae5((vwc) obj, (byte) 1));
                return;
            case 1:
                qs7 qs7Var = (qs7) obj4;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj3;
                cka ckaVar = (cka) obj;
                try {
                    try {
                        sQLiteCursor = qs7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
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
                                rk4.g(e, z);
                                j2 = j;
                                i2 = i;
                                cn.g3(new dg(ckaVar, arrayList, i2, j2, arrayList3, arrayList2));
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
                                long n = im3.n(peer);
                                if (n > j5) {
                                    arrayList4.add(Long.valueOf(n));
                                } else if (n < j5) {
                                    arrayList5.add(Long.valueOf(-n));
                                }
                            }
                            j4 = j5;
                        }
                        if (!arrayList5.isEmpty()) {
                            qs7Var.R(TextUtils.join(",", arrayList5), arrayList2);
                        }
                        if (!arrayList4.isEmpty()) {
                            qs7Var.m0(arrayList4, arrayList3, false);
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
                    cn.g3(new dg(ckaVar, arrayList, i2, j2, arrayList3, arrayList2));
                    return;
                } finally {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
            case 2:
                zfb zfbVar = (zfb) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                vwc vwcVar = (vwc) obj;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj3;
                if (tL_error != null) {
                    vwcVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                    paymentForm.invoice.recurring = true;
                    cq7.w1(zfbVar.a).p4(paymentForm.users, false);
                    pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject);
                }
                if (pVar == null) {
                    vwcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                    return;
                }
                pVar.d1 = new cka(vwcVar, (byte) 13);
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
                vwc vwcVar2 = (vwc) obj;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj5;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj3;
                if (list.isEmpty()) {
                    rk4.b("StarsController.buy queryProductDetails done: no products");
                    cn.g3(new xd5(vwcVar2, b2));
                    return;
                }
                c59 c59Var = (c59) list.get(0);
                z49 a = c59Var.a();
                if (a == null) {
                    rk4.b("StarsController.buy queryProductDetails done: no details");
                    cn.g3(new xd5(vwcVar2, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                yk0.h().c(c59Var.c, new gy(vwcVar2, (byte) 17));
                yk0.h().h = new xd5(vwcVar2, (byte) 6);
                rk4.b("StarsController.buy launchBillingFlow");
                yk0 h = yk0.h();
                k5 a2 = k5.a(yuc.w0);
                zl2 zl2Var = new zl2((byte) 8, (boolean) r5);
                zl2Var.c0((c59) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(zl2Var.C()));
                return;
            case 4:
                TLObject tLObject2 = (TLObject) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj3;
                cxc cxcVar = (cxc) obj;
                int i5 = ((zfb) obj4).a;
                ((ef) obj5).dismiss();
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    cq7.w1(i5).p4(tL_payments_savedStarGifts.users, false);
                    cq7.w1(i5).i4(tL_payments_savedStarGifts.chats, false);
                    while (r5 < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift2 = tL_payments_savedStarGifts.gifts.get(r5);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift2.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift2.saved_id)) {
                            savedStarGift = savedStarGift2;
                        } else {
                            r5++;
                        }
                    }
                }
                cxcVar.a(savedStarGift);
                return;
            case 5:
                jnb jnbVar = (jnb) obj4;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                TextView textView = (TextView) obj;
                jnbVar.i2 = 0;
                String str3 = jnbVar.h2;
                if (str3 == null || !str3.equals(str2)) {
                    return;
                }
                if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    textView.setText(uo6.M0(2131748877, null));
                    f8c.X(textView, d7c.q6, jnbVar.K0);
                    jnbVar.j2 = true;
                    return;
                } else {
                    textView.setText(uo6.M0(2131748872, null));
                    f8c.X(textView, d7c.j7, jnbVar.K0);
                    jnbVar.j2 = false;
                    return;
                }
            case 6:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList6 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLMethod_messages_getStickers) obj5).emoticon;
                qnb qnbVar = ((pnb) obj4).a;
                if (str4.equals(qnbVar.V)) {
                    qnbVar.S = 0;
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
                            qnbVar.M.put(arrayList6, qnbVar.V);
                            if (size2 == 0) {
                                qnbVar.N.add(arrayList6);
                            }
                            qnbVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ssb ssbVar = (ssb) obj4;
                TLObject tLObject5 = (TLObject) obj2;
                TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = (TLMethod_phone_getGroupCallStreamRtmpUrl) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                ysb ysbVar = ssbVar.d0;
                ((ef) obj5).dismiss();
                if (!(tLObject5 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    if (tL_error3 != null) {
                        yz0 yz0Var = ysbVar.c;
                        int i7 = ysb.W1;
                        new b61(yz0Var, ysbVar.K0).g0(tL_error3, true);
                        return;
                    }
                    return;
                }
                w63[] w63VarArr = new w63[1];
                Context context = ssbVar.getContext();
                int i8 = ysb.W1;
                w63 w63Var = new w63(context, ysbVar.a, tLMethod_phone_getGroupCallStreamRtmpUrl, (TL_phone.groupCallStreamRtmpUrl) tLObject5, ysbVar.E1 ? null : new ut9(ssbVar, w63VarArr, (byte) 23), new ab3());
                w63VarArr[0] = w63Var;
                w63Var.show();
                return;
            case 8:
                xxb xxbVar = (xxb) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        u51 I = b61.b0(T).I(R.raw.gift, uo6.M0(2131746422, null), uo6.M0(2131746421, null));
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
                        qs7.a0(xxbVar.a).p2(userFull, false);
                    }
                    if (tL_error4 == null || (str = tL_error4.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                        yw2.v(null, 2131743328, b61.b0(T), R.raw.error, 36);
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xxbVar.b.getContext());
                    String M0 = uo6.M0(2131746418, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131746419, null);
                    y50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                ((acc) obj4).k((ViewGroup) obj5, (z6c) obj2, (so0) obj3, (hub) obj);
                return;
            case 10:
                ykc ykcVar = (ykc) obj4;
                cq7 cq7Var = (cq7) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                d76 d76Var = (d76) obj3;
                d76 d76Var2 = (d76) obj;
                wx1 wx1Var = ykcVar.s;
                if (!cq7Var.t2(ykcVar.f, tL_forumTopic.id, null)) {
                    d76Var.N(d76Var2);
                    return;
                }
                d76Var.v();
                t48.n(ykcVar.e).G(ykcVar.f, tL_forumTopic.id, false);
                if (b61.a(wx1Var)) {
                    b61.z(wx1Var, 4, 0, ykcVar.h).j();
                    return;
                }
                return;
            case 11:
                yoc yocVar = (yoc) obj4;
                qh7 qh7Var = (qh7) obj5;
                String str5 = (String) obj2;
                u41 u41Var = (u41) obj3;
                qh7Var.k.originalLanguage = str5;
                yocVar.getMessagesStorage().c2(u41Var.a, qh7Var.k);
                yocVar.P.remove(u41Var);
                ((qt2) obj).a(str5);
                return;
            case 12:
                ((WalletEngine2) obj4).lambda$emulateSendNFT$22((AtomicBoolean) obj5, (vwc) obj, (TL_wallet.walletTransaction) obj3, (String) obj2);
                return;
            case 13:
                ((WalletEngine2) obj4).lambda$prepareSend$52((xwc) obj5, (TLMethod_wallet_sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                s79 s79Var = (s79) obj3;
                String str6 = (String) obj2;
                cx0 cx0Var = (cx0) obj;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                boolean z2 = e41.a;
                webView.onPause();
                webView.destroy();
                cn.F2(webView);
                cn.F2(s79Var);
                try {
                    jSONObject = new JSONObject(str6);
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                cx0Var.a(jSONObject);
                return;
        }
    }

    public /* synthetic */ web(jnb jnbVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = jnbVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public /* synthetic */ web(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ web(List list, vwc vwcVar, TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup, TL_stars.TL_starsTopupOption tL_starsTopupOption, Activity activity) {
        this.a = (byte) 3;
        this.b = list;
        this.f = vwcVar;
        this.c = tL_inputStorePaymentStarsTopup;
        this.d = tL_starsTopupOption;
        this.e = activity;
    }

    public /* synthetic */ web(zfb zfbVar, TLRPC.TL_error tL_error, vwc vwcVar, TLObject tLObject, TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars) {
        this.a = (byte) 2;
        this.b = zfbVar;
        this.c = tL_error;
        this.f = vwcVar;
        this.d = tLObject;
        this.e = tL_inputInvoiceStars;
    }

    public /* synthetic */ web(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, vwc vwcVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = vwcVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public /* synthetic */ web(boolean[] zArr, WebView webView, s79 s79Var, String str, cx0 cx0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = s79Var;
        this.d = str;
        this.f = cx0Var;
    }
}
