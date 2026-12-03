// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class we7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ we7(h58 h58Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, i58 i58Var, TLRPC.TL_error tL_error, up4 up4Var) {
        this.a = (byte) 16;
        this.b = h58Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = i58Var;
        this.d = tL_error;
        this.n = up4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        boolean z;
        SecureRandom secureRandom;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        h3a h3aVar = (h3a) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        u87 u87Var = (u87) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = pl.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, pl.X0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom2 = Utilities.b;
            secureRandom2.nextBytes(bArr);
            int i2 = encryptedChat.seq_in;
            if (i2 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == h3aVar.getUserConfig().e()) {
                            encryptedChat.seq_out = 1;
                            i2 = -2;
                            encryptedChat.seq_in = -2;
                        } else {
                            i2 = -1;
                            encryptedChat.seq_in = -1;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    z = true;
                    ve4.g(e, z);
                    return;
                }
            }
            int i3 = message.seq_in;
            byte b = 4;
            boolean z2 = false;
            if (i3 == 0 && message.seq_out == 0) {
                if (i2 <= 0) {
                    i2 += 2;
                }
                tL_decryptedMessageLayer.in_seq_no = i2;
                int i4 = encryptedChat.seq_out;
                tL_decryptedMessageLayer.out_seq_no = i4;
                encryptedChat.seq_out = i4 + 2;
                int i5 = encryptedChat.key_create_date;
                if (i5 == 0) {
                    i5 = h3aVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i5;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if (s < 100) {
                    if (i5 >= h3aVar.getConnectionsManager().getCurrentTime() - 604800) {
                        secureRandom = secureRandom2;
                        pj7 messagesStorage = h3aVar.getMessagesStorage();
                        messagesStorage.a.b(new tv6(messagesStorage, encryptedChat, z2, b));
                        message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                        message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                        pj7 messagesStorage2 = h3aVar.getMessagesStorage();
                        messagesStorage2.a.b(new zm2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                    }
                }
                secureRandom = secureRandom2;
                if (encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    h3aVar.o(encryptedChat);
                }
                pj7 messagesStorage3 = h3aVar.getMessagesStorage();
                messagesStorage3.a.b(new tv6(messagesStorage3, encryptedChat, z2, b));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                pj7 messagesStorage22 = h3aVar.getMessagesStorage();
                messagesStorage22.a.b(new zm2(messagesStorage22, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                secureRandom = secureRandom2;
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (e21.a) {
                ve4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
            }
            int objectSize = tL_decryptedMessageLayer.getObjectSize();
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(objectSize + 4);
            nativeByteBuffer.writeInt32(objectSize);
            tL_decryptedMessageLayer.serializeToStream(nativeByteBuffer);
            int length = nativeByteBuffer.length();
            int nextInt = (length % 16 != 0 ? 16 - (length % 16) : 0) + ((secureRandom.nextInt(3) + 2) << 4);
            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(length + nextInt);
            nativeByteBuffer.position(0);
            nativeByteBuffer2.writeBytes(nativeByteBuffer);
            if (nextInt != 0) {
                byte[] bArr2 = new byte[nextInt];
                secureRandom.nextBytes(bArr2);
                nativeByteBuffer2.writeBytes(bArr2);
            }
            byte[] bArr3 = new byte[16];
            boolean z3 = encryptedChat.admin_id != h3aVar.getUserConfig().e();
            byte[] bArr4 = encryptedChat.auth_key;
            int i6 = z3 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i6, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            up4 Y = up4.Y(2, z3, encryptedChat.auth_key, bArr3);
            Utilities.c(nativeByteBuffer2.buffer, (byte[]) Y.b, (byte[]) Y.c, true, false, 0, nativeByteBuffer2.limit());
            NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(24 + nativeByteBuffer2.length());
            nativeByteBuffer2.position(0);
            nativeByteBuffer3.writeInt64(encryptedChat.key_fingerprint);
            nativeByteBuffer3.writeBytes(bArr3);
            nativeByteBuffer3.writeBytes(nativeByteBuffer2);
            nativeByteBuffer2.reuse();
            nativeByteBuffer3.position(0);
            if (inputEncryptedFile != null) {
                TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile2 = new TLRPC.TL_messages_sendEncryptedFile();
                tL_messages_sendEncryptedFile2.silent = message.silent;
                tL_messages_sendEncryptedFile2.data = nativeByteBuffer3;
                tL_messages_sendEncryptedFile2.random_id = decryptedMessage.random_id;
                TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
                tL_messages_sendEncryptedFile2.peer = tL_inputEncryptedChat;
                tL_inputEncryptedChat.chat_id = encryptedChat.id;
                tL_inputEncryptedChat.access_hash = encryptedChat.access_hash;
                tL_messages_sendEncryptedFile2.file = inputEncryptedFile;
                tL_messages_sendEncryptedFile = tL_messages_sendEncryptedFile2;
            } else if (decryptedMessage instanceof TLRPC.TL_decryptedMessageService) {
                TLRPC.TL_messages_sendEncryptedService tL_messages_sendEncryptedService = new TLRPC.TL_messages_sendEncryptedService();
                tL_messages_sendEncryptedService.data = nativeByteBuffer3;
                tL_messages_sendEncryptedService.random_id = decryptedMessage.random_id;
                TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat2 = new TLRPC.TL_inputEncryptedChat();
                tL_messages_sendEncryptedService.peer = tL_inputEncryptedChat2;
                tL_inputEncryptedChat2.chat_id = encryptedChat.id;
                tL_inputEncryptedChat2.access_hash = encryptedChat.access_hash;
                tL_messages_sendEncryptedFile = tL_messages_sendEncryptedService;
            } else {
                TLRPC.TL_messages_sendEncrypted tL_messages_sendEncrypted = new TLRPC.TL_messages_sendEncrypted();
                tL_messages_sendEncrypted.silent = message.silent;
                tL_messages_sendEncrypted.data = nativeByteBuffer3;
                tL_messages_sendEncrypted.random_id = decryptedMessage.random_id;
                TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat3 = new TLRPC.TL_inputEncryptedChat();
                tL_messages_sendEncrypted.peer = tL_inputEncryptedChat3;
                tL_inputEncryptedChat3.chat_id = encryptedChat.id;
                tL_inputEncryptedChat3.access_hash = encryptedChat.access_hash;
                tL_messages_sendEncryptedFile = tL_messages_sendEncrypted;
            }
            h3aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new go0(h3aVar, decryptedMessage, encryptedChat, message, u87Var, str), 64);
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:239:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0799  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        p pVar;
        p pVar2;
        wdb m;
        char c;
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.a;
        byte b2 = 21;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.n;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.h;
        Object obj6 = this.f;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                ah7 ah7Var = (ah7) obj7;
                Context context = (Context) obj5;
                qd qdVar = (qd) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((jj7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        qdVar.dismiss();
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                    rj.c0(ah7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                ah7 ah7Var2 = (ah7) obj7;
                Activity activity = (Activity) obj5;
                qd qdVar2 = (qd) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ah7Var2.getClass();
                ((gj7) obj6).i(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        qdVar2.dismiss();
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                    rj.c0(ah7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                ro0 ro0Var = (ro0) obj6;
                TLObject tLObject = (TLObject) obj5;
                ah7 ah7Var3 = (ah7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                ro0 ro0Var2 = (ro0) obj;
                if (tL_error3 != null) {
                    ro0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        ah7Var3.k4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.a1 = new o(ro0Var2, ro0Var, b2);
                        LaunchActivity.Q().showAsSheet(pVar, new zg0());
                        break;
                    } else {
                        ro0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                qic qicVar = (qic) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                ah7 ah7Var4 = (ah7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                qic qicVar2 = (qic) obj;
                if (tL_error4 != null) {
                    qicVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        ah7Var4.k4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(qicVar2, qicVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new zg0());
                        break;
                    } else {
                        qicVar.a(null);
                        break;
                    }
                }
            case 4:
                pw0 pw0Var = (pw0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                qd qdVar3 = (qd) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int Z0 = i5 > pl.Z0(false) ? pl.Z0(false) : i5;
                    int Z02 = i6 > pl.Z0(false) ? pl.Z0(false) : i6;
                    File w = wdb.w(ygc.t0, "jpg");
                    tm tmVar = new tm(file, true, 0L, 0, null, null, null, 0L, ygc.t0, true, Z0, Z02, null, 0, true);
                    Bitmap p = tmVar.p();
                    tmVar.u();
                    if (p != null) {
                        try {
                            c = 4;
                        } catch (Exception e3) {
                            e = e3;
                            c = 4;
                        }
                        try {
                        } catch (Exception e4) {
                            e = e4;
                            ve4.g(e, true);
                            w = null;
                            m = wdb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            qdVar3.b(500L);
                            return;
                        }
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e5) {
                            e = e5;
                            ve4.g(e, true);
                            w = null;
                            m = wdb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            qdVar3.b(500L);
                            return;
                        }
                    } else {
                        c = 4;
                    }
                    m = wdb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                    m.k0 = i5;
                    m.l0 = i6;
                    m.z();
                } else {
                    m = wdb.m(file, ((Integer) pl.M0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && ygc.h(pw0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        nkc nkcVar = new nkc();
                        nkcVar.a = (byte) 7;
                        nkcVar.b = (byte) -1;
                        nkcVar.l = -1;
                        fa6 fa6Var = new fa6();
                        nkcVar.a0 = fa6Var;
                        fa6Var.c = str2;
                        if (str3 != null) {
                            fa6Var.a |= 2;
                            fa6Var.b = str3;
                        }
                        m.T0.add(nkcVar);
                    }
                    ohb.D(pw0Var.a0, ygc.t0).U(null, m);
                    qdVar3.b(500L);
                    break;
                } else {
                    qdVar3.b(500L);
                }
                break;
            case 5:
                cw1 cw1Var = (cw1) obj7;
                u87 u87Var = (u87) obj5;
                md2 md2Var = (md2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                wz9 wz9Var = (wz9) obj;
                ((dy5) obj6).y0 = true;
                if (!TextUtils.isEmpty(u87Var.z)) {
                    str4 = md2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(u87Var.v)) {
                    str4 = md2Var.getMessageObject().v.toString();
                }
                pl.G(cw1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                wz9Var.dismiss();
                break;
            case 6:
                cw1 cw1Var2 = (cw1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                rn1 rn1Var = (rn1) obj4;
                String str5 = (String) obj2;
                er1 er1Var = (er1) obj;
                boolean z = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    rn1Var.a(tLObject3, Boolean.valueOf(z));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    er1Var.b = new xm1(cw1Var2, cw1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new uj1((Object) cw1Var2, (Object) er1Var, (Object) rn1Var, z, (byte) 1)), (byte) 9);
                    er1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                u87 u87Var2 = (u87) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                cw1 cw1Var3 = ((mv1) obj7).a;
                ((qd) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    cw1Var3.getMessagesController().k4(groupcall.users, false);
                    cw1Var3.getMessagesController().d4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        cw1Var3.showDialog(new h33(cw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = cw1Var3.getParentActivity();
                        i = ((e) cw1Var3).currentAccount;
                        brc.g(parentActivity, i, tL_inputGroupCallInviteMessage, u87Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        cw1Var3.showDialog(new h33(cw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        c41.b0(cw1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                t85 t85Var = (t85) obj7;
                n65 n65Var = (n65) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                o85 o85Var = (o85) obj2;
                v65 v65Var = (v65) obj;
                t85Var.getClass();
                try {
                    pl.e3(new lo0((Object) t85Var, (Object) o85Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) t85.r(n65Var, tonconnectsession, str6, bArr, o85Var.a, o85Var.b, o85Var.d, null, t85Var.f.getCurrentTime()), (Object) v65Var, (Object) n65Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    pl.e3(new r75(v65Var, t85.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                t85 t85Var2 = (t85) obj7;
                o85 o85Var2 = (o85) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                q85 q85Var = (q85) obj2;
                byte[] bArr2 = q85Var.b;
                v65 v65Var2 = (v65) obj;
                if (t85Var2.c(o85Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = q85Var.c;
                    tonconnectsubmitconnectresult.trace_id = o85Var2.c;
                    t85Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new qc(b4), new p((Object) t85Var2, (Object) q85Var, (Object) v65Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    v65Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                t85 t85Var3 = (t85) obj7;
                n65 n65Var2 = (n65) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                v65 v65Var3 = (v65) obj;
                t85Var3.getClass();
                try {
                    pl.e3(new yc7((Object) t85Var3, str7, (Object) bArr3, (Object) v65Var3, (Object) tonconnectsession3, (Object) t85.t(n65Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 12));
                    break;
                } catch (Exception e7) {
                    v65Var3.a(t85.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                g95 g95Var = (g95) obj5;
                vo7 vo7Var = g95Var.a;
                e95 e95Var = g95Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    c41.c0(str8);
                    g95Var.d = false;
                    if (!g95Var.f) {
                        g95Var.f = true;
                        e95Var.a();
                    }
                    if (!g95Var.e) {
                        vo7Var.dismiss();
                        break;
                    }
                } else {
                    TLRPC.TL_widgetQueryTypeSignData tL_widgetQueryTypeSignData = new TLRPC.TL_widgetQueryTypeSignData();
                    TLRPC.TL_userWallet tL_userWallet = new TLRPC.TL_userWallet();
                    tL_userWallet.address = str9;
                    tL_userWallet.balance = cVar.A();
                    if (bArr5 != null) {
                        tL_userWallet.public_key = bArr4;
                        tL_userWallet.state_init = bArr5;
                    }
                    tL_widgetQueryTypeSignData.wallet = tL_userWallet;
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_widgetQueryTypeSignData.sign_data = tL_dataJSON;
                    tL_dataJSON.data = jSONObject.toString();
                    g95Var.d = false;
                    if (!g95Var.f) {
                        g95Var.f = true;
                        e95Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!g95Var.e) {
                        vo7Var.dismiss();
                        break;
                    }
                }
                break;
            case 12:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj3;
                String str10 = (String) obj6;
                Bundle bundle = (Bundle) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                TL_account.sendConfirmPhoneCode sendconfirmphonecode = (TL_account.sendConfirmPhoneCode) obj;
                String str11 = LaunchActivity.C1;
                ((qd) obj4).dismiss();
                if (tL_error7 == null) {
                    tl6 tl6Var = new tl6();
                    tl6Var.H = str10;
                    tl6Var.I = bundle;
                    tl6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    tl6Var.G = (byte) 1;
                    launchActivity.t0(tl6Var);
                    break;
                } else {
                    rj.c0(launchActivity.P, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                bl6 bl6Var = (bl6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                aa5 aa5Var = (aa5) obj;
                if (((fj0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            bl6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new go0((Object) bl6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) aa5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                aa5Var.run();
                break;
            case 14:
                sl6 sl6Var = (sl6) obj7;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                TLObject tLObject7 = (TLObject) obj6;
                Bundle bundle2 = (Bundle) obj5;
                String str13 = (String) obj4;
                oo3 oo3Var = (oo3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                tl6 tl6Var2 = sl6Var.h0;
                sl6Var.N = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) tl6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new qy3(sl6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            tl6.A1(tl6Var2, str13, oo3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131747000, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            tl6.A1(tl6Var2, str13, oo3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131748929, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            tl6Var2.J1(0, true, null, true);
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) tl6Var2).currentAccount;
                            rj.c0(i2, tL_error8, tl6Var2, tLObject8, (String) oo3Var.c);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            tl6Var2.s0 = tL_help_termsOfService;
                        }
                        tl6Var2.J1(5, true, bundle2, false);
                    } else {
                        tl6Var2.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    tl6Var2.q1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!tl6Var2.r0) {
                    tl6Var2.y1(false, true);
                    break;
                }
                break;
            case 15:
                iw6 iw6Var = (iw6) obj7;
                iw6Var.getMessagesController().k4((ArrayList) obj6, true);
                iw6Var.getMessagesController().d4((ArrayList) obj5, true);
                iw6Var.o1 = false;
                iw6Var.n1 = true;
                iw6Var.j1 = (ArrayList) obj4;
                iw6Var.k1 = (ArrayList) obj3;
                iw6Var.l1 = (ArrayList) obj2;
                iw6Var.m1 = (ArrayList) obj;
                iw6Var.o();
                iw6Var.getNotificationCenter().k(82, new Object[0]);
                iw6Var.getNotificationCenter().k(83, new Object[0]);
                iw6Var.getNotificationCenter().k(84, new Object[0]);
                iw6Var.getNotificationCenter().k(85, new Object[0]);
                if (Math.abs(iw6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z2 = e21.a;
                    break;
                } else {
                    iw6Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                i58 i58Var = (i58) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                up4 up4Var = (up4) obj;
                b68 b68Var = ((h58) obj7).p.d;
                if (tLObject9 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str15);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    b68 b68Var2 = new b68(6, b68Var.E, b68Var.K, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) b68Var).currentAccount;
                    ((e) b68Var2).currentAccount = i4;
                    b68Var2.U0 = sentemailcode.length;
                    b68Var2.f1 = b68Var.f1;
                    b68Var2.d1 = b68Var.d1;
                    b68Var2.C1 = i58Var;
                    b68Var.presentFragment(b68Var2, true);
                    break;
                } else {
                    b68Var.P1(qf6.M0(2131747289, null), tL_error9.text);
                    if (up4Var != null) {
                        up4Var.b0(tL_error9.text, str15);
                        break;
                    }
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((c3b) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new g1b((boolean[]) obj3, (jic) obj2, (qic) obj));
                break;
            case 19:
                c3b c3bVar = (c3b) obj7;
                List list2 = (List) obj6;
                sy4 sy4Var = (sy4) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                fj0 fj0Var = (fj0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    pl.e3(new q1b(sy4Var, b4));
                    break;
                } else {
                    gu8 gu8Var = (gu8) list2.get(0);
                    cu8 a = gu8Var.a();
                    if (a == null) {
                        pl.e3(new q1b(sy4Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(c3bVar.a).sendRequest(tL_payments_canPurchaseStore2, new ko0(gu8Var, fj0Var, (jic) sy4Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 4));
                        break;
                    }
                }
            case 20:
                c3b c3bVar2 = (c3b) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                u87 u87Var3 = (u87) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                qic qicVar3 = (qic) obj2;
                c41 c41Var = (c41) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    c3bVar2.Y(u87Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, qicVar3);
                    break;
                } else {
                    qicVar3.a(Boolean.FALSE);
                    c41Var.Q(R.raw.error, 36, qf6.a0(null, null, 2131743517, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                w5b w5bVar = (w5b) obj7;
                jd6[] jd6VarArr = (jd6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                ha9 ha9Var = (ha9) obj2;
                ea9 ea9Var = (ea9) obj;
                if (w5bVar.j1) {
                    jd6 jd6Var = jd6VarArr[0];
                    if (jd6Var == null) {
                        jd6Var = w5bVar.F1.c(w5bVar.G1);
                        jd6VarArr[0] = jd6Var;
                    }
                    if (jd6Var != null) {
                        jd6Var.setDrawStar(false);
                        jd6Var.getLocationInWindow(iArr2);
                        TextView textView = jd6Var.F;
                        no2[] no2VarArr = jd6Var.H;
                        if (no2VarArr[0] != null && textView.getLayout() != null) {
                            float x = textView.getX() + textView.getPaddingLeft() + no2VarArr[0].r;
                            float y = textView.getY() + textView.getPaddingTop() + no2VarArr[0].s;
                            rectF.set(x, y, r1.c.getBounds().width() + x, no2VarArr[0].c.getBounds().height() + y);
                        }
                        rectF.offset(iArr2[0], iArr2[1]);
                        break;
                    }
                } else {
                    view.getLocationInWindow(iArr2);
                    rectF.set(pl.M(4.0f) + iArr2[0] + ha9Var.b + ea9Var.w, ((ea9Var.A - pl.M(22.0f)) / 2.0f) + iArr2[1] + ha9Var.c + ea9Var.x, pl.M(26.0f) + iArr2[0] + ha9Var.b + ea9Var.w, ((pl.M(22.0f) + ea9Var.A) / 2.0f) + iArr2[1] + ha9Var.c + ea9Var.x);
                    break;
                }
                break;
            default:
                zac zacVar = (zac) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                zacVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = p9c.G0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                zacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                zacVar.K.remove((xac) obj2);
                ((wt) obj).run();
                break;
        }
    }

    public /* synthetic */ we7(as7 as7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = as7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ we7(mv1 mv1Var, qd qdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, u87 u87Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = mv1Var;
        this.c = qdVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = u87Var;
        this.d = tL_error;
    }

    public /* synthetic */ we7(c3b c3bVar, TLObject tLObject, u87 u87Var, TLRPC.InputInvoice inputInvoice, qic qicVar, c41 c41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = c3bVar;
        this.f = tLObject;
        this.h = u87Var;
        this.c = inputInvoice;
        this.e = qicVar;
        this.n = c41Var;
        this.d = tL_error;
    }

    public /* synthetic */ we7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ we7(TLRPC.TL_error tL_error, qic qicVar, TLObject tLObject, ah7 ah7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, qic qicVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = qicVar;
        this.h = tLObject;
        this.b = ah7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = qicVar2;
    }

    public /* synthetic */ we7(LaunchActivity launchActivity, qd qdVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = qdVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
