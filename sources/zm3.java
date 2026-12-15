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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                        am7.a0(i3).q1(messages_messages.users, messages_messages.chats, true, true);
                        mj7.s1(i3).k4(messages_messages.users, false);
                        mj7.s1(i3).d4(messages_messages.chats, false);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            TLRPC.Message message = arrayList3.get(i4);
                            i4++;
                            bb7 bb7Var = new bb7(i3, message, false, true);
                            bb7Var.O5(fn3Var.h0, true);
                            arrayList2.add(bb7Var);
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
                        am7.a0(i5).q1(messages_messages2.users, messages_messages2.chats, true, true);
                        mj7.s1(i5).k4(messages_messages2.users, false);
                        mj7.s1(i5).d4(messages_messages2.chats, false);
                        ArrayList<TLRPC.Message> arrayList5 = messages_messages2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            TLRPC.Message message2 = arrayList5.get(i6);
                            i6++;
                            bb7 bb7Var2 = new bb7(i5, message2, false, true);
                            bb7Var2.O5(hn3Var.e0, true);
                            arrayList4.add(bb7Var2);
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
                final v47 v47Var = (v47) obj3;
                final u47 u47Var = (u47) obj;
                v47Var.j0((w47) obj2, new u47() { // from class: o47
                    @Override // u47
                    public final void a(b37 b37Var) {
                        u47 u47Var2 = u47Var;
                        v47 v47Var2 = v47.this;
                        e47 e47Var = v47Var2.j;
                        w37 w37Var = v47Var2.g;
                        int i7 = i2;
                        if (!w37Var.Z(b37Var, i7)) {
                            if (i7 == 1) {
                                e47Var.t();
                                if (e47Var.t.s()) {
                                    return;
                                }
                                lqd.f("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        uuf uufVar = e47Var.e;
                        e47Var.q(b37Var);
                        uufVar.getClass();
                        try {
                            u47Var2.a(b37Var);
                        } catch (RemoteException e) {
                            lqd.g("MediaSessionLegacyStub", "Exception in " + b37Var, e);
                        }
                        if (z) {
                            to8 to8Var = new to8();
                            to8Var.a.b(i7);
                            to8Var.b();
                            e47Var.n(b37Var);
                        }
                    }
                });
                break;
            case 3:
                mj7 mj7Var = (mj7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                final ao1 ao1Var = (ao1) obj;
                LongSparseIntArray longSparseIntArray = mj7Var.u0;
                uo6 uo6Var = mj7Var.t0;
                ArrayList arrayList6 = (ArrayList) uo6Var.f(chat.id);
                uo6 uo6Var2 = mj7Var.v0;
                ArrayList arrayList7 = (ArrayList) uo6Var2.f(chat.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    uo6Var.e(chat.id);
                    if (chat.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        uo6Var2.e(chat.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        uo6Var.k(chat.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (mj7Var.s0.indexOfKey(chat.id) < 0) {
                        if (ao1Var != null) {
                            bm.f3(new Runnable() { // from class: ei7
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
                        mj7Var.J0(chat.id, 3, 0L, null);
                    } else if (ao1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        bm.f3(new Runnable() { // from class: ei7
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
                            uo6Var2.k(chat.id, arrayList7);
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
                c68 c68Var = (c68) obj3;
                iw5 iw5Var = (iw5) obj;
                c68Var.d((aa8) obj2, i2, z ? c68Var.h : null);
                if (z) {
                    c68Var.h = null;
                }
                if (iw5Var != null) {
                    iw5Var.run();
                    break;
                }
                break;
            case 5:
                rga rgaVar = (rga) obj3;
                TLObject tLObject3 = (TLObject) obj;
                dga dgaVar = (dga) obj2;
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = dgaVar.j;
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
                    TLObject tLObject4 = dgaVar.c;
                    if (tLObject4 instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TL_ephemeral.TL_sendMessage) {
                        ((TL_ephemeral.TL_sendMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    } else if (tLObject4 instanceof TLRPC.TL_messages_addPollAnswer) {
                        ((TLRPC.TL_messages_addPollAnswer) tLObject4).answer.input_media = tL_inputMediaUploadedPhoto;
                    } else {
                        ((TLRPC.TL_messages_editMessage) tLObject4).media = tL_inputMediaUploadedPhoto;
                    }
                    rgaVar.M(tLObject4, dgaVar.m, dgaVar.f, dgaVar, dgaVar.K, null, dgaVar.H);
                    break;
                } else {
                    dgaVar.c();
                    break;
                }
            case 6:
                v6b v6bVar = (v6b) obj3;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList8 = v6bVar.l;
                int i7 = v6bVar.a;
                if (((int[]) obj2)[0] == v6bVar.m) {
                    v6bVar.i = false;
                    v6bVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        mj7 s1 = mj7.s1(i7);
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
                        mj7.s1(i7).d4(tL_payments_savedStarGifts.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(tL_payments_savedStarGifts.gifts);
                        v6bVar.k = tL_payments_savedStarGifts.next_offset;
                        v6bVar.n = tL_payments_savedStarGifts.count;
                        v6bVar.h = (tL_payments_savedStarGifts.flags & i) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        v6bVar.j = arrayList8.size() > v6bVar.n || v6bVar.k == null;
                    } else {
                        i = 2;
                        v6bVar.j = true;
                    }
                    sv7 f = sv7.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(v6bVar.b);
                    objArr[1] = v6bVar;
                    f.k(sv7.J3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = glc.h(i2).d0;
                    if (str == null) {
                        qy6.d0(i2).E();
                        break;
                    }
                } else {
                    str = glc.h(i2).c0;
                    if (str == null) {
                        qy6.d0(i2).B();
                        break;
                    }
                }
                TLRPC.TL_messages_stickerSet q0 = qy6.d0(i2).q0(str);
                if (q0 == null) {
                    q0 = qy6.d0(i2).o0(str);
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
                    imageReceiver.h1 = new a09(zArr, (byte) 16);
                    lqb f2 = ls3.f(document, eyb.U6, 0.3f, null);
                    TLRPC.PhotoSize x = xf4.x(document.thumbs, sv7.p2, true, null, true);
                    imageReceiver.M(0);
                    imageReceiver.Z(tt5.b(document), "160_160_nr", tt5.c(x, document), "160_160", f2, document.size, "tgs", q0, 1);
                    break;
                } else {
                    qy6.d0(i2).e1(str, false, q0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                g82 g82Var = (g82) obj;
                l6d[] l6dVarArr = l6d.f;
                l6d l6dVar = l6dVarArr[i2];
                if (l6dVar == null) {
                    l6dVar = new l6d(i2);
                    l6dVarArr[i2] = l6dVar;
                }
                l6dVar.d(str3, this.d, wallPaper.document, wallPaper, g82Var);
                break;
        }
    }

    public /* synthetic */ zm3(v47 v47Var, w47 w47Var, int i, u47 u47Var, boolean z) {
        this.a = (byte) 2;
        this.f = v47Var;
        this.c = w47Var;
        this.b = i;
        this.e = u47Var;
        this.d = z;
    }

    public /* synthetic */ zm3(mj7 mj7Var, TLRPC.Chat chat, boolean z, int i, ao1 ao1Var) {
        this.a = (byte) 3;
        this.f = mj7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = ao1Var;
    }

    public /* synthetic */ zm3(c68 c68Var, aa8 aa8Var, int i, boolean z, iw5 iw5Var) {
        this.a = (byte) 4;
        this.f = c68Var;
        this.c = aa8Var;
        this.b = i;
        this.d = z;
        this.e = iw5Var;
    }

    public /* synthetic */ zm3(rga rgaVar, TLObject tLObject, dga dgaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = rgaVar;
        this.e = tLObject;
        this.c = dgaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ zm3(v6b v6bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = v6bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ zm3(tjc tjcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = tjcVar;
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
