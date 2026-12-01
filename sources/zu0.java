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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu0 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zu0(vzc vzcVar, c cVar, TLRPC.User user, String str) {
        this.a = (byte) 18;
        this.b = vzcVar;
        this.c = cVar;
        this.e = user;
        this.d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06a5 A[Catch: Exception -> 0x06ba, all -> 0x0728, TRY_LEAVE, TryCatch #4 {all -> 0x0728, blocks: (B:224:0x058e, B:227:0x0592, B:242:0x05dd, B:243:0x05e0, B:248:0x05d2, B:251:0x05ea, B:268:0x0642, B:269:0x0645, B:271:0x0656, B:274:0x065a, B:287:0x0691, B:288:0x0694, B:290:0x06a5, B:293:0x06a9, B:300:0x06b3), top: B:223:0x058e }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0758 A[Catch: all -> 0x077a, TryCatch #18 {all -> 0x077a, blocks: (B:341:0x074a, B:344:0x075c, B:358:0x0758), top: B:340:0x074a }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0788  */
    @Override // lhc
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
        String str3;
        String str4;
        AlertDialog$Builder alertDialog$Builder;
        a87 a87Var;
        str = "NULL_ERROR";
        int i2 = 0;
        switch (this.a) {
            case 0:
                cw0 cw0Var = (cw0) this.b;
                aw0 aw0Var = (aw0) this.c;
                String str5 = (String) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    ysb ysbVar = cw0Var.e;
                    if (tL_error != null) {
                        new p31(cw0Var, ysbVar).g0(tL_error, false);
                        cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str5, "req_id"));
                        return;
                    } else {
                        new p31(cw0Var, ysbVar).f0("UNKNOWN_BUTTON", false);
                        cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str5, "req_id"));
                        return;
                    }
                }
                fg7.s1(cw0Var.N).Y3(updates, false);
                cw0Var.u(aw0Var, "requested_chat_sent", cw0.x(str5, "req_id"));
                long j = cw0Var.V.id;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                dv0 dv0Var = new dv0(cw0Var, bundle, user, j);
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(dv0Var);
                }
                gv0 gv0Var = cw0Var.c;
                if (gv0Var != null) {
                    gv0Var.b();
                    return;
                }
                return;
            case 1:
                dy4 dy4Var = (dy4) this.b;
                vy vyVar = (vy) this.c;
                ay4 ay4Var = (ay4) this.d;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = (TLRPC.TL_payments_getPaymentForm) this.e;
                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    vyVar.a(Boolean.FALSE, tL_error2.text);
                    ay4Var.f = false;
                    return;
                }
                byte b = 0;
                if (!(paymentForm instanceof TLRPC.TL_payments_paymentFormStarGift)) {
                    vyVar.a(Boolean.FALSE, "NO_PAYMENT_FORM");
                    ay4Var.f = false;
                    return;
                } else {
                    TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                    tL_payments_sendStarsForm.form_id = ((TLRPC.TL_payments_paymentFormStarGift) paymentForm).form_id;
                    tL_payments_sendStarsForm.invoice = tL_payments_getPaymentForm.invoice;
                    dy4Var.getConnectionsManager().sendRequestTyped(tL_payments_sendStarsForm, new hc(b), new p((Object) dy4Var, (Object) ay4Var, (Object) vyVar, (byte) 10));
                    return;
                }
            case 2:
                c cVar = (c) this.b;
                l55 l55Var = (l55) this.c;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.e;
                TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                if (apiresponse != null) {
                    try {
                        l55Var.b = Long.parseLong(new JSONObject(apiresponse.response.data).getString("balance"));
                        if (cVar.Q.get(str6) == l55Var) {
                            cVar.B0(l55Var);
                            cVar.W();
                        }
                    } catch (Exception e) {
                        c.n("failed to get balance of " + str6, e);
                    }
                }
                runnable.run();
                return;
            case 3:
                ((c) this.b).h0((s55) this.c, true, new zu0(this.d, obj2, this.e, obj, (byte) 5));
                return;
            case 4:
                c cVar2 = (c) this.b;
                gy1 gy1Var = (gy1) this.c;
                s55 s55Var = (s55) this.d;
                byte[] bArr5 = (byte[]) this.e;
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
                    gy1Var.a(str);
                    return;
                }
                int size = vector.objects.size();
                if (size != 3) {
                    c.m("enable backup: expected three backup holders");
                    gy1Var.a("INVALID_BACKUP_HOLDERS_COUNT");
                    return;
                }
                byte[][] bArr6 = new byte[size][];
                try {
                    c = s55Var.c();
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
                        bArr3 = c.t0(bArr2, new SecureRandom());
                        try {
                            try {
                            } catch (Exception e3) {
                                e = e3;
                                str2 = "NULL_ERROR";
                            }
                            try {
                                if (r11.a) {
                                    c2 = 2;
                                    byte[] bArr7 = new byte[nr7.r3];
                                    try {
                                        int length = bArr3.length;
                                        c3 = 1;
                                        int i3 = 0;
                                        while (i3 < length) {
                                            byte[] bArr8 = bArr3[i3];
                                            String str7 = str;
                                            while (i2 < bArr8.length) {
                                                try {
                                                    bArr7[i2] = (byte) (bArr7[i2] ^ bArr8[i2]);
                                                    i2++;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    Arrays.fill(bArr7, (byte) 0);
                                                    throw th;
                                                }
                                            }
                                            i3++;
                                            str = str7;
                                            i2 = 0;
                                        }
                                        c.S("enable backup: diagnostics sharesReconstructPaddedMnemonic=" + Arrays.equals(bArr2, bArr7));
                                        Arrays.fill(bArr7, (byte) 0);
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
                                        byte[] byteArray = serializedData2.toByteArray();
                                        byte[][] bArr9 = bArr6;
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
                                                            bArr9[i5] = bArr10;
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
                                                            bArr6 = bArr9;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            bArr4 = byteArray;
                                                            l = valueOf;
                                                            if (bArr4 != null) {
                                                            }
                                                            serializedData.cleanup();
                                                            Long[] lArr2 = new Long[3];
                                                            lArr2[0] = l;
                                                            lArr2[c3] = l3;
                                                            lArr2[c2] = l2;
                                                            while (i < 3) {
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        bArr4 = byteArray;
                                                        l = null;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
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
                                            } catch (Throwable th7) {
                                                th = th7;
                                                serializedData = serializedData2;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            serializedData = serializedData2;
                                            bArr4 = byteArray;
                                            l = null;
                                            l2 = null;
                                            l3 = null;
                                            if (bArr4 != null) {
                                                Arrays.fill(bArr4, (byte) 0);
                                            }
                                            serializedData.cleanup();
                                            Long[] lArr222 = new Long[3];
                                            lArr222[0] = l;
                                            lArr222[c3] = l3;
                                            lArr222[c2] = l2;
                                            for (i = 0; i < 3; i++) {
                                                Long l5 = lArr222[i];
                                                if (l5 != null) {
                                                    try {
                                                        ConferenceCall.key_destroy(l5.longValue());
                                                    } catch (Exception unused2) {
                                                    }
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        serializedData = serializedData2;
                                        bArr4 = null;
                                    }
                                }
                                byte[][] bArr11 = bArr6;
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
                                        gy1Var.a("PART_" + i9 + "_NULL");
                                        return;
                                    }
                                }
                                TL_wallet.enableBackup enablebackup = new TL_wallet.enableBackup();
                                enablebackup.parts = new ArrayList<>(Arrays.asList(bArr11));
                                enablebackup.new_public_key = bArr5;
                                cVar2.h0(s55Var, false, new p((Object) cVar2, (Object) gy1Var, (Object) enablebackup, (byte) 17));
                                return;
                            } catch (Exception e4) {
                                e = e4;
                                bArr = c;
                                try {
                                    c.n("enable backup", e);
                                    gy1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                        gy1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                    gy1Var.a(e.getMessage() == null ? str2 : e.getMessage());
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
                shc shcVar = (shc) this.b;
                shc shcVar2 = (shc) this.c;
                byte[] bArr12 = (byte[]) this.d;
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = (TLRPC.InputCheckPasswordSRP) this.e;
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str8 = (String) obj2;
                if (importedWalletProof == null) {
                    shcVar.a(str8 != null ? str8 : "NULL_ERROR");
                    shcVar2.a(null);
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
                shcVar2.a(replacewallet);
                return;
            case 6:
                k55 k55Var = (k55) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                String str9 = (String) this.d;
                lhc lhcVar = (lhc) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (wallettransaction != null) {
                    wallettransaction.nft = nftitem;
                    wallettransaction.comment = str9;
                    wallettransaction.date = ConnectionsManager.getInstance(k55Var.h.a).getCurrentTime();
                }
                if (k55Var.a) {
                    return;
                }
                lhcVar.a(wallettransaction, str10);
                return;
            case 7:
                b bVar = (b) this.b;
                String str11 = (String) this.d;
                String str12 = (String) this.c;
                String str13 = (String) this.e;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                bVar.getClass();
                if (walletuseraddress == null || walletuseraddress.user_id == 0 || fg7.s1(bVar.n.a).X1(Long.valueOf(walletuseraddress.user_id)) == null) {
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
                y75 y75Var = (y75) this.b;
                u75 u75Var = (u75) this.c;
                s55 s55Var2 = (s55) this.d;
                a65 a65Var = (a65) this.e;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                if (str14 != null) {
                    try {
                        if (y75Var.A(u75Var) && !y75Var.i(u75Var)) {
                            y75Var.y(u75Var, s55Var2, new JSONObject().put("internalBoc", str14), -1, null, a65Var);
                            return;
                        }
                    } catch (JSONException e7) {
                        y75Var.y(u75Var, s55Var2, null, 0, y75.h("sign message response", e7), a65Var);
                        return;
                    }
                }
                if (str15 == null) {
                    str15 = "Request expired or wallet changed";
                }
                y75Var.y(u75Var, s55Var2, null, 0, str15, a65Var);
                return;
            case 9:
                y75 y75Var2 = (y75) this.b;
                u75 u75Var2 = (u75) this.c;
                s55 s55Var3 = (s55) this.d;
                shc shcVar3 = (shc) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str16 = (String) obj2;
                if (sendtransfer != null && str16 == null && y75Var2.A(u75Var2) && !y75Var2.i(u75Var2)) {
                    Utilities.e.c(new iz4((Object) y75Var2, (Object) sendtransfer, (Object) u75Var2, (Object) shcVar3, (Object) s55Var3, (byte) 3));
                    return;
                }
                if (str16 == null) {
                    str16 = "Transfer unavailable or request expired";
                }
                y75Var2.y(u75Var2, s55Var3, null, 0, str16, shcVar3);
                return;
            case 10:
                a65 a65Var2 = (a65) this.b;
                s55 s55Var4 = (s55) this.c;
                u75 u75Var3 = (u75) this.d;
                q75 q75Var = (q75) this.e;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tonconnectchallenge == null || tL_error4 != null) {
                    a65Var2.a(y75.z(tL_error4, "registerKey"));
                    return;
                } else {
                    Utilities.e.c(new iz4((Object) s55Var4, (Object) u75Var3, (Object) tonconnectchallenge, (Object) a65Var2, (Object) q75Var, (byte) 2));
                    return;
                }
            case 11:
                ov6 ov6Var = (ov6) this.b;
                mv6 mv6Var = (mv6) this.c;
                nv6 nv6Var = (nv6) this.d;
                shc shcVar4 = (shc) this.e;
                TLRPC.messages_FoundStickers messages_foundstickers = (TLRPC.messages_FoundStickers) obj;
                ov6Var.S1.remove(mv6Var);
                if (nv6Var == null) {
                    nv6Var = new nv6();
                }
                ArrayList arrayList2 = nv6Var.a;
                if (messages_foundstickers instanceof TLRPC.TL_messages_foundStickers) {
                    TLRPC.TL_messages_foundStickers tL_messages_foundStickers = (TLRPC.TL_messages_foundStickers) messages_foundstickers;
                    arrayList2.addAll(tL_messages_foundStickers.stickers);
                    nv6Var.b = (tL_messages_foundStickers.flags & 1) != 0 ? Integer.valueOf(tL_messages_foundStickers.next_offset) : null;
                }
                ov6Var.T1.put(mv6Var, nv6Var);
                shcVar4.a(arrayList2);
                return;
            case 12:
                ov6 ov6Var2 = (ov6) this.b;
                String str17 = (String) this.d;
                shc shcVar5 = (shc) this.c;
                TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj2;
                ov6Var2.J0.remove(str17);
                if (shcVar5 != null) {
                    shcVar5.a(tL_messages_stickerSet);
                }
                if (tL_messages_stickerSet != null) {
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        ov6Var2.J.k(stickerSet.id, tL_messages_stickerSet);
                        ov6Var2.O.put(tL_messages_stickerSet.set.short_name.toLowerCase(), tL_messages_stickerSet);
                        if (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses) {
                            ov6Var2.P = tL_messages_stickerSet;
                            ov6Var2.Q = tL_messages_stickerSet;
                        }
                    }
                    ov6Var2.Y1(tL_messages_stickerSet);
                    ov6Var2.getNotificationCenter().k(65, Long.valueOf(tL_messages_stickerSet.set.id), tL_messages_stickerSet);
                    return;
                }
                return;
            case 13:
                pq7 pq7Var = (pq7) this.b;
                String str18 = (String) this.d;
                zg7 zg7Var = (zg7) this.c;
                Activity activity = (Activity) this.e;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        pq7Var.a().m(str18, true);
                    }
                    zg7Var.run();
                    y01.o(activity, str18, false, null);
                    return;
                }
                return;
            case 14:
                hd hdVar = (hd) this.b;
                v65 v65Var = (v65) this.c;
                String str19 = (String) this.d;
                ysb ysbVar2 = (ysb) this.e;
                hdVar.dismiss();
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolTrue) {
                    v65Var.run();
                    return;
                }
                yx0 yx0Var = bv7.a;
                if (yx0Var != null) {
                    yx0Var.dismiss();
                    bv7.a = null;
                }
                bv7.a().I(R.raw.error, ve6.M0(2131753113, null), TextUtils.isEmpty(str19) ? ve6.M0(2131753114, null) : gl.M2(ctb.v0(ctb.xj, ysbVar2), ve6.a0(null, null, 2131753115, str19))).j();
                return;
            case 15:
                wza wzaVar = (wza) this.b;
                lhc lhcVar2 = (lhc) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable2 = (Runnable) this.e;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (tL_error5 != null) {
                        if ("STARGIFT_CRAFT_UNAVAILABLE".equalsIgnoreCase(tL_error5.text)) {
                            alertDialog$Builder = new AlertDialog$Builder(0, new d73(), wzaVar.getContext());
                            alertDialog$Builder.a.S = ve6.M0(2131749693, null);
                            alertDialog$Builder.a.U = gl.T2(ve6.M0(2131749695, null));
                        } else {
                            String str20 = tL_error5.text;
                            if (str20 == null || !str20.startsWith("STARGIFT_CRAFT_TOO_EARLY_")) {
                                wzaVar.j().g0(tL_error5, false);
                                runnable2.run();
                                return;
                            } else {
                                long parseLong = Long.parseLong(tL_error5.text.substring(25)) + ConnectionsManager.getInstance(wzaVar.a).getCurrentTime();
                                alertDialog$Builder = new AlertDialog$Builder(0, new d73(), wzaVar.getContext());
                                alertDialog$Builder.a.S = ve6.M0(2131749693, null);
                                alertDialog$Builder.a.U = gl.T2(ve6.a0(null, null, 2131749694, ve6.x(parseLong, true)));
                            }
                        }
                        m00.u(null, 2131747550, alertDialog$Builder, null);
                        runnable2.run();
                        return;
                    }
                    return;
                }
                ArrayList y0 = fg7.y0(updates2, TL_update.TL_updateNewMessage.class);
                int size3 = y0.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        Object obj4 = y0.get(i13);
                        i13++;
                        TLRPC.Message message = ((TL_update.TL_updateNewMessage) obj4).message;
                        if (message != null && (message.action instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                            a87Var = new a87(wzaVar.a, message, false, false);
                        }
                    } else {
                        a87Var = null;
                    }
                }
                fg7.s1(wzaVar.a).Y3(updates2, false);
                if (a87Var != null) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) a87Var.k.action).gift;
                    lhcVar2.a(starGift, new du8((Object) wzaVar, (Object) a87Var, (Object) arrayList3, (Object) starGift, (byte) 29));
                    return;
                }
                lhcVar2.a(null, null);
                i2b.v(wzaVar.a, false).L();
                z1b D = i2b.v(wzaVar.a, false).D(bgc.h(wzaVar.a).e(), false);
                if (D != null) {
                    D.l(arrayList3, null);
                    return;
                }
                return;
            case 16:
                wza wzaVar2 = (wza) this.b;
                x01 x01Var = (x01) this.c;
                qz4 qz4Var = (qz4) this.d;
                exa exaVar = (exa) this.e;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    exaVar.a(stargiftdepositpayload);
                    return;
                } else {
                    x01Var.b();
                    (qz4Var != null ? new p31(qz4Var.c, wzaVar2.H0) : wzaVar2.j()).g0(tL_error6, false);
                    return;
                }
            case 17:
                boolean[] zArr = (boolean[]) this.b;
                wo7[] wo7VarArr = (wo7[]) this.c;
                ysb ysbVar3 = (ysb) this.d;
                rua ruaVar = (rua) this.e;
                String str21 = (String) obj;
                String str22 = (String) obj2;
                zArr[0] = false;
                if (str22 != null) {
                    new p31(wo7VarArr[0].E, ysbVar3).f0(str22, false);
                    return;
                }
                ruaVar.setPadding(gl.M(19.0f), gl.M(9.0f), gl.M(15.0f), gl.M(8.0f));
                SpannableString spannableString = new SpannableString(str21);
                urb urbVar = new urb();
                urbVar.a |= 256;
                spannableString.setSpan(new vrb(urbVar, 0), 0, spannableString.length(), 33);
                ruaVar.setText(spannableString);
                ruaVar.setTextIsSelectable(true);
                ruaVar.setOnClickListener(null);
                ruaVar.setStateListAnimator(null);
                if (ruaVar.d || ruaVar.f) {
                    return;
                }
                ruaVar.e = true;
                if (ruaVar.getLayout() == null || ruaVar.isLayoutRequested()) {
                    return;
                }
                ruaVar.c((ruaVar.getWidth() / 2.0f) - ruaVar.getPaddingLeft(), ((ruaVar.getHeight() / 2.0f) - ruaVar.getPaddingTop()) + ruaVar.getScrollY());
                return;
            default:
                ((vzc) this.b).g0((c) this.c, (TLRPC.User) this.e, (String) this.d, (TL_wallet.walletTransaction) obj, (String) obj2);
                return;
        }
    }

    public /* synthetic */ zu0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ zu0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
        this.e = obj3;
    }
}
