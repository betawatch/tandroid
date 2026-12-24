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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ y7b(WalletEngine2 walletEngine2, xpc xpcVar, TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = xpcVar;
        this.e = tLMethod_wallet_sendTransfer;
        this.d = str;
        this.f = str2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:164|165|(1:174)(5:167|168|(1:170)|171|172)|173)|161|162) */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0457, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0458, code lost:
    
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
                ((a9b) obj4).Z((String) obj2, (TLRPC.ChatInvite) obj3, new p85((vpc) obj, (byte) 1));
                return;
            case 1:
                en7 en7Var = (en7) obj4;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj3;
                eea eeaVar = (eea) obj;
                try {
                    try {
                        sQLiteCursor = en7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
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
                                zf4.g(e, z);
                                j2 = j;
                                i2 = i;
                                bm.g3(new bf(eeaVar, arrayList, i2, j2, arrayList3, arrayList2));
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
                                long n = qi3.n(peer);
                                if (n > j5) {
                                    arrayList4.add(Long.valueOf(n));
                                } else if (n < j5) {
                                    arrayList5.add(Long.valueOf(-n));
                                }
                            }
                            j4 = j5;
                        }
                        if (!arrayList5.isEmpty()) {
                            en7Var.R(TextUtils.join(",", arrayList5), arrayList2);
                        }
                        if (!arrayList4.isEmpty()) {
                            en7Var.m0(arrayList4, arrayList3, false);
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
                    bm.g3(new bf(eeaVar, arrayList, i2, j2, arrayList3, arrayList2));
                    return;
                } finally {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
            case 2:
                a9b a9bVar = (a9b) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                vpc vpcVar = (vpc) obj;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj3;
                if (tL_error != null) {
                    vpcVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                    paymentForm.invoice.recurring = true;
                    pk7.u1(a9bVar.a).m4(paymentForm.users, false);
                    pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject);
                }
                if (pVar == null) {
                    vpcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                    return;
                }
                pVar.a1 = new eea(vpcVar, (byte) 12);
                e R = LaunchActivity.R();
                if (R != null) {
                    if (!bm.w1(R)) {
                        R.presentFragment(pVar);
                        return;
                    }
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    R.showAsSheet(pVar, kh0Var);
                    return;
                }
                return;
            case 3:
                List list = (List) obj4;
                vpc vpcVar2 = (vpc) obj;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj5;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj3;
                if (list.isEmpty()) {
                    zf4.b("StarsController.buy queryProductDetails done: no products");
                    bm.g3(new m85(vpcVar2, b2));
                    return;
                }
                jz8 jz8Var = (jz8) list.get(0);
                gz8 a = jz8Var.a();
                if (a == null) {
                    zf4.b("StarsController.buy queryProductDetails done: no details");
                    bm.g3(new m85(vpcVar2, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                mj0.h().c(jz8Var.c, new dx(vpcVar2, (byte) 17));
                mj0.h().h = new m85(vpcVar2, (byte) 6);
                zf4.b("StarsController.buy launchBillingFlow");
                mj0 h = mj0.h();
                k5 a2 = k5.a(znc.t0);
                a57 a57Var = new a57((byte) 7, (boolean) r5);
                a57Var.Y((jz8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(a57Var.c()));
                return;
            case 4:
                TLObject tLObject2 = (TLObject) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj3;
                cqc cqcVar = (cqc) obj;
                int i5 = ((a9b) obj4).a;
                ((de) obj5).dismiss();
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    pk7.u1(i5).m4(tL_payments_savedStarGifts.users, false);
                    pk7.u1(i5).f4(tL_payments_savedStarGifts.chats, false);
                    while (r5 < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift2 = tL_payments_savedStarGifts.gifts.get(r5);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift2.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift2.saved_id)) {
                            savedStarGift = savedStarGift2;
                        } else {
                            r5++;
                        }
                    }
                }
                cqcVar.a(savedStarGift);
                return;
            case 5:
                ngb ngbVar = (ngb) obj4;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                TextView textView = (TextView) obj;
                ngbVar.f2 = 0;
                String str3 = ngbVar.e2;
                if (str3 == null || !str3.equals(str2)) {
                    return;
                }
                if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    textView.setText(wi6.M0(2131748907, null));
                    r1c.X(textView, p0c.q6, ngbVar.H0);
                    ngbVar.g2 = true;
                    return;
                } else {
                    textView.setText(wi6.M0(2131748902, null));
                    r1c.X(textView, p0c.j7, ngbVar.H0);
                    ngbVar.g2 = false;
                    return;
                }
            case 6:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList6 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLMethod_messages_getStickers) obj5).emoticon;
                ugb ugbVar = ((tgb) obj4).a;
                if (str4.equals(ugbVar.S)) {
                    ugbVar.P = 0;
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
                            ugbVar.J.put(arrayList6, ugbVar.S);
                            if (size2 == 0) {
                                ugbVar.K.add(arrayList6);
                            }
                            ugbVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                vlb vlbVar = (vlb) obj4;
                TLObject tLObject5 = (TLObject) obj2;
                TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = (TLMethod_phone_getGroupCallStreamRtmpUrl) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                bmb bmbVar = vlbVar.a0;
                ((de) obj5).dismiss();
                if (!(tLObject5 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    if (tL_error3 != null) {
                        iy0 iy0Var = bmbVar.c;
                        int i7 = bmb.T1;
                        new j41(iy0Var, bmbVar.H0).g0(tL_error3, true);
                        return;
                    }
                    return;
                }
                n43[] n43VarArr = new n43[1];
                Context context = vlbVar.getContext();
                int i8 = bmb.T1;
                n43 n43Var = new n43(context, bmbVar.a, tLMethod_phone_getGroupCallStreamRtmpUrl, (TL_phone.groupCallStreamRtmpUrl) tLObject5, bmbVar.B1 ? null : new co9(vlbVar, n43VarArr, (byte) 23), new n83());
                n43VarArr[0] = n43Var;
                n43Var.show();
                return;
            case 8:
                irb irbVar = (irb) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        b41 I = j41.b0(T).I(R.raw.gift, wi6.M0(2131746450, null), wi6.M0(2131746449, null));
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
                        en7.a0(irbVar.a).p2(userFull, false);
                    }
                    if (tL_error4 == null || (str = tL_error4.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                        xu2.u(null, 2131743356, j41.b0(T), R.raw.error, 36);
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(irbVar.b.getContext());
                    String M0 = wi6.M0(2131746446, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131746447, null);
                    o40.v(null, 2131747424, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                ((m5c) obj4).k((ViewGroup) obj5, (k0c) obj2, (an0) obj3, (knb) obj);
                return;
            case 10:
                kec kecVar = (kec) obj4;
                pk7 pk7Var = (pk7) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                g16 g16Var = (g16) obj3;
                g16 g16Var2 = (g16) obj;
                zv1 zv1Var = kecVar.s;
                if (!pk7Var.r2(kecVar.f, tL_forumTopic.id, null)) {
                    g16Var.N(g16Var2);
                    return;
                }
                g16Var.v();
                vy7.n(kecVar.e).G(kecVar.f, tL_forumTopic.id, false);
                if (j41.a(zv1Var)) {
                    j41.z(zv1Var, 4, 0, kecVar.h).j();
                    return;
                }
                return;
            case 11:
                bic bicVar = (bic) obj4;
                fc7 fc7Var = (fc7) obj5;
                String str5 = (String) obj2;
                b31 b31Var = (b31) obj3;
                fc7Var.k.originalLanguage = str5;
                bicVar.getMessagesStorage().c2(b31Var.a, fc7Var.k);
                bicVar.M.remove(b31Var);
                ((ir2) obj).a(str5);
                return;
            case 12:
                ((WalletEngine2) obj4).lambda$emulateSendNFT$22((AtomicBoolean) obj5, (vpc) obj, (TL_wallet.walletTransaction) obj3, (String) obj2);
                return;
            case 13:
                ((WalletEngine2) obj4).lambda$prepareSend$52((xpc) obj5, (TLMethod_wallet_sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                y19 y19Var = (y19) obj3;
                String str6 = (String) obj2;
                mv0 mv0Var = (mv0) obj;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                boolean z2 = l21.a;
                webView.onPause();
                webView.destroy();
                bm.F2(webView);
                bm.F2(y19Var);
                try {
                    jSONObject = new JSONObject(str6);
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                mv0Var.a(jSONObject);
                return;
        }
    }

    public /* synthetic */ y7b(ngb ngbVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = ngbVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public /* synthetic */ y7b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ y7b(List list, vpc vpcVar, TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup, TL_stars.TL_starsTopupOption tL_starsTopupOption, Activity activity) {
        this.a = (byte) 3;
        this.b = list;
        this.f = vpcVar;
        this.c = tL_inputStorePaymentStarsTopup;
        this.d = tL_starsTopupOption;
        this.e = activity;
    }

    public /* synthetic */ y7b(a9b a9bVar, TLRPC.TL_error tL_error, vpc vpcVar, TLObject tLObject, TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars) {
        this.a = (byte) 2;
        this.b = a9bVar;
        this.c = tL_error;
        this.f = vpcVar;
        this.d = tLObject;
        this.e = tL_inputInvoiceStars;
    }

    public /* synthetic */ y7b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, vpc vpcVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = vpcVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public /* synthetic */ y7b(boolean[] zArr, WebView webView, y19 y19Var, String str, mv0 mv0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = y19Var;
        this.d = str;
        this.f = mv0Var;
    }
}
