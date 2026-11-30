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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ zb7(g28 g28Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, h28 h28Var, TLRPC.TL_error tL_error, rn4 rn4Var) {
        this.a = (byte) 16;
        this.b = g28Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = h28Var;
        this.d = tL_error;
        this.n = rn4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        boolean z;
        SecureRandom secureRandom;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        h0a h0aVar = (h0a) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        y57 y57Var = (y57) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = gl.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, gl.X0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom2 = Utilities.b;
            secureRandom2.nextBytes(bArr);
            int i2 = encryptedChat.seq_in;
            if (i2 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == h0aVar.getUserConfig().e()) {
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
                    yc4.g(e, z);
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
                    i5 = h0aVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i5;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if (s < 100) {
                    if (i5 >= h0aVar.getConnectionsManager().getCurrentTime() - 604800) {
                        secureRandom = secureRandom2;
                        rg7 messagesStorage = h0aVar.getMessagesStorage();
                        messagesStorage.a.c(new zs6(messagesStorage, encryptedChat, z2, b));
                        message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                        message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                        rg7 messagesStorage2 = h0aVar.getMessagesStorage();
                        messagesStorage2.a.c(new ql2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                    }
                }
                secureRandom = secureRandom2;
                if (encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    h0aVar.o(encryptedChat);
                }
                rg7 messagesStorage3 = h0aVar.getMessagesStorage();
                messagesStorage3.a.c(new zs6(messagesStorage3, encryptedChat, z2, b));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                rg7 messagesStorage22 = h0aVar.getMessagesStorage();
                messagesStorage22.a.c(new ql2(messagesStorage22, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                secureRandom = secureRandom2;
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (g11.a) {
                yc4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
            boolean z3 = encryptedChat.admin_id != h0aVar.getUserConfig().e();
            byte[] bArr4 = encryptedChat.auth_key;
            int i6 = z3 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i6, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            rn4 S = rn4.S(2, z3, encryptedChat.auth_key, bArr3);
            Utilities.c(nativeByteBuffer2.buffer, (byte[]) S.b, (byte[]) S.c, true, false, 0, nativeByteBuffer2.limit());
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
            h0aVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new in0(h0aVar, decryptedMessage, encryptedChat, message, y57Var, str), 64);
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
        rab m;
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
                ce7 ce7Var = (ce7) obj7;
                Context context = (Context) obj5;
                hd hdVar = (hd) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((mg7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        hdVar.dismiss();
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                    ij.c0(ce7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                ce7 ce7Var2 = (ce7) obj7;
                Activity activity = (Activity) obj5;
                hd hdVar2 = (hd) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ce7Var2.getClass();
                ((jg7) obj6).A(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        hdVar2.dismiss();
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                    }
                    ij.c0(ce7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                tn0 tn0Var = (tn0) obj6;
                TLObject tLObject = (TLObject) obj5;
                ce7 ce7Var3 = (ce7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                tn0 tn0Var2 = (tn0) obj;
                if (tL_error3 != null) {
                    tn0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        ce7Var3.j4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.a1 = new o(tn0Var2, tn0Var, b2);
                        LaunchActivity.Q().showAsSheet(pVar, new bg0());
                        break;
                    } else {
                        tn0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                gfc gfcVar = (gfc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                ce7 ce7Var4 = (ce7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                gfc gfcVar2 = (gfc) obj;
                if (tL_error4 != null) {
                    gfcVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        ce7Var4.j4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(gfcVar2, gfcVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new bg0());
                        break;
                    } else {
                        gfcVar.a(null);
                        break;
                    }
                }
            case 4:
                rv0 rv0Var = (rv0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                hd hdVar3 = (hd) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int Z0 = i5 > gl.Z0(false) ? gl.Z0(false) : i5;
                    int Z02 = i6 > gl.Z0(false) ? gl.Z0(false) : i6;
                    File w = rab.w(pdc.t0, "jpg");
                    km kmVar = new km(file, true, 0L, 0, null, null, null, 0L, pdc.t0, true, Z0, Z02, null, 0, true);
                    Bitmap p = kmVar.p();
                    kmVar.u();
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
                            yc4.g(e, true);
                            w = null;
                            m = rab.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            hdVar3.b(500L);
                            return;
                        }
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e5) {
                            e = e5;
                            yc4.g(e, true);
                            w = null;
                            m = rab.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            hdVar3.b(500L);
                            return;
                        }
                    } else {
                        c = 4;
                    }
                    m = rab.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                    m.k0 = i5;
                    m.l0 = i6;
                    m.z();
                } else {
                    m = rab.m(file, ((Integer) gl.M0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && pdc.h(rv0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        dhc dhcVar = new dhc();
                        dhcVar.a = (byte) 7;
                        dhcVar.b = (byte) -1;
                        dhcVar.l = -1;
                        j76 j76Var = new j76();
                        dhcVar.a0 = j76Var;
                        j76Var.c = str2;
                        if (str3 != null) {
                            j76Var.a |= 2;
                            j76Var.b = str3;
                        }
                        m.T0.add(dhcVar);
                    }
                    jeb.D(rv0Var.a0, pdc.t0).U(null, m);
                    hdVar3.b(500L);
                    break;
                } else {
                    hdVar3.b(500L);
                }
                break;
            case 5:
                cv1 cv1Var = (cv1) obj7;
                y57 y57Var = (y57) obj5;
                ec2 ec2Var = (ec2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                ww9 ww9Var = (ww9) obj;
                ((gv5) obj6).y0 = true;
                if (!TextUtils.isEmpty(y57Var.z)) {
                    str4 = ec2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(y57Var.v)) {
                    str4 = ec2Var.getMessageObject().v.toString();
                }
                gl.G(cv1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                ww9Var.dismiss();
                break;
            case 6:
                cv1 cv1Var2 = (cv1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                rm1 rm1Var = (rm1) obj4;
                String str5 = (String) obj2;
                eq1 eq1Var = (eq1) obj;
                boolean z = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    rm1Var.a(tLObject3, Boolean.valueOf(z));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    eq1Var.b = new wl1(cv1Var2, cv1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new ui1((Object) cv1Var2, (Object) eq1Var, (Object) rm1Var, z, (byte) 1)), (byte) 9);
                    eq1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                y57 y57Var2 = (y57) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                cv1 cv1Var3 = ((mu1) obj7).a;
                ((hd) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    cv1Var3.getMessagesController().j4(groupcall.users, false);
                    cv1Var3.getMessagesController().c4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        cv1Var3.showDialog(new s13(cv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = cv1Var3.getParentActivity();
                        i = ((e) cv1Var3).currentAccount;
                        pnc.g(parentActivity, i, tL_inputGroupCallInviteMessage, y57Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        cv1Var3.showDialog(new s13(cv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        e31.b0(cv1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                x55 x55Var = (x55) obj7;
                z35 z35Var = (z35) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                s55 s55Var = (s55) obj2;
                s45 s45Var = (s45) obj;
                x55Var.getClass();
                try {
                    gl.d3(new nn0((Object) x55Var, (Object) s55Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) x55.r(z35Var, tonconnectsession, str6, bArr, s55Var.a, s55Var.b, s55Var.d, null, x55Var.f.getCurrentTime()), (Object) s45Var, (Object) z35Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    gl.d3(new v45(s45Var, x55.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                x55 x55Var2 = (x55) obj7;
                s55 s55Var2 = (s55) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                u55 u55Var = (u55) obj2;
                byte[] bArr2 = u55Var.b;
                s45 s45Var2 = (s45) obj;
                if (x55Var2.c(s55Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = u55Var.c;
                    tonconnectsubmitconnectresult.trace_id = s55Var2.c;
                    x55Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new hc(b4), new p((Object) x55Var2, (Object) u55Var, (Object) s45Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    s45Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                x55 x55Var3 = (x55) obj7;
                z35 z35Var2 = (z35) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                s45 s45Var3 = (s45) obj;
                x55Var3.getClass();
                try {
                    gl.d3(new ga7((Object) x55Var3, str7, (Object) bArr3, (Object) s45Var3, (Object) tonconnectsession3, (Object) x55.t(z35Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 10));
                    break;
                } catch (Exception e7) {
                    s45Var3.a(x55.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                k65 k65Var = (k65) obj5;
                dm7 dm7Var = k65Var.a;
                i65 i65Var = k65Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    e31.c0(str8);
                    k65Var.d = false;
                    if (!k65Var.f) {
                        k65Var.f = true;
                        i65Var.a();
                    }
                    if (!k65Var.e) {
                        dm7Var.dismiss();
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
                    k65Var.d = false;
                    if (!k65Var.f) {
                        k65Var.f = true;
                        i65Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!k65Var.e) {
                        dm7Var.dismiss();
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
                ((hd) obj4).dismiss();
                if (tL_error7 == null) {
                    vi6 vi6Var = new vi6();
                    vi6Var.H = str10;
                    vi6Var.I = bundle;
                    vi6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    vi6Var.G = (byte) 1;
                    launchActivity.t0(vi6Var);
                    break;
                } else {
                    ij.c0(launchActivity.P, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                ei6 ei6Var = (ei6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                d75 d75Var = (d75) obj;
                if (((gi0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            ei6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new in0((Object) ei6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) d75Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                d75Var.run();
                break;
            case 14:
                ui6 ui6Var = (ui6) obj7;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                TLObject tLObject7 = (TLObject) obj6;
                Bundle bundle2 = (Bundle) obj5;
                String str13 = (String) obj4;
                zm3 zm3Var = (zm3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                vi6 vi6Var2 = ui6Var.h0;
                ui6Var.N = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) vi6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new vw3(ui6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            vi6.z1(vi6Var2, str13, zm3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131747005, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            vi6.z1(vi6Var2, str13, zm3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131748929, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            vi6Var2.I1(0, true, null, true);
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) vi6Var2).currentAccount;
                            ij.c0(i2, tL_error8, vi6Var2, tLObject8, (String) zm3Var.c);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            vi6Var2.s0 = tL_help_termsOfService;
                        }
                        vi6Var2.I1(5, true, bundle2, false);
                    } else {
                        vi6Var2.B1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    vi6Var2.p1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!vi6Var2.r0) {
                    vi6Var2.x1(false, true);
                    break;
                }
                break;
            case 15:
                ot6 ot6Var = (ot6) obj7;
                ot6Var.getMessagesController().j4((ArrayList) obj6, true);
                ot6Var.getMessagesController().c4((ArrayList) obj5, true);
                ot6Var.o1 = false;
                ot6Var.n1 = true;
                ot6Var.j1 = (ArrayList) obj4;
                ot6Var.k1 = (ArrayList) obj3;
                ot6Var.l1 = (ArrayList) obj2;
                ot6Var.m1 = (ArrayList) obj;
                ot6Var.o();
                ot6Var.getNotificationCenter().k(82, new Object[0]);
                ot6Var.getNotificationCenter().k(83, new Object[0]);
                ot6Var.getNotificationCenter().k(84, new Object[0]);
                ot6Var.getNotificationCenter().k(85, new Object[0]);
                if (Math.abs(ot6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z2 = g11.a;
                    break;
                } else {
                    ot6Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                h28 h28Var = (h28) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                rn4 rn4Var = (rn4) obj;
                z28 z28Var = ((g28) obj7).p.d;
                if (tLObject9 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str15);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    z28 z28Var2 = new z28(6, z28Var.E, z28Var.K, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) z28Var).currentAccount;
                    ((e) z28Var2).currentAccount = i4;
                    z28Var2.U0 = sentemailcode.length;
                    z28Var2.f1 = z28Var.f1;
                    z28Var2.d1 = z28Var.d1;
                    z28Var2.C1 = h28Var;
                    z28Var.presentFragment(z28Var2, true);
                    break;
                } else {
                    z28Var.O1(sc6.M0(2131747294, null), tL_error9.text);
                    if (rn4Var != null) {
                        rn4Var.Z(tL_error9.text, str15);
                        break;
                    }
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((wza) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new bya((boolean[]) obj3, (zec) obj2, (gfc) obj));
                break;
            case 19:
                wza wzaVar = (wza) obj7;
                List list2 = (List) obj6;
                fw4 fw4Var = (fw4) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                gi0 gi0Var = (gi0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    gl.d3(new lya(fw4Var, b4));
                    break;
                } else {
                    cr8 cr8Var = (cr8) list2.get(0);
                    zq8 a = cr8Var.a();
                    if (a == null) {
                        gl.d3(new lya(fw4Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, di0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(wzaVar.a).sendRequest(tL_payments_canPurchaseStore2, new mn0(cr8Var, gi0Var, (zec) fw4Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 4));
                        break;
                    }
                }
            case 20:
                wza wzaVar2 = (wza) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                y57 y57Var3 = (y57) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                gfc gfcVar3 = (gfc) obj2;
                e31 e31Var = (e31) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    wzaVar2.Y(y57Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, gfcVar3);
                    break;
                } else {
                    gfcVar3.a(Boolean.FALSE);
                    e31Var.Q(R.raw.error, 36, sc6.a0(null, null, 2131743525, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                s2b s2bVar = (s2b) obj7;
                la6[] la6VarArr = (la6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                f79 f79Var = (f79) obj2;
                c79 c79Var = (c79) obj;
                if (s2bVar.n1) {
                    la6 la6Var = la6VarArr[0];
                    if (la6Var == null) {
                        la6Var = s2bVar.J1.c(s2bVar.K1);
                        la6VarArr[0] = la6Var;
                    }
                    if (la6Var != null) {
                        la6Var.setDrawStar(false);
                        la6Var.getLocationInWindow(iArr2);
                        TextView textView = la6Var.F;
                        fn2[] fn2VarArr = la6Var.H;
                        if (fn2VarArr[0] != null && textView.getLayout() != null) {
                            float x = textView.getX() + textView.getPaddingLeft() + fn2VarArr[0].r;
                            float y = textView.getY() + textView.getPaddingTop() + fn2VarArr[0].s;
                            rectF.set(x, y, r1.c.getBounds().width() + x, fn2VarArr[0].c.getBounds().height() + y);
                        }
                        rectF.offset(iArr2[0], iArr2[1]);
                        break;
                    }
                } else {
                    view.getLocationInWindow(iArr2);
                    rectF.set(gl.M(4.0f) + iArr2[0] + f79Var.b + c79Var.w, ((c79Var.A - gl.M(22.0f)) / 2.0f) + iArr2[1] + f79Var.c + c79Var.x, gl.M(26.0f) + iArr2[0] + f79Var.b + c79Var.w, ((gl.M(22.0f) + c79Var.A) / 2.0f) + iArr2[1] + f79Var.c + c79Var.x);
                    break;
                }
                break;
            default:
                r7c r7cVar = (r7c) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                r7cVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = i6c.M0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                r7cVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                r7cVar.K.remove((p7c) obj2);
                ((jt) obj).run();
                break;
        }
    }

    public /* synthetic */ zb7(ap7 ap7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = ap7Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ zb7(mu1 mu1Var, hd hdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, y57 y57Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = mu1Var;
        this.c = hdVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = y57Var;
        this.d = tL_error;
    }

    public /* synthetic */ zb7(wza wzaVar, TLObject tLObject, y57 y57Var, TLRPC.InputInvoice inputInvoice, gfc gfcVar, e31 e31Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = wzaVar;
        this.f = tLObject;
        this.h = y57Var;
        this.c = inputInvoice;
        this.e = gfcVar;
        this.n = e31Var;
        this.d = tL_error;
    }

    public /* synthetic */ zb7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ zb7(TLRPC.TL_error tL_error, gfc gfcVar, TLObject tLObject, ce7 ce7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, gfc gfcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = gfcVar;
        this.h = tLObject;
        this.b = ce7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = gfcVar2;
    }

    public /* synthetic */ zb7(LaunchActivity launchActivity, hd hdVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = hdVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
