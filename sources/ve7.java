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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ve7(h58 h58Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, i58 i58Var, TLRPC.TL_error tL_error, tp4 tp4Var) {
        this.a = (byte) 16;
        this.b = h58Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = i58Var;
        this.d = tL_error;
        this.n = tp4Var;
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
        t87 t87Var = (t87) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = ol.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, ol.X0(encryptedChat.layer)));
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
                        messagesStorage.a.c(new sv6(messagesStorage, encryptedChat, z2, b));
                        message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                        message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                        pj7 messagesStorage2 = h3aVar.getMessagesStorage();
                        messagesStorage2.a.c(new ym2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                    }
                }
                secureRandom = secureRandom2;
                if (encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    h3aVar.o(encryptedChat);
                }
                pj7 messagesStorage3 = h3aVar.getMessagesStorage();
                messagesStorage3.a.c(new sv6(messagesStorage3, encryptedChat, z2, b));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                pj7 messagesStorage22 = h3aVar.getMessagesStorage();
                messagesStorage22.a.c(new ym2(messagesStorage22, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                secureRandom = secureRandom2;
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (d21.a) {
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
            tp4 Y = tp4.Y(2, z3, encryptedChat.auth_key, bArr3);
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
            h3aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new fo0(h3aVar, decryptedMessage, encryptedChat, message, t87Var, str), 64);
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
                zg7 zg7Var = (zg7) obj7;
                Context context = (Context) obj5;
                pd pdVar = (pd) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((jj7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        pdVar.dismiss();
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                    qj.c0(zg7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                zg7 zg7Var2 = (zg7) obj7;
                Activity activity = (Activity) obj5;
                pd pdVar2 = (pd) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                zg7Var2.getClass();
                ((gj7) obj6).i(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        pdVar2.dismiss();
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                    }
                    qj.c0(zg7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                qo0 qo0Var = (qo0) obj6;
                TLObject tLObject = (TLObject) obj5;
                zg7 zg7Var3 = (zg7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                qo0 qo0Var2 = (qo0) obj;
                if (tL_error3 != null) {
                    qo0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        zg7Var3.i4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.a1 = new o(qo0Var2, qo0Var, b2);
                        LaunchActivity.Q().showAsSheet(pVar, new yg0());
                        break;
                    } else {
                        qo0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                qic qicVar = (qic) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                zg7 zg7Var4 = (zg7) obj7;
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
                        zg7Var4.i4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(qicVar2, qicVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new yg0());
                        break;
                    } else {
                        qicVar.a(null);
                        break;
                    }
                }
            case 4:
                ow0 ow0Var = (ow0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                pd pdVar3 = (pd) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int Z0 = i5 > ol.Z0(false) ? ol.Z0(false) : i5;
                    int Z02 = i6 > ol.Z0(false) ? ol.Z0(false) : i6;
                    File w = wdb.w(ygc.t0, "jpg");
                    sm smVar = new sm(file, true, 0L, 0, null, null, null, 0L, ygc.t0, true, Z0, Z02, null, 0, true);
                    Bitmap p = smVar.p();
                    smVar.u();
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
                            pdVar3.b(500L);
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
                            pdVar3.b(500L);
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
                    m = wdb.m(file, ((Integer) ol.M0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && ygc.h(ow0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        nkc nkcVar = new nkc();
                        nkcVar.a = (byte) 7;
                        nkcVar.b = (byte) -1;
                        nkcVar.l = -1;
                        ea6 ea6Var = new ea6();
                        nkcVar.a0 = ea6Var;
                        ea6Var.c = str2;
                        if (str3 != null) {
                            ea6Var.a |= 2;
                            ea6Var.b = str3;
                        }
                        m.T0.add(nkcVar);
                    }
                    ohb.D(ow0Var.a0, ygc.t0).U(null, m);
                    pdVar3.b(500L);
                    break;
                } else {
                    pdVar3.b(500L);
                }
                break;
            case 5:
                bw1 bw1Var = (bw1) obj7;
                t87 t87Var = (t87) obj5;
                ld2 ld2Var = (ld2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                wz9 wz9Var = (wz9) obj;
                ((cy5) obj6).y0 = true;
                if (!TextUtils.isEmpty(t87Var.z)) {
                    str4 = ld2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(t87Var.v)) {
                    str4 = ld2Var.getMessageObject().v.toString();
                }
                ol.G(bw1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                wz9Var.dismiss();
                break;
            case 6:
                bw1 bw1Var2 = (bw1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                qn1 qn1Var = (qn1) obj4;
                String str5 = (String) obj2;
                dr1 dr1Var = (dr1) obj;
                boolean z = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    qn1Var.a(tLObject3, Boolean.valueOf(z));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    dr1Var.b = new vm1(bw1Var2, bw1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new tj1((Object) bw1Var2, (Object) dr1Var, (Object) qn1Var, z, (byte) 1)), (byte) 9);
                    dr1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                t87 t87Var2 = (t87) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                bw1 bw1Var3 = ((lv1) obj7).a;
                ((pd) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    bw1Var3.getMessagesController().i4(groupcall.users, false);
                    bw1Var3.getMessagesController().b4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        bw1Var3.showDialog(new g33(bw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = bw1Var3.getParentActivity();
                        i = ((e) bw1Var3).currentAccount;
                        brc.g(parentActivity, i, tL_inputGroupCallInviteMessage, t87Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        bw1Var3.showDialog(new g33(bw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        b41.b0(bw1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                s85 s85Var = (s85) obj7;
                m65 m65Var = (m65) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                n85 n85Var = (n85) obj2;
                u65 u65Var = (u65) obj;
                s85Var.getClass();
                try {
                    ol.d3(new ko0((Object) s85Var, (Object) n85Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) s85.r(m65Var, tonconnectsession, str6, bArr, n85Var.a, n85Var.b, n85Var.d, null, s85Var.f.getCurrentTime()), (Object) u65Var, (Object) m65Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    ol.d3(new q75(u65Var, s85.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                s85 s85Var2 = (s85) obj7;
                n85 n85Var2 = (n85) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                p85 p85Var = (p85) obj2;
                byte[] bArr2 = p85Var.b;
                u65 u65Var2 = (u65) obj;
                if (s85Var2.c(n85Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = p85Var.c;
                    tonconnectsubmitconnectresult.trace_id = n85Var2.c;
                    s85Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new pc(b4), new p((Object) s85Var2, (Object) p85Var, (Object) u65Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    u65Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                s85 s85Var3 = (s85) obj7;
                m65 m65Var2 = (m65) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                u65 u65Var3 = (u65) obj;
                s85Var3.getClass();
                try {
                    ol.d3(new cd7((Object) s85Var3, str7, (Object) bArr3, (Object) u65Var3, (Object) tonconnectsession3, (Object) s85.t(m65Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 12));
                    break;
                } catch (Exception e7) {
                    u65Var3.a(s85.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                f95 f95Var = (f95) obj5;
                vo7 vo7Var = f95Var.a;
                d95 d95Var = f95Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    b41.c0(str8);
                    f95Var.d = false;
                    if (!f95Var.f) {
                        f95Var.f = true;
                        d95Var.a();
                    }
                    if (!f95Var.e) {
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
                    f95Var.d = false;
                    if (!f95Var.f) {
                        f95Var.f = true;
                        d95Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!f95Var.e) {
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
                ((pd) obj4).dismiss();
                if (tL_error7 == null) {
                    sl6 sl6Var = new sl6();
                    sl6Var.H = str10;
                    sl6Var.I = bundle;
                    sl6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    sl6Var.G = (byte) 1;
                    launchActivity.t0(sl6Var);
                    break;
                } else {
                    qj.c0(launchActivity.P, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                al6 al6Var = (al6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                z95 z95Var = (z95) obj;
                if (((ej0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            al6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new fo0((Object) al6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) z95Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                z95Var.run();
                break;
            case 14:
                rl6 rl6Var = (rl6) obj7;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                TLObject tLObject7 = (TLObject) obj6;
                Bundle bundle2 = (Bundle) obj5;
                String str13 = (String) obj4;
                no3 no3Var = (no3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                sl6 sl6Var2 = rl6Var.h0;
                rl6Var.N = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) sl6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new py3(rl6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            sl6.A1(sl6Var2, str13, no3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131747000, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            sl6.A1(sl6Var2, str13, no3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131748929, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            sl6Var2.J1(0, true, null, true);
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) sl6Var2).currentAccount;
                            qj.c0(i2, tL_error8, sl6Var2, tLObject8, (String) no3Var.c);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            sl6Var2.s0 = tL_help_termsOfService;
                        }
                        sl6Var2.J1(5, true, bundle2, false);
                    } else {
                        sl6Var2.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    sl6Var2.q1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!sl6Var2.r0) {
                    sl6Var2.y1(false, true);
                    break;
                }
                break;
            case 15:
                hw6 hw6Var = (hw6) obj7;
                hw6Var.getMessagesController().i4((ArrayList) obj6, true);
                hw6Var.getMessagesController().b4((ArrayList) obj5, true);
                hw6Var.o1 = false;
                hw6Var.n1 = true;
                hw6Var.j1 = (ArrayList) obj4;
                hw6Var.k1 = (ArrayList) obj3;
                hw6Var.l1 = (ArrayList) obj2;
                hw6Var.m1 = (ArrayList) obj;
                hw6Var.o();
                hw6Var.getNotificationCenter().k(82, new Object[0]);
                hw6Var.getNotificationCenter().k(83, new Object[0]);
                hw6Var.getNotificationCenter().k(84, new Object[0]);
                hw6Var.getNotificationCenter().k(85, new Object[0]);
                if (Math.abs(hw6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z2 = d21.a;
                    break;
                } else {
                    hw6Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                i58 i58Var = (i58) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                tp4 tp4Var = (tp4) obj;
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
                    b68Var.P1(pf6.M0(2131747289, null), tL_error9.text);
                    if (tp4Var != null) {
                        tp4Var.b0(tL_error9.text, str15);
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
                ry4 ry4Var = (ry4) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                ej0 ej0Var = (ej0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    ol.d3(new q1b(ry4Var, b4));
                    break;
                } else {
                    gu8 gu8Var = (gu8) list2.get(0);
                    cu8 a = gu8Var.a();
                    if (a == null) {
                        ol.d3(new q1b(ry4Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(c3bVar.a).sendRequest(tL_payments_canPurchaseStore2, new jo0(gu8Var, ej0Var, (jic) ry4Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 4));
                        break;
                    }
                }
            case 20:
                c3b c3bVar2 = (c3b) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                t87 t87Var3 = (t87) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                qic qicVar3 = (qic) obj2;
                b41 b41Var = (b41) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    c3bVar2.Y(t87Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, qicVar3);
                    break;
                } else {
                    qicVar3.a(Boolean.FALSE);
                    b41Var.Q(R.raw.error, 36, pf6.a0(null, null, 2131743519, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                w5b w5bVar = (w5b) obj7;
                id6[] id6VarArr = (id6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                ga9 ga9Var = (ga9) obj2;
                da9 da9Var = (da9) obj;
                if (w5bVar.j1) {
                    id6 id6Var = id6VarArr[0];
                    if (id6Var == null) {
                        id6Var = w5bVar.F1.c(w5bVar.G1);
                        id6VarArr[0] = id6Var;
                    }
                    if (id6Var != null) {
                        id6Var.setDrawStar(false);
                        id6Var.getLocationInWindow(iArr2);
                        TextView textView = id6Var.F;
                        mo2[] mo2VarArr = id6Var.H;
                        if (mo2VarArr[0] != null && textView.getLayout() != null) {
                            float x = textView.getX() + textView.getPaddingLeft() + mo2VarArr[0].r;
                            float y = textView.getY() + textView.getPaddingTop() + mo2VarArr[0].s;
                            rectF.set(x, y, r1.c.getBounds().width() + x, mo2VarArr[0].c.getBounds().height() + y);
                        }
                        rectF.offset(iArr2[0], iArr2[1]);
                        break;
                    }
                } else {
                    view.getLocationInWindow(iArr2);
                    rectF.set(ol.M(4.0f) + iArr2[0] + ga9Var.b + da9Var.w, ((da9Var.A - ol.M(22.0f)) / 2.0f) + iArr2[1] + ga9Var.c + da9Var.x, ol.M(26.0f) + iArr2[0] + ga9Var.b + da9Var.w, ((ol.M(22.0f) + da9Var.A) / 2.0f) + iArr2[1] + ga9Var.c + da9Var.x);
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
                ((vt) obj).run();
                break;
        }
    }

    public /* synthetic */ ve7(as7 as7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = as7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ ve7(lv1 lv1Var, pd pdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, t87 t87Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = lv1Var;
        this.c = pdVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = t87Var;
        this.d = tL_error;
    }

    public /* synthetic */ ve7(c3b c3bVar, TLObject tLObject, t87 t87Var, TLRPC.InputInvoice inputInvoice, qic qicVar, b41 b41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = c3bVar;
        this.f = tLObject;
        this.h = t87Var;
        this.c = inputInvoice;
        this.e = qicVar;
        this.n = b41Var;
        this.d = tL_error;
    }

    public /* synthetic */ ve7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ ve7(TLRPC.TL_error tL_error, qic qicVar, TLObject tLObject, zg7 zg7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, qic qicVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = qicVar;
        this.h = tLObject;
        this.b = zg7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = qicVar2;
    }

    public /* synthetic */ ve7(LaunchActivity launchActivity, pd pdVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = pdVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
