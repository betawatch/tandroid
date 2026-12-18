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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ wm7(pf8 pf8Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, qf8 qf8Var, TLRPC.TL_error tL_error, lu4 lu4Var) {
        this.a = (byte) 16;
        this.b = pf8Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = qf8Var;
        this.d = tL_error;
        this.n = lu4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        boolean z;
        TLRPC.TL_messages_sendEncryptedFile tL_messages_sendEncryptedFile;
        lea leaVar = (lea) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.f;
        TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) this.h;
        TLRPC.Message message = (TLRPC.Message) this.c;
        TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) this.d;
        ug7 ug7Var = (ug7) this.e;
        String str = (String) this.n;
        try {
            TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
            int i = encryptedChat.layer;
            Typeface typeface = cm.a;
            tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i & 65535), Math.max(46, cm.Y0(encryptedChat.layer)));
            tL_decryptedMessageLayer.message = decryptedMessage;
            byte[] bArr = new byte[15];
            tL_decryptedMessageLayer.random_bytes = bArr;
            SecureRandom secureRandom = Utilities.b;
            secureRandom.nextBytes(bArr);
            int i2 = encryptedChat.seq_in;
            if (i2 == 0) {
                try {
                    if (encryptedChat.seq_out == 0) {
                        if (encryptedChat.admin_id == leaVar.getUserConfig().e()) {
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
                    pj4.g(e, z);
                    return;
                }
            }
            int i3 = message.seq_in;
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
                    i5 = leaVar.getConnectionsManager().getCurrentTime();
                    encryptedChat.key_create_date = i5;
                }
                short s = (short) (encryptedChat.key_use_count_out + 1);
                encryptedChat.key_use_count_out = s;
                if ((s >= 100 || i5 < leaVar.getConnectionsManager().getCurrentTime() - 604800) && encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                    leaVar.o(encryptedChat);
                }
                sr7 messagesStorage = leaVar.getMessagesStorage();
                messagesStorage.a.b(new w37((Object) messagesStorage, (Object) encryptedChat, z2, (byte) 5));
                message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                sr7 messagesStorage2 = leaVar.getMessagesStorage();
                messagesStorage2.a.b(new wo2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
            } else {
                tL_decryptedMessageLayer.in_seq_no = i3;
                tL_decryptedMessageLayer.out_seq_no = message.seq_out;
            }
            if (g31.a) {
                pj4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
            boolean z3 = encryptedChat.admin_id != leaVar.getUserConfig().e();
            byte[] bArr4 = encryptedChat.auth_key;
            int i6 = z3 ? 8 : 0;
            ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
            System.arraycopy(Utilities.p(bArr4, 88 + i6, byteBuffer, 0, byteBuffer.limit()), 8, bArr3, 0, 16);
            nativeByteBuffer.reuse();
            bb4 n = bb4.n(2, z3, encryptedChat.auth_key, bArr3);
            Utilities.c(nativeByteBuffer2.buffer, (byte[]) n.b, (byte[]) n.c, true, false, 0, nativeByteBuffer2.limit());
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
            leaVar.getConnectionsManager().sendRequest(tL_messages_sendEncryptedFile, new hp0(leaVar, decryptedMessage, encryptedChat, message, ug7Var, str), 64);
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
        aqb m;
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
                ep7 ep7Var = (ep7) obj7;
                Context context = (Context) obj5;
                ee eeVar = (ee) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_migrateChat tL_messages_migrateChat = (TLRPC.TL_messages_migrateChat) obj;
                ((mr7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        eeVar.dismiss();
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                    ek.c0(ep7Var.currentAccount, tL_error, eVar, tL_messages_migrateChat, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                ep7 ep7Var2 = (ep7) obj7;
                Activity activity = (Activity) obj5;
                ee eeVar2 = (ee) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ep7Var2.getClass();
                ((jr7) obj6).m(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        eeVar2.dismiss();
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                    ek.c0(ep7Var2.currentAccount, tL_error2, eVar2, tL_channels_convertToGigagroup, Boolean.FALSE);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                sp0 sp0Var = (sp0) obj6;
                TLObject tLObject = (TLObject) obj5;
                ep7 ep7Var3 = (ep7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                sp0 sp0Var2 = (sp0) obj;
                if (tL_error3 != null) {
                    sp0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        ep7Var3.k4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.d1 = new n(sp0Var2, sp0Var, b2);
                        LaunchActivity.Q().showAsSheet(pVar, new vh0());
                        break;
                    } else {
                        sp0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                yvc yvcVar = (yvc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                ep7 ep7Var4 = (ep7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                yvc yvcVar2 = (yvc) obj;
                if (tL_error4 != null) {
                    yvcVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        ep7Var4.k4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.d1 = new n(yvcVar2, yvcVar, (byte) 22);
                        LaunchActivity.Q().showAsSheet(pVar2, new vh0());
                        break;
                    } else {
                        yvcVar.a(null);
                        break;
                    }
                }
            case 4:
                nx0 nx0Var = (nx0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                ee eeVar3 = (ee) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i5 = iArr[1];
                    int i6 = iArr[2];
                    int a1 = i5 > cm.a1(false) ? cm.a1(false) : i5;
                    int a12 = i6 > cm.a1(false) ? cm.a1(false) : i6;
                    File w = aqb.w(ztc.w0, "jpg");
                    gn gnVar = new gn(file, true, 0L, 0, null, null, null, 0L, ztc.w0, true, a1, a12, null, 0, true);
                    Bitmap p = gnVar.p();
                    gnVar.u();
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
                            pj4.g(e, true);
                            w = null;
                            m = aqb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            eeVar3.b(500L);
                            return;
                        }
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e5) {
                            e = e5;
                            pj4.g(e, true);
                            w = null;
                            m = aqb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                            m.k0 = i5;
                            m.l0 = i6;
                            m.z();
                            if (m.k0 <= 0) {
                            }
                            eeVar3.b(500L);
                            return;
                        }
                    } else {
                        c = 4;
                    }
                    m = aqb.o(file, w == null ? null : w.getAbsolutePath(), iArr[c]);
                    m.k0 = i5;
                    m.l0 = i6;
                    m.z();
                } else {
                    m = aqb.m(file, ((Integer) cm.M0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && ztc.h(nx0Var.Q).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        zxc zxcVar = new zxc();
                        zxcVar.a = (byte) 7;
                        zxcVar.b = (byte) -1;
                        zxcVar.l = -1;
                        di6 di6Var = new di6();
                        zxcVar.a0 = di6Var;
                        di6Var.c = str2;
                        if (str3 != null) {
                            di6Var.a |= 2;
                            di6Var.b = str3;
                        }
                        m.T0.add(zxcVar);
                    }
                    qtb.D(nx0Var.d0, ztc.w0).U(null, m);
                    eeVar3.b(500L);
                    break;
                } else {
                    eeVar3.b(500L);
                }
                break;
            case 5:
                zw1 zw1Var = (zw1) obj7;
                ug7 ug7Var = (ug7) obj5;
                bf2 bf2Var = (bf2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                cba cbaVar = (cba) obj;
                ((y56) obj6).G0 = true;
                if (!TextUtils.isEmpty(ug7Var.z)) {
                    str4 = bf2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(ug7Var.v)) {
                    str4 = bf2Var.getMessageObject().v.toString();
                }
                cm.G(zw1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                cbaVar.dismiss();
                break;
            case 6:
                zw1 zw1Var2 = (zw1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                so1 so1Var = (so1) obj4;
                String str5 = (String) obj2;
                es1 es1Var = (es1) obj;
                boolean z = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    so1Var.a(tLObject3, Boolean.valueOf(z));
                    break;
                } else {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str5;
                    es1Var.b = new yn1(zw1Var2, zw1Var2.getConnectionsManager().sendRequest(tL_contacts_resolveUsername, new al1((Object) zw1Var2, (Object) es1Var, (Object) so1Var, z, (byte) 1)), (byte) 9);
                    es1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                ug7 ug7Var2 = (ug7) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                zw1 zw1Var3 = ((jw1) obj7).a;
                ((ee) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    zw1Var3.getMessagesController().k4(groupcall.users, false);
                    zw1Var3.getMessagesController().d4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        zw1Var3.showDialog(new g53(zw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = zw1Var3.getParentActivity();
                        i = ((e) zw1Var3).currentAccount;
                        u5d.g(parentActivity, i, tL_inputGroupCallInviteMessage, ug7Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        zw1Var3.showDialog(new g53(zw1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        d51.b0(zw1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                wf5 wf5Var = (wf5) obj7;
                pd5 pd5Var = (pd5) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                rf5 rf5Var = (rf5) obj2;
                cd5 cd5Var = (cd5) obj;
                wf5Var.getClass();
                try {
                    cm.f3(new mp0((Object) wf5Var, (Object) rf5Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) wf5.r(pd5Var, tonconnectsession, str6, bArr, rf5Var.a, rf5Var.b, rf5Var.d, null, wf5Var.f.getCurrentTime()), (Object) cd5Var, (Object) pd5Var, (byte) 3));
                    break;
                } catch (Exception e6) {
                    cm.f3(new te5(cd5Var, wf5.h("prepare connect", e6), b4));
                    return;
                }
            case 9:
                wf5 wf5Var2 = (wf5) obj7;
                rf5 rf5Var2 = (rf5) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                tf5 tf5Var = (tf5) obj2;
                byte[] bArr2 = tf5Var.b;
                cd5 cd5Var2 = (cd5) obj;
                if (wf5Var2.c(rf5Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TL_wallet.tonConnectSubmitConnectResult tonconnectsubmitconnectresult = new TL_wallet.tonConnectSubmitConnectResult();
                    tonconnectsubmitconnectresult.session_id = tonconnectsession2.id;
                    tonconnectsubmitconnectresult.challenge_answer = bArr2;
                    tonconnectsubmitconnectresult.body = tf5Var.c;
                    tonconnectsubmitconnectresult.trace_id = rf5Var2.c;
                    wf5Var2.f.sendRequestTyped(tonconnectsubmitconnectresult, new tc(b4), new o((Object) wf5Var2, (Object) tf5Var, (Object) cd5Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    cd5Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                wf5 wf5Var3 = (wf5) obj7;
                pd5 pd5Var2 = (pd5) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                cd5 cd5Var3 = (cd5) obj;
                wf5Var3.getClass();
                try {
                    cm.f3(new rl7((Object) wf5Var3, str7, (Object) bArr3, (Object) cd5Var3, (Object) tonconnectsession3, (Object) wf5.t(pd5Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 12));
                    break;
                } catch (Exception e7) {
                    cd5Var3.a(wf5.h("prepare disconnect", e7));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                lg5 lg5Var = (lg5) obj5;
                mx7 mx7Var = lg5Var.a;
                jg5 jg5Var = lg5Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    d51.c0(str8);
                    lg5Var.d = false;
                    if (!lg5Var.f) {
                        lg5Var.f = true;
                        jg5Var.a();
                    }
                    if (!lg5Var.e) {
                        mx7Var.dismiss();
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
                    lg5Var.d = false;
                    if (!lg5Var.f) {
                        lg5Var.f = true;
                        jg5Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!lg5Var.e) {
                        mx7Var.dismiss();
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
                String str11 = LaunchActivity.G1;
                ((ee) obj4).dismiss();
                if (tL_error7 == null) {
                    ut6 ut6Var = new ut6();
                    ut6Var.K = str10;
                    ut6Var.L = bundle;
                    ut6Var.M = (TLRPC.TL_auth_sentCode) tLObject6;
                    ut6Var.J = (byte) 1;
                    launchActivity.t0(ut6Var);
                    break;
                } else {
                    ek.c0(launchActivity.S, tL_error7, launchActivity.N().getLastFragment(), sendconfirmphonecode, new Object[0]);
                    break;
                }
            case 13:
                dt6 dt6Var = (dt6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj2;
                yf5 yf5Var = (yf5) obj;
                if (((bk0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = new TLRPC.TL_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tL_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tL_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            dt6Var.w.getConnectionsManager().sendRequest(tL_payments_assignPlayMarketTransaction, new hp0((Object) dt6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tL_payments_canPurchaseStore, (Object) yf5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                yf5Var.run();
                break;
            case 14:
                tt6 tt6Var = (tt6) obj7;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                TLObject tLObject7 = (TLObject) obj6;
                Bundle bundle2 = (Bundle) obj5;
                String str13 = (String) obj4;
                re3 re3Var = (re3) obj2;
                TLObject tLObject8 = (TLObject) obj;
                ut6 ut6Var2 = tt6Var.k0;
                tt6Var.Q = false;
                if (tL_error8 != null) {
                    String str14 = tL_error8.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            i3 = ((e) ut6Var2).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(getpassword, new i24(tt6Var, str13, (byte) 23), 10);
                        } else if (tL_error8.text.contains("PHONE_NUMBER_INVALID")) {
                            ut6.I1(ut6Var2, str13, re3Var, false);
                        } else if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131750641, "FloodWait"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131746892, "PhoneNumberFlood"));
                        } else if (tL_error8.text.contains("PHONE_NUMBER_BANNED")) {
                            ut6.I1(ut6Var2, str13, re3Var, true);
                        } else if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131748868, null));
                        } else if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                            ut6Var2.S1(0, true, null, true);
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                        } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131750641, "FloodWait"));
                        } else if (tL_error8.code != -1000) {
                            i2 = ((e) ut6Var2).currentAccount;
                            ek.c0(i2, tL_error8, ut6Var2, tLObject8, (String) re3Var.d);
                        }
                    }
                } else if (tLObject7 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject7).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
                        if (tL_help_termsOfService != null) {
                            ut6Var2.x0 = tL_help_termsOfService;
                        }
                        ut6Var2.S1(5, true, bundle2, false);
                    } else {
                        ut6Var2.K1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    ut6Var2.y1(bundle2, (TLRPC.auth_SentCode) tLObject7, true);
                }
                if (!ut6Var2.w0) {
                    ut6Var2.G1(false, true);
                    break;
                }
                break;
            case 15:
                l47 l47Var = (l47) obj7;
                l47Var.getMessagesController().k4((ArrayList) obj6, true);
                l47Var.getMessagesController().d4((ArrayList) obj5, true);
                l47Var.r1 = false;
                l47Var.q1 = true;
                l47Var.m1 = (ArrayList) obj4;
                l47Var.n1 = (ArrayList) obj3;
                l47Var.o1 = (ArrayList) obj2;
                l47Var.p1 = (ArrayList) obj;
                l47Var.o();
                l47Var.getNotificationCenter().k(84, new Object[0]);
                l47Var.getNotificationCenter().k(85, new Object[0]);
                l47Var.getNotificationCenter().k(86, new Object[0]);
                l47Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(l47Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z2 = g31.a;
                    break;
                } else {
                    l47Var.P0(false);
                    break;
                }
            case 16:
                TLObject tLObject9 = (TLObject) obj6;
                String str15 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                qf8 qf8Var = (qf8) obj2;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) obj3;
                lu4 lu4Var = (lu4) obj;
                lg8 lg8Var = ((pf8) obj7).p.d;
                if (tLObject9 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str15);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    lg8 lg8Var2 = new lg8(6, lg8Var.H, lg8Var.N, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) lg8Var).currentAccount;
                    ((e) lg8Var2).currentAccount = i4;
                    lg8Var2.X0 = sentemailcode.length;
                    lg8Var2.i1 = lg8Var.i1;
                    lg8Var2.g1 = lg8Var.g1;
                    lg8Var2.F1 = qf8Var;
                    lg8Var.presentFragment(lg8Var2, true);
                    break;
                } else {
                    lg8Var.X1(on6.M0(2131747181, null), tL_error9.text);
                    if (lu4Var != null) {
                        lu4Var.S(tL_error9.text, str15);
                        break;
                    }
                }
                break;
            case 17:
                a();
                break;
            case 18:
                ((boolean[]) obj6)[0] = true;
                ((afb) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new fdb((boolean[]) obj3, (rvc) obj2, (yvc) obj));
                break;
            case 19:
                afb afbVar = (afb) obj7;
                List list2 = (List) obj6;
                c45 c45Var = (c45) obj5;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj4;
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) obj3;
                bk0 bk0Var = (bk0) obj2;
                Activity activity2 = (Activity) obj;
                if (list2.isEmpty()) {
                    cm.f3(new pdb(c45Var, b4));
                    break;
                } else {
                    n49 n49Var = (n49) list2.get(0);
                    j49 a = n49Var.a();
                    if (a == null) {
                        cm.f3(new pdb(c45Var, b3));
                        break;
                    } else {
                        tL_inputStorePaymentStarsGift.currency = a.c;
                        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentStarsGift;
                        ConnectionsManager.getInstance(afbVar.a).sendRequest(tL_payments_canPurchaseStore2, new lp0(n49Var, bk0Var, (rvc) c45Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list2, (byte) 4));
                        break;
                    }
                }
            case 20:
                afb afbVar2 = (afb) obj7;
                TLObject tLObject10 = (TLObject) obj6;
                ug7 ug7Var3 = (ug7) obj5;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj4;
                yvc yvcVar3 = (yvc) obj2;
                d51 d51Var = (d51) obj;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) obj3;
                if (tLObject10 instanceof TLRPC.TL_payments_paymentFormStars) {
                    afbVar2.Y(ug7Var3, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject10, yvcVar3);
                    break;
                } else {
                    yvcVar3.a(Boolean.FALSE);
                    d51Var.Q(R.raw.error, 36, on6.a0(null, null, 2131743400, tL_error10 != null ? tL_error10.text : "FAILED_GETTING_FORM")).j();
                    break;
                }
            case 21:
                whb whbVar = (whb) obj7;
                hl6[] hl6VarArr = (hl6[]) obj6;
                int[] iArr2 = (int[]) obj5;
                RectF rectF = (RectF) obj4;
                View view = (View) obj3;
                wk9 wk9Var = (wk9) obj2;
                tk9 tk9Var = (tk9) obj;
                if (whbVar.m1) {
                    hl6 hl6Var = hl6VarArr[0];
                    if (hl6Var == null) {
                        hl6Var = whbVar.I1.c(whbVar.J1);
                        hl6VarArr[0] = hl6Var;
                    }
                    if (hl6Var != null) {
                        hl6Var.setDrawStar(false);
                        hl6Var.getLocationInWindow(iArr2);
                        TextView textView = hl6Var.I;
                        mq2[] mq2VarArr = hl6Var.K;
                        if (mq2VarArr[0] != null && textView.getLayout() != null) {
                            float x = textView.getX() + textView.getPaddingLeft() + mq2VarArr[0].r;
                            float y = textView.getY() + textView.getPaddingTop() + mq2VarArr[0].s;
                            rectF.set(x, y, r1.c.getBounds().width() + x, mq2VarArr[0].c.getBounds().height() + y);
                        }
                        rectF.offset(iArr2[0], iArr2[1]);
                        break;
                    }
                } else {
                    view.getLocationInWindow(iArr2);
                    rectF.set(cm.M(4.0f) + iArr2[0] + wk9Var.b + tk9Var.w, ((tk9Var.A - cm.M(22.0f)) / 2.0f) + iArr2[1] + wk9Var.c + tk9Var.x, cm.M(26.0f) + iArr2[0] + wk9Var.b + tk9Var.w, ((cm.M(22.0f) + tk9Var.A) / 2.0f) + iArr2[1] + wk9Var.c + tk9Var.x);
                    break;
                }
                break;
            default:
                boc bocVar = (boc) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                bocVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = rmc.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                bocVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
                bocVar.O.remove((znc) obj2);
                ((ju) obj).run();
                break;
        }
    }

    public /* synthetic */ wm7(r18 r18Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = r18Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = obj;
        this.c = obj2;
        this.e = obj3;
        this.n = obj4;
    }

    public /* synthetic */ wm7(jw1 jw1Var, ee eeVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, ug7 ug7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = jw1Var;
        this.c = eeVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = ug7Var;
        this.d = tL_error;
    }

    public /* synthetic */ wm7(afb afbVar, TLObject tLObject, ug7 ug7Var, TLRPC.InputInvoice inputInvoice, yvc yvcVar, d51 d51Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 20;
        this.b = afbVar;
        this.f = tLObject;
        this.h = ug7Var;
        this.c = inputInvoice;
        this.e = yvcVar;
        this.n = d51Var;
        this.d = tL_error;
    }

    public /* synthetic */ wm7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ wm7(TLRPC.TL_error tL_error, yvc yvcVar, TLObject tLObject, ep7 ep7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, yvc yvcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = yvcVar;
        this.h = tLObject;
        this.b = ep7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = yvcVar2;
    }

    public /* synthetic */ wm7(LaunchActivity launchActivity, ee eeVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TL_account.sendConfirmPhoneCode sendconfirmphonecode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = eeVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = sendconfirmphonecode;
    }
}
