// default package

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class zo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zo0(t1a t1aVar, TLRPC.DecryptedMessage decryptedMessage, TLRPC.EncryptedChat encryptedChat, fac facVar, z77 z77Var, String str) {
        this.a = (byte) 14;
        this.e = t1aVar;
        this.b = decryptedMessage;
        this.c = encryptedChat;
        this.d = facVar;
        this.f = z77Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [int] */
    /* JADX WARN: Type inference failed for: r5v37 */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        TLRPC.Document document;
        TLRPC.Photo photo;
        byte b = this.a;
        String str = "";
        byte b2 = 4;
        final byte b3 = 1;
        final int i = 0;
        i = 0;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                pm.h3(new yd7(jxbVar, (yjf) obj5, tLObject, (gg7) obj4, (k2c) obj3, (e) obj2, (yjf) obj, (byte) 3));
                break;
            case 1:
                pm.h3(new yd7(jxbVar, (yjf) obj5, tLObject, (gg7) obj4, (k2c) obj3, (e) obj2, (yjf) obj, (byte) 2));
                break;
            case 2:
                pm.h3(new vb7((Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 5));
                break;
            case 3:
                pm.h3(new vb7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 7));
                break;
            case 4:
                pm.h3(new yd7((wu1) obj5, jxbVar, (TLObject) obj4, tLObject, (bn1) obj3, (String) obj2, (tq1) obj));
                break;
            case 5:
                pm.h3(new yd7((iu1) obj5, (bf) obj4, tLObject, (HashSet) obj3, (e2c) obj2, (z77) obj, jxbVar));
                break;
            case 6:
                String str2 = LaunchActivity.I1;
                pm.h3(new yd7((LaunchActivity) obj5, (bf) obj4, jxbVar, (String) obj3, (Bundle) obj2, tLObject, (eyd) obj));
                break;
            case 7:
                dl6 dl6Var = (dl6) obj5;
                i7c i7cVar = (i7c) obj4;
                Purchase purchase = (Purchase) obj3;
                pge pgeVar = (pge) obj2;
                tb5 tb5Var = (tb5) obj;
                if (!(tLObject instanceof g8d)) {
                    if (jxbVar != null) {
                        pm.h3(new zv5(tb5Var, (byte) 23));
                        break;
                    }
                } else {
                    g8d g8dVar = (g8d) tLObject;
                    ArrayList A0 = gg7.A0(g8dVar, z6d.class);
                    int size = A0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj6 = A0.get(i2);
                        i2++;
                        pm.h3(new dk6(dl6Var, i7cVar, (z6d) obj6, (byte) 6));
                    }
                    dl6Var.w.getMessagesController().d4(g8dVar, false);
                    wj0.h().d(purchase, pgeVar.purpose, null);
                    pm.h3(new zk6(dl6Var, b2));
                    break;
                }
                break;
            case 8:
                pm.h3(new vb7((Object) jxbVar, obj5, obj4, obj3, obj2, obj, (byte) 22));
                break;
            case 9:
                final gg7 gg7Var = (gg7) obj4;
                c1d c1dVar = (c1d) obj5;
                final zue zueVar = (zue) obj3;
                s7c s7cVar = (s7c) obj2;
                final yue yueVar = (yue) obj;
                String l = c1dVar != null ? c1dVar.title : zueVar.l();
                int lastIndexOf = l.lastIndexOf(".attheme");
                if (lastIndexOf > 0) {
                    l = l.substring(0, lastIndexOf);
                }
                if (tLObject == null) {
                    pm.h3(new dk6(gg7Var, zueVar, yueVar, (byte) 26));
                    break;
                } else {
                    TLRPC.Document document2 = (TLRPC.Document) tLObject;
                    d1c d1cVar = new d1c(i);
                    d1cVar.access_hash = document2.access_hash;
                    d1cVar.id = document2.id;
                    d1cVar.file_reference = document2.file_reference;
                    if (c1dVar != null && c1dVar.creator) {
                        jzd jzdVar = new jzd();
                        t7c t7cVar = new t7c();
                        t7cVar.id = c1dVar.id;
                        t7cVar.access_hash = c1dVar.access_hash;
                        jzdVar.theme = t7cVar;
                        jzdVar.slug = c1dVar.slug;
                        jzdVar.title = l;
                        jzdVar.document = d1cVar;
                        if (s7cVar != null) {
                            ArrayList<s7c> arrayList = new ArrayList<>();
                            jzdVar.settings = arrayList;
                            arrayList.add(s7cVar);
                        }
                        jzdVar.format = "android";
                        gg7Var.getConnectionsManager().sendRequest(jzdVar, new RequestDelegate() { // from class: jc7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, jxb jxbVar2) {
                                switch (b3) {
                                    case 0:
                                        final byte b4 = 0;
                                        final gg7 gg7Var2 = gg7Var;
                                        final zue zueVar2 = zueVar;
                                        final yue yueVar2 = yueVar;
                                        pm.h3(new Runnable() { // from class: jd7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b5 = b4;
                                                yue yueVar3 = yueVar2;
                                                zue zueVar3 = zueVar2;
                                                TLObject tLObject3 = tLObject2;
                                                gg7 gg7Var3 = gg7Var2;
                                                switch (b5) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof c1d)) {
                                                            gg7Var3.getNotificationCenter().k(ws7.O2, zueVar3, yueVar3);
                                                            break;
                                                        } else {
                                                            ave.I1(zueVar3, yueVar3, (c1d) tLObject3, gg7Var3.currentAccount, false);
                                                            gg7Var3.l2(zueVar3, yueVar3, zueVar3 == ave.J);
                                                            gg7Var3.getNotificationCenter().k(ws7.N2, zueVar3, yueVar3);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof c1d)) {
                                                            gg7Var3.getNotificationCenter().k(ws7.O2, zueVar3, yueVar3);
                                                            break;
                                                        } else {
                                                            ave.I1(zueVar3, yueVar3, (c1d) tLObject3, gg7Var3.currentAccount, false);
                                                            gg7Var3.getNotificationCenter().k(ws7.N2, zueVar3, yueVar3);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b5 = 1;
                                        final gg7 gg7Var3 = gg7Var;
                                        final zue zueVar3 = zueVar;
                                        final yue yueVar3 = yueVar;
                                        pm.h3(new Runnable() { // from class: jd7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b5;
                                                yue yueVar32 = yueVar3;
                                                zue zueVar32 = zueVar3;
                                                TLObject tLObject3 = tLObject2;
                                                gg7 gg7Var32 = gg7Var3;
                                                switch (b52) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof c1d)) {
                                                            gg7Var32.getNotificationCenter().k(ws7.O2, zueVar32, yueVar32);
                                                            break;
                                                        } else {
                                                            ave.I1(zueVar32, yueVar32, (c1d) tLObject3, gg7Var32.currentAccount, false);
                                                            gg7Var32.l2(zueVar32, yueVar32, zueVar32 == ave.J);
                                                            gg7Var32.getNotificationCenter().k(ws7.N2, zueVar32, yueVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof c1d)) {
                                                            gg7Var32.getNotificationCenter().k(ws7.O2, zueVar32, yueVar32);
                                                            break;
                                                        } else {
                                                            ave.I1(zueVar32, yueVar32, (c1d) tLObject3, gg7Var32.currentAccount, false);
                                                            gg7Var32.getNotificationCenter().k(ws7.N2, zueVar32, yueVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        yvd yvdVar = new yvd();
                        yvdVar.document = d1cVar;
                        if (c1dVar != null && !TextUtils.isEmpty(c1dVar.slug)) {
                            str = c1dVar.slug;
                        }
                        yvdVar.slug = str;
                        yvdVar.title = l;
                        if (s7cVar != null) {
                            ArrayList<s7c> arrayList2 = new ArrayList<>();
                            yvdVar.settings = arrayList2;
                            arrayList2.add(s7cVar);
                        }
                        gg7Var.getConnectionsManager().sendRequest(yvdVar, new RequestDelegate() { // from class: jc7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, jxb jxbVar2) {
                                switch (i) {
                                    case 0:
                                        final byte b4 = 0;
                                        final gg7 gg7Var2 = gg7Var;
                                        final zue zueVar2 = zueVar;
                                        final yue yueVar2 = yueVar;
                                        pm.h3(new Runnable() { // from class: jd7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b4;
                                                yue yueVar32 = yueVar2;
                                                zue zueVar32 = zueVar2;
                                                TLObject tLObject3 = tLObject2;
                                                gg7 gg7Var32 = gg7Var2;
                                                switch (b52) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof c1d)) {
                                                            gg7Var32.getNotificationCenter().k(ws7.O2, zueVar32, yueVar32);
                                                            break;
                                                        } else {
                                                            ave.I1(zueVar32, yueVar32, (c1d) tLObject3, gg7Var32.currentAccount, false);
                                                            gg7Var32.l2(zueVar32, yueVar32, zueVar32 == ave.J);
                                                            gg7Var32.getNotificationCenter().k(ws7.N2, zueVar32, yueVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof c1d)) {
                                                            gg7Var32.getNotificationCenter().k(ws7.O2, zueVar32, yueVar32);
                                                            break;
                                                        } else {
                                                            ave.I1(zueVar32, yueVar32, (c1d) tLObject3, gg7Var32.currentAccount, false);
                                                            gg7Var32.getNotificationCenter().k(ws7.N2, zueVar32, yueVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b5 = 1;
                                        final gg7 gg7Var3 = gg7Var;
                                        final zue zueVar3 = zueVar;
                                        final yue yueVar3 = yueVar;
                                        pm.h3(new Runnable() { // from class: jd7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b5;
                                                yue yueVar32 = yueVar3;
                                                zue zueVar32 = zueVar3;
                                                TLObject tLObject3 = tLObject2;
                                                gg7 gg7Var32 = gg7Var3;
                                                switch (b52) {
                                                    case 0:
                                                        if (!(tLObject3 instanceof c1d)) {
                                                            gg7Var32.getNotificationCenter().k(ws7.O2, zueVar32, yueVar32);
                                                            break;
                                                        } else {
                                                            ave.I1(zueVar32, yueVar32, (c1d) tLObject3, gg7Var32.currentAccount, false);
                                                            gg7Var32.l2(zueVar32, yueVar32, zueVar32 == ave.J);
                                                            gg7Var32.getNotificationCenter().k(ws7.N2, zueVar32, yueVar32);
                                                            break;
                                                        }
                                                    default:
                                                        if (!(tLObject3 instanceof c1d)) {
                                                            gg7Var32.getNotificationCenter().k(ws7.O2, zueVar32, yueVar32);
                                                            break;
                                                        } else {
                                                            ave.I1(zueVar32, yueVar32, (c1d) tLObject3, gg7Var32.currentAccount, false);
                                                            gg7Var32.getNotificationCenter().k(ws7.N2, zueVar32, yueVar32);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
                break;
            case 10:
                gg7 gg7Var2 = (gg7) obj4;
                bf bfVar = (bf) obj5;
                uq1 uq1Var = (uq1) obj3;
                e eVar = (e) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null) {
                    pm.h3(new vb7((Object) gg7Var2, (Object) bfVar, (Object) uq1Var, (Object) tLObject, (Object) eVar, (Object) bundle, (byte) 23));
                    break;
                }
                break;
            case 11:
                pm.h3(new vb7(obj5, obj4, obj3, (String) obj2, tLObject, obj, (byte) 25));
                break;
            case 12:
                pm.h3(new yd7((h68) obj5, tLObject, (String) obj4, (duc) obj3, (a01) obj2, jxbVar, (nw3) obj));
                break;
            case 13:
                t1a t1aVar = (t1a) obj5;
                Activity activity = (Activity) obj4;
                bf bfVar2 = (bf) obj3;
                byte[] bArr = (byte[]) obj2;
                s8d s8dVar = (s8d) obj;
                if (jxbVar != null) {
                    t1aVar.f.clear();
                    pm.h3(new q1a(t1aVar, activity, bfVar2, b3));
                    break;
                } else {
                    pm.h3(new kx9(t1aVar, activity, bfVar2, tLObject, bArr, s8dVar, (byte) 2));
                    break;
                }
            case 14:
                t1a t1aVar2 = (t1a) obj5;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj4;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj3;
                fac facVar = (fac) obj2;
                z77 z77Var = (z77) obj;
                if (jxbVar == null && (decryptedMessage.action instanceof TLRPC.TL_decryptedMessageActionNotifyLayer)) {
                    TLRPC.EncryptedChat c1 = t1aVar2.getMessagesController().c1(Integer.valueOf(encryptedChat.id));
                    TLRPC.EncryptedChat encryptedChat2 = c1 == null ? encryptedChat : c1;
                    byte[] bArr2 = encryptedChat2.key_hash;
                    if (bArr2 == null) {
                        byte[] bArr3 = encryptedChat2.auth_key;
                        Typeface typeface = pm.a;
                        byte[] bArr4 = new byte[16];
                        System.arraycopy(Utilities.n(bArr3), 0, bArr4, 0, 16);
                        encryptedChat2.key_hash = bArr4;
                        bArr2 = bArr4;
                    }
                    if (bArr2.length == 16) {
                        try {
                            byte[] o = Utilities.o(r0.length, encryptedChat.auth_key, 0);
                            byte[] bArr5 = new byte[36];
                            System.arraycopy(encryptedChat.key_hash, 0, bArr5, 0, 16);
                            System.arraycopy(o, 0, bArr5, 16, 20);
                            encryptedChat2.key_hash = bArr5;
                            t1aVar2.getMessagesStorage().c2(encryptedChat2);
                        } catch (Throwable th) {
                            qe4.g(th, true);
                        }
                    }
                    t1aVar2.a.remove(Integer.valueOf(encryptedChat2.id));
                    int i3 = encryptedChat2.layer;
                    Typeface typeface2 = pm.a;
                    encryptedChat2.layer = (i3 & (-65536)) | ws7.g2;
                    wi7 messagesStorage = t1aVar2.getMessagesStorage();
                    messagesStorage.a.b(new ug7(messagesStorage, encryptedChat2, (byte) 2));
                }
                if (jxbVar != null) {
                    t1aVar2.getMessagesStorage().S0(0, facVar);
                    pm.h3(new cj9(t1aVar2, facVar, (byte) 27));
                    break;
                } else {
                    String str3 = facVar.attachPath;
                    xod xodVar = (xod) tLObject;
                    gac gacVar = facVar.action;
                    if (gacVar instanceof TLRPC.TL_messageEncryptedAction) {
                        TLRPC.DecryptedMessageAction decryptedMessageAction = gacVar.encryptedAction;
                        if ((decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) || (decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                            facVar.date = xodVar.date;
                        }
                    }
                    if (z77Var != null) {
                        ywb ywbVar = xodVar.file;
                        if (ywbVar instanceof zwb) {
                            fac facVar2 = z77Var.k;
                            mfc mfcVar = facVar2.media;
                            if ((mfcVar instanceof fgc) && (photo = mfcVar.photo) != null) {
                                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) c50.g(1, photo.sizes);
                                String str4 = photoSize.location.volume_id + "_" + photoSize.location.local_id;
                                TLRPC.TL_fileEncryptedLocation tL_fileEncryptedLocation = new TLRPC.TL_fileEncryptedLocation();
                                photoSize.location = tL_fileEncryptedLocation;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia = decryptedMessage.media;
                                tL_fileEncryptedLocation.key = decryptedMessageMedia.key;
                                tL_fileEncryptedLocation.iv = decryptedMessageMedia.iv;
                                tL_fileEncryptedLocation.dc_id = ywbVar.dc_id;
                                tL_fileEncryptedLocation.volume_id = ywbVar.id;
                                tL_fileEncryptedLocation.secret = ywbVar.access_hash;
                                tL_fileEncryptedLocation.local_id = ywbVar.key_fingerprint;
                                String str5 = photoSize.location.volume_id + "_" + photoSize.location.local_id;
                                File file = new File(le4.B(4), str4.concat(".jpg"));
                                t1aVar2.getFileLoader().getClass();
                                file.renameTo(le4.L(photoSize));
                                sq5.z().O(str4, str5, tq5.j(photoSize, facVar2.media.photo), true);
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(facVar2);
                                t1aVar2.getMessagesStorage().p1(arrayList3, false, true, false, 0, false, 0, 0L);
                            } else if ((mfcVar instanceof rfc) && (document = mfcVar.document) != null) {
                                mfcVar.document = new TLRPC.TL_documentEncrypted();
                                TLRPC.Document document3 = facVar2.media.document;
                                document3.id = ywbVar.id;
                                document3.access_hash = ywbVar.access_hash;
                                document3.date = document.date;
                                document3.attributes = document.attributes;
                                document3.mime_type = document.mime_type;
                                document3.size = ywbVar.size;
                                TLRPC.DecryptedMessageMedia decryptedMessageMedia2 = decryptedMessage.media;
                                document3.key = decryptedMessageMedia2.key;
                                document3.iv = decryptedMessageMedia2.iv;
                                ArrayList<TLRPC.PhotoSize> arrayList4 = document.thumbs;
                                document3.thumbs = arrayList4;
                                document3.dc_id = ywbVar.dc_id;
                                if (arrayList4.isEmpty()) {
                                    TLRPC.TL_photoSizeEmpty tL_photoSizeEmpty = new TLRPC.TL_photoSizeEmpty();
                                    tL_photoSizeEmpty.type = "s";
                                    facVar2.media.document.thumbs.add(tL_photoSizeEmpty);
                                }
                                String str6 = facVar2.attachPath;
                                if (str6 != null && str6.startsWith(le4.B(4).getAbsolutePath())) {
                                    File file2 = new File(facVar2.attachPath);
                                    le4 fileLoader = t1aVar2.getFileLoader();
                                    TLRPC.Document document4 = facVar2.media.document;
                                    fileLoader.getClass();
                                    if (file2.renameTo(le4.L(document4))) {
                                        z77Var.z0 = z77Var.y0;
                                        z77Var.y0 = false;
                                        facVar2.attachPath = "";
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(facVar2);
                                t1aVar2.getMessagesStorage().p1(arrayList5, false, true, false, 0, false, 0, 0L);
                            }
                            i = z77Var.t1();
                        }
                    }
                    t1aVar2.getMessagesStorage().a.b(new l76((Object) t1aVar2, (Object) facVar, (Object) xodVar, i, (byte) 28));
                    break;
                }
                break;
            case 15:
                pm.h3(new kx9((y5a) obj5, jxbVar, (t0c) obj4, (s8d) obj3, (TwoStepVerificationActivity) obj2, (j2e) obj, (byte) 3));
                break;
            case 16:
                pm.h3(new kx9((hba) obj5, tLObject, (v2c) obj4, (waa) obj3, (String) obj2, (z77) obj, (byte) 6));
                break;
            case 17:
                pm.h3(new yd7((l0b) obj5, tLObject, (z77) obj4, (g2c) obj3, (yjf) obj2, (j41) obj, jxbVar));
                break;
            case 18:
                pm.h3(new kx9((l7b) obj5, tLObject, (EditTextBoldCursor) obj4, (TextView) obj3, (TextView) obj2, (int[]) obj, (byte) 14));
                break;
            default:
                pm.h3(new kx9((int[]) obj5, tLObject, (gg7) obj4, (s8d[]) obj3, (y5g) obj2, (j52) obj, (byte) 19));
                break;
        }
    }

    public /* synthetic */ zo0(gg7 gg7Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.e = obj;
        this.c = obj2;
        this.d = obj3;
        this.f = obj4;
    }

    public /* synthetic */ zo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
