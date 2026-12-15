// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zm3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, g82 g82Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = g82Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0289, code lost:
    
        if (r2.isEmpty() != false) goto L122;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList<TLRPC.User> arrayList;
        String str;
        TLRPC.Document document;
        byte b = this.a;
        final byte b2 = 0;
        char c = 1;
        final boolean z = this.d;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.f;
        final int i2 = this.b;
        switch (b) {
            case 0:
                fn3 fn3Var = (fn3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = fn3Var.W;
                int i3 = fn3Var.Q;
                if (i2 == fn3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, fn3Var.h0)) {
                    fn3Var.c0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                        zl7.a0(i3).q1(messages_messages.users, messages_messages.chats, true, true);
                        lj7.s1(i3).k4(messages_messages.users, false);
                        lj7.s1(i3).d4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            ab7 ab7Var = new ab7(i3, message, false, true);
                            ab7Var.O5(fn3Var.h0, true);
                            arrayList2.add(ab7Var);
                        }
                        fn3Var.e0 = messages_messages instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList2.size();
                        fn3Var.f0 = messages_messages.next_rate;
                    }
                    fn3Var.O(true);
                    break;
                }
                break;
            case 1:
                hn3 hn3Var = (hn3) obj3;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = hn3Var.S;
                int i5 = hn3Var.Q;
                if (i2 == hn3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, hn3Var.e0)) {
                    hn3Var.Z = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        zl7.a0(i5).q1(messages_messages2.users, messages_messages2.chats, true, true);
                        lj7.s1(i5).k4(messages_messages2.users, false);
                        lj7.s1(i5).d4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = messages_messages2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            ab7 ab7Var2 = new ab7(i5, message2, false, true);
                            ab7Var2.O5(hn3Var.e0, true);
                            arrayList4.add(ab7Var2);
                        }
                        hn3Var.b0 = messages_messages2 instanceof TLRPC.TL_messages_messagesSlice;
                        arrayList4.size();
                        hn3Var.c0 = messages_messages2.next_rate;
                    }
                    hn3Var.O(true);
                    break;
                }
                break;
            case 2:
                final u47 u47Var = (u47) obj3;
                final t47 t47Var = (t47) obj;
                u47Var.j0((v47) obj2, new t47() { // from class: n47
                    @Override // t47
                    public final void a(a37 a37Var) {
                        t47 t47Var2 = t47Var;
                        u47 u47Var2 = u47.this;
                        d47 d47Var = u47Var2.j;
                        v37 v37Var = u47Var2.g;
                        int i7 = i2;
                        if (!v37Var.Z(a37Var, i7)) {
                            if (i7 == 1) {
                                d47Var.t();
                                if (d47Var.t.s()) {
                                    return;
                                }
                                jqd.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        suf sufVar = d47Var.e;
                        d47Var.q(a37Var);
                        sufVar.getClass();
                        try {
                            t47Var2.a(a37Var);
                        } catch (RemoteException e) {
                            jqd.g("MediaSessionLegacyStub", "Exception in " + a37Var, e);
                        }
                        if (z) {
                            so8 so8Var = new so8();
                            so8Var.a.b(i7);
                            so8Var.b();
                            d47Var.n(a37Var);
                        }
                    }
                });
                break;
            case 3:
                lj7 lj7Var = (lj7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final ao1 ao1Var = (ao1) obj;
                LongSparseIntArray longSparseIntArray = lj7Var.u0;
                to6 to6Var = lj7Var.t0;
                ArrayList arrayList6 = (ArrayList) to6Var.f(chat.id);
                to6 to6Var2 = lj7Var.v0;
                ArrayList arrayList7 = (ArrayList) to6Var2.f(chat.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    to6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        to6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        to6Var.k(chat.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (lj7Var.s0.indexOfKey(chat.id) < 0) {
                        if (ao1Var != null) {
                            bm.f3(new Runnable() { // from class: di7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    ao1 ao1Var2 = ao1Var;
                                    switch (b3) {
                                        case 0:
                                            ao1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            ao1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        lj7Var.J0(chat.id, 3, 0L, null);
                    } else if (ao1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        bm.f3(new Runnable() { // from class: di7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                ao1 ao1Var2 = ao1Var;
                                switch (b3) {
                                    case 0:
                                        ao1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        ao1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (chat.megagroup && !chat.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            to6Var2.k(chat.id, arrayList7);
                        }
                        if (!arrayList7.contains(Integer.valueOf(i2))) {
                            arrayList7.add(Integer.valueOf(i2));
                        }
                        if (longSparseIntArray.indexOfKey(chat.id) < 0) {
                            longSparseIntArray.put(chat.id, 0);
                            break;
                        }
                    }
                }
                break;
            case 4:
                b68 b68Var = (b68) obj3;
                hw5 hw5Var = (hw5) obj;
                b68Var.d((z98) obj2, i2, z ? b68Var.h : null);
                if (z) {
                    b68Var.h = null;
                }
                if (hw5Var != null) {
                    hw5Var.run();
                    break;
                }
                break;
            case 5:
                qga qgaVar = (qga) obj3;
                TLObject tLObject3 = (TLObject) obj;
                cga cgaVar = (cga) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = cgaVar.j;
                    tL_inputMediaUploadedPhoto.spoiler = z;
                    if (i2 != 0) {
                        tL_inputMediaUploadedPhoto.ttl_seconds = i2;
                        tL_inputMediaUploadedPhoto.flags |= 2;
                    }
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputMediaUploadedPhoto.video = tL_inputDocument;
                    TLRPC.Document document2 = tL_messageMediaDocument.document;
                    tL_inputDocument.id = document2.id;
                    tL_inputDocument.access_hash = document2.access_hash;
                    tL_inputDocument.file_reference = document2.file_reference;
                    TLObject tLObject4 = cgaVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    qgaVar.M(tLObject4, cgaVar.m, cgaVar.f, cgaVar, cgaVar.K, null, cgaVar.H);
                    break;
                } else {
                    cgaVar.c();
                    break;
                }
            case 6:
                u6b u6bVar = (u6b) obj3;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList8 = u6bVar.l;
                int i7 = u6bVar.a;
                if (((int[]) obj2)[0] == u6bVar.m) {
                    u6bVar.i = false;
                    u6bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        lj7 s1 = lj7.s1(i7);
                        ArrayList<TLRPC.User> arrayList9 = tL_payments_savedStarGifts.users;
                        if (arrayList9 == null || (i2 != -1 && i2 == s1.A4)) {
                            i = 2;
                        } else {
                            long e = s1.getUserConfig().e();
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    TLRPC.User user = arrayList9.get(i8);
                                    if (user != null) {
                                        i = 2;
                                        if (user.id == e) {
                                            arrayList = new ArrayList<>(arrayList9);
                                            arrayList.remove(i8);
                                        }
                                    }
                                    i8++;
                                } else {
                                    i = 2;
                                    arrayList = null;
                                }
                            }
                            if (arrayList != null) {
                                arrayList9 = arrayList;
                            }
                        }
                        s1.k4(arrayList9, false);
                        lj7.s1(i7).d4(tL_payments_savedStarGifts.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(tL_payments_savedStarGifts.gifts);
                        u6bVar.k = tL_payments_savedStarGifts.next_offset;
                        u6bVar.n = tL_payments_savedStarGifts.count;
                        u6bVar.h = (tL_payments_savedStarGifts.flags & i) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        u6bVar.j = arrayList8.size() > u6bVar.n || u6bVar.k == null;
                    } else {
                        i = 2;
                        u6bVar.j = true;
                    }
                    rv7 f = rv7.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(u6bVar.b);
                    objArr[1] = u6bVar;
                    f.k(rv7.J3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = dlc.h(i2).d0;
                    if (str == null) {
                        py6.d0(i2).E();
                        break;
                    }
                } else {
                    str = dlc.h(i2).c0;
                    if (str == null) {
                        py6.d0(i2).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = py6.d0(i2).q0(str);
                if (q0 == null) {
                    q0 = py6.d0(i2).o0(str);
                }
                if (q0 != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < q0.packs.size()) {
                            TLRPC.TL_stickerPack tL_stickerPack = q0.packs.get(i9);
                            if (!TextUtils.equals(tL_stickerPack.emoticon, str2) || tL_stickerPack.documents.isEmpty()) {
                                i9++;
                            } else {
                                long longValue = tL_stickerPack.documents.get(0).longValue();
                                for (int i10 = 0; i10 < q0.documents.size(); i10++) {
                                    document = q0.documents.get(i10);
                                    if (document == null || document.id != longValue) {
                                    }
                                }
                            }
                        }
                    }
                    document = null;
                    if (document == null && !q0.documents.isEmpty()) {
                        document = q0.documents.get(0);
                    }
                } else {
                    document = null;
                }
                if (document != null) {
                    imageReceiver.v0 = true;
                    imageReceiver.h1 = new zz8(zArr, (byte) 16);
                    hqb f2 = ks3.f(document, cyb.U6, 0.3f, null);
                    TLRPC.PhotoSize x = wf4.x(document.thumbs, rv7.p2, true, null, true);
                    imageReceiver.M(0);
                    imageReceiver.Z(st5.b(document), "160_160_nr", st5.c(x, document), "160_160", f2, document.size, "tgs", q0, 1);
                    break;
                } else {
                    py6.d0(i2).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                g82 g82Var = (g82) obj;
                j6d[] j6dVarArr = j6d.f;
                j6d j6dVar = j6dVarArr[i2];
                if (j6dVar == null) {
                    j6dVar = new j6d(i2);
                    j6dVarArr[i2] = j6dVar;
                }
                j6dVar.d(str3, this.d, wallPaper.document, wallPaper, g82Var);
                break;
        }
    }

    public /* synthetic */ zm3(u47 u47Var, v47 v47Var, int i, t47 t47Var, boolean z) {
        this.a = (byte) 2;
        this.f = u47Var;
        this.c = v47Var;
        this.b = i;
        this.e = t47Var;
        this.d = z;
    }

    public /* synthetic */ zm3(lj7 lj7Var, TLRPC.Chat chat, boolean z, int i, ao1 ao1Var) {
        this.a = (byte) 3;
        this.f = lj7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = ao1Var;
    }

    public /* synthetic */ zm3(b68 b68Var, z98 z98Var, int i, boolean z, hw5 hw5Var) {
        this.a = (byte) 4;
        this.f = b68Var;
        this.c = z98Var;
        this.b = i;
        this.d = z;
        this.e = hw5Var;
    }

    public /* synthetic */ zm3(qga qgaVar, TLObject tLObject, cga cgaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = qgaVar;
        this.e = tLObject;
        this.c = cgaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ zm3(u6b u6bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = u6bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ zm3(rjc rjcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = rjcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ zm3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
