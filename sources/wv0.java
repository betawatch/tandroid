// default package

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv0 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wv0(b5d b5dVar, c cVar, TLRPC.User user, String str) {
        this.a = (byte) 18;
        this.b = b5dVar;
        this.c = cVar;
        this.e = user;
        this.d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06a4 A[Catch: Exception -> 0x06b9, all -> 0x0727, TRY_LEAVE, TryCatch #3 {all -> 0x0727, blocks: (B:224:0x058d, B:227:0x0591, B:242:0x05dc, B:243:0x05df, B:248:0x05d1, B:251:0x05e9, B:268:0x0641, B:269:0x0644, B:271:0x0655, B:274:0x0659, B:287:0x0690, B:288:0x0693, B:290:0x06a4, B:293:0x06a8, B:300:0x06b2), top: B:223:0x058d }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0757 A[Catch: all -> 0x0779, TryCatch #18 {all -> 0x0779, blocks: (B:341:0x0749, B:344:0x075b, B:358:0x0757), top: B:340:0x0749 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0787  */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        byte[] bArr;
        String str2;
        byte[] bArr2;
        byte[][] bArr3;
        byte[] c;
        char c2;
        char c3;
        SerializedData serializedData;
        byte[] bArr4;
        Long l;
        Long l2;
        Long l3;
        int i;
        byte[] byteArray;
        byte[][] bArr5;
        String str3;
        String str4;
        AlertDialog$Builder alertDialog$Builder;
        ab7 ab7Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                zw0 zw0Var = (zw0) this.b;
                ww0 ww0Var = (ww0) this.c;
                String str5 = (String) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    yxb yxbVar = zw0Var.e;
                    if (tL_error != null) {
                        new m41(zw0Var, yxbVar).g0(tL_error, false);
                        zw0Var.u(ww0Var, "requested_chat_failed", zw0.x(str5, "req_id"));
                        return;
                    } else {
                        new m41(zw0Var, yxbVar).f0("UNKNOWN_BUTTON", false);
                        zw0Var.u(ww0Var, "requested_chat_failed", zw0.x(str5, "req_id"));
                        return;
                    }
                }
                lj7.s1(zw0Var.N).Z3(updates, false);
                zw0Var.u(ww0Var, "requested_chat_sent", zw0.x(str5, "req_id"));
                long j = zw0Var.V.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                aw0 aw0Var = new aw0(zw0Var, bundle, user, j);
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(aw0Var);
                }
                cw0 cw0Var = zw0Var.c;
                if (cw0Var != null) {
                    cw0Var.b();
                    return;
                }
                return;
            case 1:
                e05 e05Var = (e05) this.b;
                tz tzVar = (tz) this.c;
                b05 b05Var = (b05) this.d;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = (TLRPC.TL_payments_getPaymentForm) this.e;
                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    tzVar.a(Boolean.FALSE, tL_error2.text);
                    b05Var.f = false;
                    return;
                }
                byte b = 0;
                if (!(paymentForm instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    tzVar.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    b05Var.f = false;
                    return;
                } else {
                    TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                    tL_payments_sendStarsForm.form_id = ((TLRPC.TL_payments_paymentFormStarGift) paymentForm).form_id;
                    tL_payments_sendStarsForm.invoice = tL_payments_getPaymentForm.invoice;
                    e05Var.getConnectionsManager().sendRequestTyped(tL_payments_sendStarsForm, new tc(b), new p((Object) e05Var, (Object) b05Var, (Object) tzVar, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                r85 r85Var = (r85) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                if (apiresponse != null) {
                    try {
                        r85Var.b = Long.parseLong(new JSONObject(apiresponse.response.data).getString("balance"));
                        if (cVar.R.get(str6) == r85Var) {
                            cVar.C0(r85Var);
                            cVar.W();
                        }
                    } catch (Exception e) {
                        c.n("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).h0((y85) this.c, true, new wv0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                ux1 ux1Var = (ux1) this.c;
                y85 y85Var = (y85) this.d;
                byte[] bArr6 = (byte[]) this.e;
                Vector vector = (Vector) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (vector == null) {
                    if (tL_error3 == null || (str3 = tL_error3.text) == null) {
                        str3 = "NULL_ERROR";
                    }
                    c.m("enable backup: didnt get backup holders: ".concat(str3));
                    if (tL_error3 != null && (str4 = tL_error3.text) != null) {
                        str = str4;
                    }
                    ux1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.m("enable backup: expected three backup holders");
                    ux1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr7 = new byte[size][];
                try {
                    c = y85Var.c();
                } catch (Exception e2) {
                    e = e2;
                    str2 = "NULL_ERROR";
                    bArr = null;
                } catch (Throwable th) {
                    th = th;
                    bArr = null;
                }
                try {
                    bArr2 = c.e0(c);
                    try {
                        bArr3 = c.u0(bArr2, new SecureRandom());
                        try {
                            try {
                            } catch (Exception e3) {
                                e = e3;
                                str2 = "NULL_ERROR";
                            }
                            try {
                                if (o21.a) {
                                    c2 = 2;
                                    byte[] bArr8 = new byte[rv7.r3];
                                    try {
                                        int length = bArr3.length;
                                        c3 = 1;
                                        int i3 = 0;
                                        while (i3 < length) {
                                            byte[] bArr9 = bArr3[i3];
                                            String str7 = str;
                                            while (i2 < bArr9.length) {
                                                try {
                                                    bArr8[i2] = (byte) (bArr8[i2] ^ bArr9[i2]);
                                                    i2++;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    Arrays.fill(bArr8, (byte) 0);
                                                    throw th;
                                                }
                                            }
                                            i3++;
                                            str = str7;
                                            i2 = 0;
                                        }
                                        c.S("enable backup: diagnostics sharesReconstructPaddedMnemonic=" + Arrays.equals(bArr2, bArr8));
                                        Arrays.fill(bArr8, (byte) 0);
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } else {
                                    c2 = 2;
                                    c3 = 1;
                                }
                                int i4 = 0;
                                while (i4 < size) {
                                    TL_wallet.holderDc holderdc = (TL_wallet.holderDc) vector.objects.get(i4);
                                    SerializedData serializedData2 = new SerializedData();
                                    try {
                                        TL_wallet.mnemonic_decryptedKeyPart mnemonic_decryptedkeypart = new TL_wallet.mnemonic_decryptedKeyPart();
                                        mnemonic_decryptedkeypart.share = bArr3[i4];
                                        mnemonic_decryptedkeypart.serializeToStream(serializedData2);
                                        byteArray = serializedData2.toByteArray();
                                        bArr5 = bArr7;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        serializedData = serializedData2;
                                        bArr4 = null;
                                    }
                                    try {
                                        long key_generate_temporary_private_key = ConferenceCall.key_generate_temporary_private_key();
                                        l2 = Long.valueOf(key_generate_temporary_private_key);
                                        int i5 = i4;
                                        try {
                                            byte[] key_to_public_key = ConferenceCall.key_to_public_key(key_generate_temporary_private_key);
                                            serializedData = serializedData2;
                                            try {
                                                long key_from_public_key = ConferenceCall.key_from_public_key(holderdc.public_key);
                                                l3 = Long.valueOf(key_from_public_key);
                                                try {
                                                    long key_from_ecdh = ConferenceCall.key_from_ecdh(key_generate_temporary_private_key, key_from_public_key);
                                                    Long valueOf = Long.valueOf(key_from_ecdh);
                                                    try {
                                                        byte[] encrypt_message_for_one = ConferenceCall.encrypt_message_for_one(key_from_ecdh, byteArray);
                                                        byte[] bArr10 = new byte[encrypt_message_for_one.length + 32];
                                                        System.arraycopy(key_to_public_key, 0, bArr10, 0, 32);
                                                        System.arraycopy(encrypt_message_for_one, 0, bArr10, 32, encrypt_message_for_one.length);
                                                        bArr5[i5] = bArr10;
                                                        if (byteArray != null) {
                                                            Arrays.fill(byteArray, (byte) 0);
                                                        }
                                                        serializedData.cleanup();
                                                        Long[] lArr = new Long[3];
                                                        lArr[0] = valueOf;
                                                        lArr[c3] = l3;
                                                        lArr[c2] = l2;
                                                        int i6 = 0;
                                                        for (int i7 = 3; i6 < i7; i7 = 3) {
                                                            Long l4 = lArr[i6];
                                                            if (l4 != null) {
                                                                try {
                                                                    ConferenceCall.key_destroy(l4.longValue());
                                                                } catch (Exception unused) {
                                                                }
                                                            }
                                                            i6++;
                                                        }
                                                        i4 = i5 + 1;
                                                        bArr7 = bArr5;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        bArr4 = byteArray;
                                                        l = valueOf;
                                                        if (bArr4 != null) {
                                                            Arrays.fill(bArr4, (byte) 0);
                                                        }
                                                        serializedData.cleanup();
                                                        Long[] lArr2 = new Long[3];
                                                        lArr2[0] = l;
                                                        lArr2[c3] = l3;
                                                        lArr2[c2] = l2;
                                                        for (i = 0; i < 3; i++) {
                                                            Long l5 = lArr2[i];
                                                            if (l5 != null) {
                                                                try {
                                                                    ConferenceCall.key_destroy(l5.longValue());
                                                                } catch (Exception unused2) {
                                                                }
                                                            }
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    bArr4 = byteArray;
                                                    l = null;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                bArr4 = byteArray;
                                                l = null;
                                                l3 = null;
                                                if (bArr4 != null) {
                                                }
                                                serializedData.cleanup();
                                                Long[] lArr22 = new Long[3];
                                                lArr22[0] = l;
                                                lArr22[c3] = l3;
                                                lArr22[c2] = l2;
                                                while (i < 3) {
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            serializedData = serializedData2;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        serializedData = serializedData2;
                                        bArr4 = byteArray;
                                        l = null;
                                        l2 = null;
                                        l3 = null;
                                        if (bArr4 != null) {
                                        }
                                        serializedData.cleanup();
                                        Long[] lArr222 = new Long[3];
                                        lArr222[0] = l;
                                        lArr222[c3] = l3;
                                        lArr222[c2] = l2;
                                        while (i < 3) {
                                        }
                                        throw th;
                                    }
                                }
                                byte[][] bArr11 = bArr7;
                                byte b2 = 0;
                                Arrays.fill(c, (byte) 0);
                                Arrays.fill(bArr2, (byte) 0);
                                int length2 = bArr3.length;
                                int i8 = 0;
                                while (i8 < length2) {
                                    Arrays.fill(bArr3[i8], b2);
                                    i8++;
                                    b2 = 0;
                                }
                                for (int i9 = 0; i9 < size; i9++) {
                                    if (bArr11[i9] == null) {
                                        c.m("part " + i9 + " is null");
                                        ux1Var.a("PART_" + i9 + "_NULL");
                                        return;
                                    }
                                }
                                TL_wallet.enableBackup enablebackup = new TL_wallet.enableBackup();
                                enablebackup.parts = new ArrayList<>(Arrays.asList(bArr11));
                                enablebackup.new_public_key = bArr6;
                                cVar2.h0(y85Var, false, new p((Object) cVar2, (Object) ux1Var, (Object) enablebackup, (byte) 17));
                                return;
                            } catch (Exception e4) {
                                e = e4;
                                bArr = c;
                                try {
                                    c.n("enable backup", e);
                                    ux1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                                    byte b3 = 0;
                                    if (bArr != null) {
                                        Arrays.fill(bArr, (byte) 0);
                                    }
                                    if (bArr2 != null) {
                                        Arrays.fill(bArr2, (byte) 0);
                                    }
                                    if (bArr3 != null) {
                                        int length3 = bArr3.length;
                                        int i10 = 0;
                                        while (i10 < length3) {
                                            Arrays.fill(bArr3[i10], b3);
                                            i10++;
                                            b3 = 0;
                                        }
                                        return;
                                    }
                                    return;
                                } catch (Throwable th10) {
                                    th = th10;
                                    byte b4 = 0;
                                    if (bArr != null) {
                                    }
                                    if (bArr2 != null) {
                                    }
                                    if (bArr3 != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            bArr = c;
                            byte b42 = 0;
                            if (bArr != null) {
                                Arrays.fill(bArr, (byte) 0);
                            }
                            if (bArr2 != null) {
                                Arrays.fill(bArr2, (byte) 0);
                            }
                            if (bArr3 != null) {
                                int length4 = bArr3.length;
                                int i11 = 0;
                                while (i11 < length4) {
                                    Arrays.fill(bArr3[i11], b42);
                                    i11++;
                                    b42 = 0;
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        str2 = "NULL_ERROR";
                        bArr = c;
                        bArr3 = null;
                        c.n("enable backup", e);
                        ux1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                        byte b32 = 0;
                        if (bArr != null) {
                        }
                        if (bArr2 != null) {
                        }
                        if (bArr3 != null) {
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        bArr = c;
                        bArr3 = null;
                        byte b422 = 0;
                        if (bArr != null) {
                        }
                        if (bArr2 != null) {
                        }
                        if (bArr3 != null) {
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    str2 = "NULL_ERROR";
                    bArr = c;
                    bArr2 = null;
                    bArr3 = null;
                    c.n("enable backup", e);
                    ux1Var.a(e.getMessage() == null ? str2 : e.getMessage());
                    byte b322 = 0;
                    if (bArr != null) {
                    }
                    if (bArr2 != null) {
                    }
                    if (bArr3 != null) {
                    }
                } catch (Throwable th13) {
                    th = th13;
                    bArr = c;
                    bArr2 = null;
                    bArr3 = null;
                    byte b4222 = 0;
                    if (bArr != null) {
                    }
                    if (bArr2 != null) {
                    }
                    if (bArr3 != null) {
                    }
                    throw th;
                }
                break;
            case 5:
                xmc xmcVar = (xmc) this.b;
                xmc xmcVar2 = (xmc) this.c;
                byte[] bArr12 = (byte[]) this.d;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    xmcVar.a(str8 != null ? str8 : "NULL_ERROR");
                    xmcVar2.a(null);
                    return;
                }
                TL_wallet.replaceWallet replacewallet = new TL_wallet.replaceWallet();
                TL_wallet.inputWalletImported inputwalletimported = new TL_wallet.inputWalletImported();
                inputwalletimported.public_key = importedWalletProof.publicKey;
                inputwalletimported.anchor_public_key = bArr12;
                TL_wallet.walletOwnershipProof walletownershipproof = new TL_wallet.walletOwnershipProof();
                inputwalletimported.proof = walletownershipproof;
                walletownershipproof.signature = importedWalletProof.signature;
                walletownershipproof.timestamp = importedWalletProof.timestamp;
                replacewallet.wallet = inputwalletimported;
                replacewallet.password = inputCheckPasswordSRP;
                xmcVar2.a(replacewallet);
                return;
            case 6:
                q85 q85Var = (q85) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                String str9 = (String) this.d;
                qmc qmcVar = (qmc) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = nftitem;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(q85Var.h.a).getCurrentTime();
                }
                if (q85Var.a) {
                    return;
                }
                qmcVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                bVar.getClass();
                if (walletuseraddress == null || walletuseraddress.user_id == 0 || lj7.s1(bVar.n.a).X1(Long.valueOf(walletuseraddress.user_id)) == null) {
                    return;
                }
                ArrayList arrayList = bVar.b;
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj3 = arrayList.get(i12);
                    i12++;
                    TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj3;
                    if (TextUtils.equals(wallettransaction2.id, str11) && (wallettransaction2.peer instanceof TL_wallet.walletTransactionPeerAddress)) {
                        TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                        wallettransactionpeeruser.user_id = walletuseraddress.user_id;
                        wallettransactionpeeruser.address = str12;
                        wallettransactionpeeruser.domain = str13;
                        wallettransaction2.peer = wallettransactionpeeruser;
                        i2 = 1;
                    }
                }
                if (i2 != 0) {
                    bVar.l();
                    bVar.j();
                    return;
                }
                return;
            case 8:
                eb5 eb5Var = (eb5) this.b;
                ab5 ab5Var = (ab5) this.c;
                y85 y85Var2 = (y85) this.d;
                l85 l85Var = (l85) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (eb5Var.A(ab5Var) && !eb5Var.i(ab5Var)) {
                            eb5Var.y(ab5Var, y85Var2, new JSONObject().put("internalBoc", str14), -1, null, l85Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        eb5Var.y(ab5Var, y85Var2, null, 0, eb5.h("sign message response", e7), l85Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                eb5Var.y(ab5Var, y85Var2, null, 0, str15, l85Var);
                return;
            case 9:
                eb5 eb5Var2 = (eb5) this.b;
                ab5 ab5Var2 = (ab5) this.c;
                y85 y85Var3 = (y85) this.d;
                xmc xmcVar3 = (xmc) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str16 = (String) obj2;
                if (sendtransfer != null && str16 == null && eb5Var2.A(ab5Var2) && !eb5Var2.i(ab5Var2)) {
                    Utilities.e.b(new l25((Object) eb5Var2, (Object) sendtransfer, (Object) ab5Var2, (Object) xmcVar3, (Object) y85Var3, (byte) 3));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                eb5Var2.y(ab5Var2, y85Var3, null, 0, str16, xmcVar3);
                return;
            case 10:
                l85 l85Var2 = (l85) this.b;
                y85 y85Var4 = (y85) this.c;
                ab5 ab5Var3 = (ab5) this.d;
                wa5 wa5Var = (wa5) this.e;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tonconnectchallenge == null || tL_error4 != null) {
                    l85Var2.a(eb5.z(tL_error4, "registerKey"));
                    return;
                } else {
                    Utilities.e.b(new l25((Object) y85Var4, (Object) ab5Var3, (Object) tonconnectchallenge, (Object) l85Var2, (Object) wa5Var, (byte) 2));
                    return;
                }
            case 11:
                py6 py6Var = (py6) this.b;
                ny6 ny6Var = (ny6) this.c;
                oy6 oy6Var = (oy6) this.d;
                xmc xmcVar4 = (xmc) this.e;
                TLRPC.messages_FoundStickers messages_foundstickers = (TLRPC.messages_FoundStickers) obj;
                py6Var.S1.remove(ny6Var);
                if (oy6Var == null) {
                    oy6Var = new oy6();
                }
                ArrayList arrayList2 = oy6Var.a;
                if (messages_foundstickers instanceof TLRPC.TL_messages_foundStickers) {
                    TLRPC.TL_messages_foundStickers tL_messages_foundStickers = (TLRPC.TL_messages_foundStickers) messages_foundstickers;
                    arrayList2.addAll(tL_messages_foundStickers.stickers);
                    oy6Var.b = (tL_messages_foundStickers.flags & 1) != 0 ? Integer.valueOf(tL_messages_foundStickers.next_offset) : null;
                }
                py6Var.T1.put(ny6Var, oy6Var);
                xmcVar4.a(arrayList2);
                return;
            case 12:
                py6 py6Var2 = (py6) this.b;
                String str17 = (String) this.d;
                xmc xmcVar5 = (xmc) this.c;
                TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                py6Var2.J0.remove(str17);
                if (xmcVar5 != null) {
                    xmcVar5.a(tL_messages_stickerSet);
                }
                if (tL_messages_stickerSet != null) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        py6Var2.J.k(stickerSet.id, tL_messages_stickerSet);
                        py6Var2.O.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
                        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) {
                            py6Var2.P = tL_messages_stickerSet;
                            py6Var2.Q = tL_messages_stickerSet;
                        }
                    }
                    py6Var2.Y1(tL_messages_stickerSet);
                    py6Var2.getNotificationCenter().k(67, Long.valueOf(tL_messages_stickerSet.set.id), tL_messages_stickerSet);
                    return;
                }
                return;
            case 13:
                bu7 bu7Var = (bu7) this.b;
                String str18 = (String) this.d;
                fj7 fj7Var = (fj7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        bu7Var.a().m(str18, true);
                    }
                    fj7Var.run();
                    v11.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                de deVar = (de) this.b;
                ba5 ba5Var = (ba5) this.c;
                String str19 = (String) this.d;
                yxb yxbVar2 = (yxb) this.e;
                deVar.dismiss();
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) {
                    ba5Var.run();
                    return;
                }
                vy0 vy0Var = az7.a;
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    az7.a = null;
                }
                az7.a().I(R.raw.error, hi6.M0(2131753115, null), TextUtils.isEmpty(str19) ? hi6.M0(2131753116, null) : bm.O2(cyb.u0(cyb.pj, yxbVar2), hi6.a0(null, null, 2131753117, str19))).j();
                return;
            case 15:
                s4b s4bVar = (s4b) this.b;
                qmc qmcVar2 = (qmc) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (tL_error5 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(tL_error5.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new s83(), s4bVar.getContext());
                            alertDialog$Builder.a.S = hi6.M0(2131749689, null);
                            alertDialog$Builder.a.U = bm.V2(hi6.M0(2131749691, null));
                        } else {
                            String str20 = tL_error5.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                s4bVar.j().g0(tL_error5, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(tL_error5.text.substring(25)) + ConnectionsManager.getInstance(s4bVar.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new s83(), s4bVar.getContext());
                                alertDialog$Builder.a.S = hi6.M0(2131749689, null);
                                alertDialog$Builder.a.U = bm.V2(hi6.a0(null, null, 2131749690, hi6.x(parseLong, true)));
                            }
                        }
                        o40.v(null, 2131747473, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList y0 = lj7.y0(updates2, TL_update.TL_updateNewMessage.class);
                int size3 = y0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = y0.get(i13);
                        i13++;
                        TLRPC.Message message = ((TL_update.TL_updateNewMessage) obj4).message;
                        if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                            ab7Var = new ab7(s4bVar.a, message, false, false);
                        }
                    } else {
                        ab7Var = null;
                    }
                }
                lj7.s1(s4bVar.a).Z3(updates2, false);
                if (ab7Var != null) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) ab7Var.k.action).gift;
                    qmcVar2.a(starGift, new a2b((Object) s4bVar, (Object) ab7Var, (Object) arrayList3, (Object) starGift, (byte) 0));
                    return;
                }
                qmcVar2.a(null, null);
                d7b.v(s4bVar.a, false).L();
                u6b D = d7b.v(s4bVar.a, false).D(dlc.h(s4bVar.a).e(), false);
                if (D != null) {
                    D.m(arrayList3, null);
                    return;
                }
                return;
            case 16:
                s4b s4bVar2 = (s4b) this.b;
                u11 u11Var = (u11) this.c;
                t25 t25Var = (t25) this.d;
                y1b y1bVar = (y1b) this.e;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    y1bVar.a(stargiftdepositpayload);
                    return;
                } else {
                    u11Var.b();
                    (t25Var != null ? new m41(t25Var.c, s4bVar2.H0) : s4bVar2.j()).g0(tL_error6, false);
                    return;
                }
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                xr7[] xr7VarArr = (xr7[]) this.c;
                yxb yxbVar3 = (yxb) this.d;
                kza kzaVar = (kza) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new m41(xr7VarArr[0].E, yxbVar3).f0(str22, false);
                    return;
                }
                kzaVar.setPadding(bm.M(19.0f), bm.M(9.0f), bm.M(15.0f), bm.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                vwb vwbVar = new vwb();
                vwbVar.a |= 256;
                spannableString.setSpan(new wwb(vwbVar, 0), 0, spannableString.length(), 33);
                kzaVar.setText(spannableString);
                kzaVar.setTextIsSelectable(true);
                kzaVar.setOnClickListener(null);
                kzaVar.setStateListAnimator(null);
                if (kzaVar.d || kzaVar.f) {
                    return;
                }
                kzaVar.e = true;
                if (kzaVar.getLayout() == null || kzaVar.isLayoutRequested()) {
                    return;
                }
                kzaVar.c((kzaVar.getWidth() / 2.0f) - kzaVar.getPaddingLeft(), ((kzaVar.getHeight() / 2.0f) - kzaVar.getPaddingTop()) + kzaVar.getScrollY());
                return;
            default:
                ((b5d) this.b).i0((c) this.c, (TLRPC.User) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
        }
    }

    public /* synthetic */ wv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ wv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
