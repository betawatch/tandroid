// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.provider.CalendarContract;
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
import java.util.Calendar;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ vc7(q28 q28Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, r28 r28Var, TLRPC.TL_error tL_error, do4 do4Var) {
        this.a = (byte) 16;
        this.b = q28Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = r28Var;
        this.d = tL_error;
        this.n = do4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        boolean z;
        SecureRandom secureRandom;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        p0a p0aVar = (p0a) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        s67 s67Var = (s67) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = hm.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, hm.W0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom2 = Utilities.b;
            secureRandom2.nextBytes(bArr);
            int i2 = encryptedChat.seq_in;
            if (i2 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == p0aVar.getUserConfig().e()) {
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
                    fd4.g(e, z);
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
                    i5 = p0aVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i5;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if (s < 100) {
                    if (i5 >= p0aVar.getConnectionsManager().getCurrentTime() - 604800) {
                        secureRandom = secureRandom2;
                        nh7 messagesStorage = p0aVar.getMessagesStorage();
                        messagesStorage.a.c(new tt6(messagesStorage, encryptedChat, z2, b));
                        message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                        message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                        nh7 messagesStorage2 = p0aVar.getMessagesStorage();
                        messagesStorage2.a.c(new om2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                    }
                }
                secureRandom = secureRandom2;
                if (encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    p0aVar.o(encryptedChat);
                }
                nh7 messagesStorage3 = p0aVar.getMessagesStorage();
                messagesStorage3.a.c(new tt6(messagesStorage3, encryptedChat, z2, b));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                nh7 messagesStorage22 = p0aVar.getMessagesStorage();
                messagesStorage22.a.c(new om2(messagesStorage22, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                secureRandom = secureRandom2;
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (f21.a) {
                fd4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
            boolean z3 = encryptedChat.admin_id != p0aVar.getUserConfig().e();
            byte[] bArr4 = encryptedChat.auth_key;
            int i6 = z3 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i6, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            do4 Y = do4.Y(2, z3, encryptedChat.auth_key, bArr3);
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
            p0aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new io0(p0aVar, decryptedMessage, encryptedChat, message, s67Var, str), 64);
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x07f6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        p pVar;
        p pVar2;
        zab m;
        char c;
        long j;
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
                ye7 ye7Var = (ye7) obj7;
                Context context = (Context) obj5;
                ie ieVar = (ie) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((ih7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        ieVar.dismiss();
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                    jk.c0(ye7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                ye7 ye7Var2 = (ye7) obj7;
                Activity activity = (Activity) obj5;
                ie ieVar2 = (ie) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ye7Var2.getClass();
                ((fh7) obj6).A(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        ieVar2.dismiss();
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                    jk.c0(ye7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                to0 to0Var = (to0) obj6;
                TLObject tLObject = (TLObject) obj5;
                ye7 ye7Var3 = (ye7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                to0 to0Var2 = (to0) obj;
                if (tL_error3 != null) {
                    to0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        ye7Var3.k4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.a1 = new o(to0Var2, to0Var, b2);
                        LaunchActivity.Q().showAsSheet(pVar, new ch0());
                        break;
                    } else {
                        to0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                rfc rfcVar = (rfc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                ye7 ye7Var4 = (ye7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                rfc rfcVar2 = (rfc) obj;
                if (tL_error4 != null) {
                    rfcVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        ye7Var4.k4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(rfcVar2, rfcVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new ch0());
                        break;
                    } else {
                        rfcVar.a(null);
                        break;
                    }
                }
            case 4:
                qw0 qw0Var = (qw0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                ie ieVar3 = (ie) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int Y0 = i5 > hm.Y0(false) ? hm.Y0(false) : i5;
                    int Y02 = i6 > hm.Y0(false) ? hm.Y0(false) : i6;
                    File w = zab.w(aec.t0, "jpg");
                    ln lnVar = new ln(file, true, 0L, 0, null, null, null, 0L, aec.t0, true, Y0, Y02, null, 0, true);
                    Bitmap p = lnVar.p();
                    lnVar.u();
                    if (p != null) {
                        try {
                            c = 4;
                        } catch (Exception e3) {
                            e = e3;
                            c = 4;
                        }
                        try {
                            try {
                                p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                            } catch (Exception e4) {
                                e = e4;
                                fd4.g(e, true);
                                w = null;
                                m = zab.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                                m.k0 = i5;
                                m.l0 = i6;
                                m.z();
                                if (m.k0 <= 0) {
                                }
                                ieVar3.b(500L);
                                return;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            fd4.g(e, true);
                            w = null;
                            m = zab.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            ieVar3.b(500L);
                            return;
                        }
                    } else {
                        c = 4;
                    }
                    m = zab.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                    m.k0 = i5;
                    m.l0 = i6;
                    m.z();
                } else {
                    m = zab.m(file, ((Integer) hm.L0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && aec.h(qw0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        ohc ohcVar = new ohc();
                        ohcVar.a = (byte) 7;
                        ohcVar.b = (byte) -1;
                        ohcVar.l = -1;
                        e86 e86Var = new e86();
                        ohcVar.a0 = e86Var;
                        e86Var.c = str2;
                        if (str3 != null) {
                            e86Var.a |= 2;
                            e86Var.b = str3;
                        }
                        m.T0.add(ohcVar);
                    }
                    seb.D(qw0Var.a0, aec.t0).U(null, m);
                    ieVar3.b(500L);
                    break;
                } else {
                    ieVar3.b(500L);
                }
                break;
            case 5:
                zv1 zv1Var = (zv1) obj7;
                s67 s67Var = (s67) obj5;
                bd2 bd2Var = (bd2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                ex9 ex9Var = (ex9) obj;
                ((bw5) obj6).t0 = true;
                if (!TextUtils.isEmpty(s67Var.z)) {
                    str4 = bd2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(s67Var.v)) {
                    str4 = bd2Var.getMessageObject().v.toString();
                }
                String concat = str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4;
                Activity parentActivity = zv1Var.getParentActivity();
                long j2 = tL_messageEntityFormattedDate.date * 1000;
                boolean z = (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true;
                Typeface typeface = hm.a;
                if (z) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(j2);
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                    j2 = calendar.getTimeInMillis();
                    j = 86400000;
                } else {
                    j = 600000;
                }
                Intent putExtra = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra("beginTime", j2).putExtra("endTime", j + j2).putExtra("allDay", z);
                if (!TextUtils.isEmpty(concat)) {
                    putExtra.putExtra("title", concat);
                }
                if (!TextUtils.isEmpty(str4)) {
                    putExtra.putExtra("description", str4);
                }
                try {
                    parentActivity.startActivity(putExtra);
                } catch (Throwable th) {
                    fd4.g(th, true);
                }
                ex9Var.dismiss();
                break;
            case 6:
                zv1 zv1Var2 = (zv1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                pn1 pn1Var = (pn1) obj4;
                String str5 = (String) obj2;
                cr1 cr1Var = (cr1) obj;
                boolean z2 = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    pn1Var.a(tLObject3, Boolean.valueOf(z2));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    cr1Var.b = new um1(zv1Var2, zv1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new sj1((Object) zv1Var2, (Object) cr1Var, (Object) pn1Var, z2, (byte) 1)), (byte) 9);
                    cr1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                s67 s67Var2 = (s67) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                zv1 zv1Var3 = ((jv1) obj7).a;
                ((ie) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    zv1Var3.getMessagesController().k4(groupcall.users, false);
                    zv1Var3.getMessagesController().d4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        zv1Var3.showDialog(new p23(zv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity2 = zv1Var3.getParentActivity();
                        i = ((e) zv1Var3).currentAccount;
                        aoc.g(parentActivity2, i, tL_inputGroupCallInviteMessage, s67Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        zv1Var3.showDialog(new p23(zv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        d41.b0(zv1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                s65 s65Var = (s65) obj7;
                v45 v45Var = (v45) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                n65 n65Var = (n65) obj2;
                i45 i45Var = (i45) obj;
                s65Var.getClass();
                try {
                    hm.c3(new no0((Object) s65Var, (Object) n65Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) s65.r(v45Var, tonconnectsession, str6, bArr, n65Var.a, n65Var.b, n65Var.d, null, s65Var.f.getCurrentTime()), (Object) i45Var, (Object) v45Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    hm.c3(new q55(i45Var, s65.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                s65 s65Var2 = (s65) obj7;
                n65 n65Var2 = (n65) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                p65 p65Var = (p65) obj2;
                byte[] bArr2 = p65Var.b;
                i45 i45Var2 = (i45) obj;
                if (s65Var2.c(n65Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = p65Var.c;
                    tonconnectsubmitconnectresult.trace_id = n65Var2.c;
                    s65Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new lc(b4), new p((Object) s65Var2, (Object) p65Var, (Object) i45Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    i45Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                s65 s65Var3 = (s65) obj7;
                v45 v45Var2 = (v45) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                i45 i45Var3 = (i45) obj;
                s65Var3.getClass();
                try {
                    hm.c3(new cb7((Object) s65Var3, str7, (Object) bArr3, (Object) i45Var3, (Object) tonconnectsession3, (Object) s65.t(v45Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 10));
                    break;
                } catch (Exception e7) {
                    i45Var3.a(s65.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                f75 f75Var = (f75) obj5;
                ym7 ym7Var = f75Var.a;
                d75 d75Var = f75Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    d41.c0(str8);
                    f75Var.d = false;
                    if (!f75Var.f) {
                        f75Var.f = true;
                        d75Var.a();
                    }
                    if (!f75Var.e) {
                        ym7Var.dismiss();
                        break;
                    }
                } else {
                    TLRPC.TL_widgetQueryTypeSignData tL_widgetQueryTypeSignData = new TLRPC.TL_widgetQueryTypeSignData();
                    TLRPC.TL_userWallet tL_userWallet = new TLRPC.TL_userWallet();
                    tL_userWallet.address = str9;
                    tL_userWallet.balance = cVar.z();
                    if (bArr5 != null) {
                        tL_userWallet.public_key = bArr4;
                        tL_userWallet.state_init = bArr5;
                    }
                    tL_widgetQueryTypeSignData.wallet = tL_userWallet;
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_widgetQueryTypeSignData.sign_data = tL_dataJSON;
                    tL_dataJSON.data = jSONObject.toString();
                    f75Var.d = false;
                    if (!f75Var.f) {
                        f75Var.f = true;
                        d75Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!f75Var.e) {
                        ym7Var.dismiss();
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
                ((ie) obj4).dismiss();
                if (tL_error7 == null) {
                    rj6 rj6Var = new rj6();
                    rj6Var.H = str10;
                    rj6Var.I = bundle;
                    rj6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    rj6Var.G = (byte) 1;
                    launchActivity.t0(rj6Var);
                    break;
                } else {
                    jk.c0(launchActivity.P, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                bj6 bj6Var = (bj6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                y75 y75Var = (y75) obj;
                if (((gj0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            bj6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new io0((Object) bj6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) y75Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                y75Var.run();
                break;
            case 14:
                qj6 qj6Var = (qj6) obj7;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                TLObject tLObject7 = (TLObject) obj6;
                Bundle bundle2 = (Bundle) obj5;
                String str13 = (String) obj4;
                wn3 wn3Var = (wn3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                rj6 rj6Var2 = qj6Var.h0;
                qj6Var.N = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) rj6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new sx3(qj6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            rj6.A1(rj6Var2, str13, wn3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131746981, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            rj6.A1(rj6Var2, str13, wn3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131748905, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            rj6Var2.J1(0, true, null, true);
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) rj6Var2).currentAccount;
                            jk.c0(i2, tL_error8, rj6Var2, tLObject8, (String) wn3Var.c);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            rj6Var2.s0 = tL_help_termsOfService;
                        }
                        rj6Var2.J1(5, true, bundle2, false);
                    } else {
                        rj6Var2.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    rj6Var2.q1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!rj6Var2.r0) {
                    rj6Var2.y1(false, true);
                    break;
                }
                break;
            case 15:
                iu6 iu6Var = (iu6) obj7;
                iu6Var.getMessagesController().k4((ArrayList) obj6, true);
                iu6Var.getMessagesController().d4((ArrayList) obj5, true);
                iu6Var.o1 = false;
                iu6Var.n1 = true;
                iu6Var.j1 = (ArrayList) obj4;
                iu6Var.k1 = (ArrayList) obj3;
                iu6Var.l1 = (ArrayList) obj2;
                iu6Var.m1 = (ArrayList) obj;
                iu6Var.o();
                iu6Var.getNotificationCenter().k(82, new Object[0]);
                iu6Var.getNotificationCenter().k(83, new Object[0]);
                iu6Var.getNotificationCenter().k(84, new Object[0]);
                iu6Var.getNotificationCenter().k(85, new Object[0]);
                if (Math.abs(iu6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z3 = f21.a;
                    break;
                } else {
                    iu6Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                r28 r28Var = (r28) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                do4 do4Var = (do4) obj;
                j38 j38Var = ((q28) obj7).p.d;
                if (tLObject9 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str15);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    j38 j38Var2 = new j38(6, j38Var.E, j38Var.K, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) j38Var).currentAccount;
                    ((e) j38Var2).currentAccount = i4;
                    j38Var2.U0 = sentemailcode.length;
                    j38Var2.f1 = j38Var.f1;
                    j38Var2.d1 = j38Var.d1;
                    j38Var2.C1 = r28Var;
                    j38Var.presentFragment(j38Var2, true);
                    break;
                } else {
                    j38Var.P1(nd6.M0(2131747270, null), tL_error9.text);
                    if (do4Var != null) {
                        do4Var.b0(tL_error9.text, str15);
                        break;
                    }
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((e0b) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new iya((boolean[]) obj3, (kfc) obj2, (rfc) obj));
                break;
            case 19:
                e0b e0bVar = (e0b) obj7;
                List list2 = (List) obj6;
                ax4 ax4Var = (ax4) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                gj0 gj0Var = (gj0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    hm.c3(new sya(ax4Var, b4));
                    break;
                } else {
                    kr8 kr8Var = (kr8) list2.get(0);
                    hr8 a = kr8Var.a();
                    if (a == null) {
                        hm.c3(new sya(ax4Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(e0bVar.a).sendRequest(tL_payments_canPurchaseStore2, new mo0(kr8Var, gj0Var, (kfc) ax4Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 3));
                        break;
                    }
                }
            case 20:
                e0b e0bVar2 = (e0b) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                s67 s67Var3 = (s67) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                rfc rfcVar3 = (rfc) obj2;
                d41 d41Var = (d41) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    e0bVar2.Y(s67Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, rfcVar3);
                    break;
                } else {
                    rfcVar3.a(Boolean.FALSE);
                    d41Var.Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                y2b y2bVar = (y2b) obj7;
                hb6[] hb6VarArr = (hb6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                m79 m79Var = (m79) obj2;
                j79 j79Var = (j79) obj;
                if (y2bVar.n1) {
                    hb6 hb6Var = hb6VarArr[0];
                    if (hb6Var == null) {
                        hb6Var = y2bVar.J1.c(y2bVar.K1);
                        hb6VarArr[0] = hb6Var;
                    }
                    if (hb6Var != null) {
                        hb6Var.setDrawStar(false);
                        hb6Var.getLocationInWindow(iArr2);
                        TextView textView = hb6Var.F;
                        do2[] do2VarArr = hb6Var.H;
                        if (do2VarArr[0] != null && textView.getLayout() != null) {
                            float x = textView.getX() + textView.getPaddingLeft() + do2VarArr[0].r;
                            float y = textView.getY() + textView.getPaddingTop() + do2VarArr[0].s;
                            rectF.set(x, y, r1.c.getBounds().width() + x, do2VarArr[0].c.getBounds().height() + y);
                        }
                        rectF.offset(iArr2[0], iArr2[1]);
                        break;
                    }
                } else {
                    view.getLocationInWindow(iArr2);
                    rectF.set(hm.L(4.0f) + iArr2[0] + m79Var.b + j79Var.w, ((j79Var.A - hm.L(22.0f)) / 2.0f) + iArr2[1] + m79Var.c + j79Var.x, hm.L(26.0f) + iArr2[0] + m79Var.b + j79Var.w, ((hm.L(22.0f) + j79Var.A) / 2.0f) + iArr2[1] + m79Var.c + j79Var.x);
                    break;
                }
                break;
            default:
                b8c b8cVar = (b8c) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                b8cVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = s6c.M0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                b8cVar.getMessagesController().P1().k.h(storyItem.dialogId, storyItem);
                b8cVar.K.remove((z7c) obj2);
                ((ju) obj).run();
                break;
        }
    }

    public /* synthetic */ vc7(kp7 kp7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = kp7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ vc7(jv1 jv1Var, ie ieVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, s67 s67Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = jv1Var;
        this.c = ieVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = s67Var;
        this.d = tL_error;
    }

    public /* synthetic */ vc7(e0b e0bVar, TLObject tLObject, s67 s67Var, TLRPC.InputInvoice inputInvoice, rfc rfcVar, d41 d41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = e0bVar;
        this.f = tLObject;
        this.h = s67Var;
        this.c = inputInvoice;
        this.e = rfcVar;
        this.n = d41Var;
        this.d = tL_error;
    }

    public /* synthetic */ vc7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ vc7(TLRPC.TL_error tL_error, rfc rfcVar, TLObject tLObject, ye7 ye7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, rfc rfcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = rfcVar;
        this.h = tLObject;
        this.b = ye7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = rfcVar2;
    }

    public /* synthetic */ vc7(LaunchActivity launchActivity, ie ieVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = ieVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
