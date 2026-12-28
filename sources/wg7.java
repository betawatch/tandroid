// default package

import android.graphics.Typeface;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wg7 implements Runnable {
    public final /* synthetic */ gj7 a;
    public final /* synthetic */ fbd b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ fbd d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ Runnable r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wg7(gj7 gj7Var, fbd fbdVar, ArrayList arrayList, fbd fbdVar2, int i, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, Runnable runnable) {
        this.a = gj7Var;
        this.b = fbdVar;
        this.c = arrayList;
        this.d = fbdVar2;
        this.e = i;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = arrayList4;
        this.r = runnable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b7, code lost:
    
        if (r10 != (-r5.id)) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d5, code lost:
    
        r6 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d3, code lost:
    
        if (r5.migrated_to != null) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fe  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        fbd fbdVar;
        SparseArray sparseArray;
        qzc qzcVar;
        int i;
        tub tubVar;
        Integer num;
        Integer num2;
        ArrayList arrayList;
        TLRPC.Message message;
        int i2;
        ArrayList arrayList2;
        int i3;
        ArrayList arrayList3;
        long E0;
        final gj7 gj7Var = this.a;
        ConcurrentHashMap concurrentHashMap = gj7Var.V;
        ConcurrentHashMap concurrentHashMap2 = gj7Var.U;
        final xo6 xo6Var = new xo6();
        final xo6 xo6Var2 = new xo6();
        xo6 xo6Var3 = new xo6();
        xo6 xo6Var4 = new xo6();
        Integer num3 = 0;
        int i4 = 0;
        while (true) {
            fbdVar = this.b;
            if (i4 >= fbdVar.users.size()) {
                break;
            }
            qzc qzcVar2 = fbdVar.users.get(i4);
            xo6Var3.k(qzcVar2.id, qzcVar2);
            i4++;
        }
        for (int i5 = 0; i5 < fbdVar.chats.size(); i5++) {
            tub tubVar2 = fbdVar.chats.get(i5);
            xo6Var4.k(tubVar2.id, tubVar2);
        }
        ArrayList arrayList4 = this.c;
        if (arrayList4 != null) {
            sparseArray = new SparseArray();
            int size = arrayList4.size();
            for (int i6 = 0; i6 < size; i6++) {
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) arrayList4.get(i6);
                sparseArray.put(encryptedChat.id, encryptedChat);
            }
        } else {
            sparseArray = null;
        }
        SparseArray sparseArray2 = sparseArray;
        ArrayList arrayList5 = new ArrayList();
        int i7 = 0;
        while (i7 < fbdVar.messages.size()) {
            TLRPC.Message message2 = fbdVar.messages.get(i7);
            cic cicVar = message2.peer_id;
            Integer num4 = num3;
            ArrayList arrayList6 = arrayList4;
            long j = cicVar.channel_id;
            if (j != 0) {
                tub tubVar3 = (tub) xo6Var4.f(j);
                if (tubVar3 == null || !tubVar3.left) {
                    arrayList2 = arrayList5;
                    i3 = i7;
                } else {
                    arrayList3 = arrayList5;
                    i3 = i7;
                    long j2 = gj7Var.x2;
                    if (j2 != 0) {
                        arrayList2 = arrayList3;
                    }
                }
                arrayList3 = arrayList2;
                xa7 xa7Var = new xa7(gj7Var.currentAccount, message2, xo6Var3, xo6Var4, false, false);
                arrayList3.add(xa7Var);
                E0 = xa7.E0(xa7Var.k);
                if (xo6Var2.d(E0)) {
                    ArrayList arrayList7 = new ArrayList(1);
                    arrayList7.add(xa7Var);
                    xo6Var2.k(E0, arrayList7);
                } else {
                    ((ArrayList) xo6Var2.f(E0)).add(xa7Var);
                }
            } else {
                arrayList2 = arrayList5;
                i3 = i7;
                long j3 = cicVar.chat_id;
                if (j3 != 0) {
                    tub tubVar4 = (tub) xo6Var4.f(j3);
                    if (tubVar4 != null) {
                    }
                }
                arrayList3 = arrayList2;
                xa7 xa7Var2 = new xa7(gj7Var.currentAccount, message2, xo6Var3, xo6Var4, false, false);
                arrayList3.add(xa7Var2);
                E0 = xa7.E0(xa7Var2.k);
                if (xo6Var2.d(E0)) {
                }
            }
            i7 = i3 + 1;
            arrayList5 = arrayList3;
            num3 = num4;
            arrayList4 = arrayList6;
        }
        Integer num5 = num3;
        final ArrayList arrayList8 = arrayList4;
        for (int i8 = 0; i8 < fbdVar.dialogs.size(); i8 = i + 1) {
            yxb yxbVar = fbdVar.dialogs.get(i8);
            fj3.w(yxbVar);
            long j4 = yxbVar.id;
            if (j4 == 0 || (fj3.B(j4) && sparseArray2 != null && sparseArray2.get((int) (yxbVar.id & 4294967295L)) == null)) {
                i = i8;
            } else {
                long j5 = gj7Var.x2;
                if (j5 != 0) {
                    i = i8;
                    if (j5 == yxbVar.id) {
                        gj7Var.v2 = yxbVar;
                    }
                } else {
                    i = i8;
                }
                if (yxbVar.last_message_date == 0 && (arrayList = (ArrayList) xo6Var2.f(yxbVar.id)) != null) {
                    int i9 = TLObject.FLAG_31;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        xa7 xa7Var3 = (xa7) arrayList.get(i10);
                        if (xa7Var3 != null && (message = xa7Var3.k) != null && i9 < (i2 = message.date)) {
                            i9 = i2;
                        }
                    }
                    if (i9 > Integer.MIN_VALUE) {
                        yxbVar.last_message_date = i9;
                    }
                }
                boolean x = fj3.x(yxbVar);
                long j6 = yxbVar.id;
                if (x) {
                    tub tubVar5 = (tub) xo6Var4.f(-j6);
                    if (tubVar5 != null && tubVar5.left) {
                        long j7 = gj7Var.x2;
                        if (j7 != 0) {
                            if (j7 != yxbVar.id) {
                            }
                        }
                    }
                    gj7Var.U0.put(-yxbVar.id, yxbVar.pts);
                    xo6Var.k(yxbVar.id, yxbVar);
                    num = (Integer) concurrentHashMap2.get(Long.valueOf(yxbVar.id));
                    if (num == null) {
                        num = num5;
                    }
                    concurrentHashMap2.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(num.intValue(), yxbVar.read_inbox_max_id)));
                    num2 = (Integer) concurrentHashMap.get(Long.valueOf(yxbVar.id));
                    if (num2 == null) {
                        num2 = num5;
                    }
                    concurrentHashMap.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(num2.intValue(), yxbVar.read_outbox_max_id)));
                } else {
                    if (j6 < 0 && (tubVar = (tub) xo6Var4.f(-j6)) != null && tubVar.migrated_to != null) {
                    }
                    xo6Var.k(yxbVar.id, yxbVar);
                    num = (Integer) concurrentHashMap2.get(Long.valueOf(yxbVar.id));
                    if (num == null) {
                    }
                    concurrentHashMap2.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(num.intValue(), yxbVar.read_inbox_max_id)));
                    num2 = (Integer) concurrentHashMap.get(Long.valueOf(yxbVar.id));
                    if (num2 == null) {
                    }
                    concurrentHashMap.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(num2.intValue(), yxbVar.read_outbox_max_id)));
                }
            }
        }
        final fbd fbdVar2 = this.d;
        if (fbdVar2 != null && !fbdVar2.dialogs.isEmpty()) {
            xt5.T(fbdVar2.messages);
            for (int i11 = 0; i11 < fbdVar2.messages.size(); i11++) {
                TLRPC.Message message3 = fbdVar2.messages.get(i11);
                ibc ibcVar = message3.action;
                if ((ibcVar instanceof wbc) && (qzcVar = (qzc) xo6Var3.f(ibcVar.user_id)) != null && qzcVar.bot) {
                    message3.reply_markup = new TLRPC.TL_replyKeyboardHide();
                    message3.flags |= 64;
                }
                ibc ibcVar2 = message3.action;
                if ((ibcVar2 instanceof ecc) || (ibcVar2 instanceof obc)) {
                    message3.unread = false;
                    message3.media_unread = false;
                } else {
                    ConcurrentHashMap concurrentHashMap3 = message3.out ? concurrentHashMap : concurrentHashMap2;
                    Integer num6 = (Integer) concurrentHashMap3.get(Long.valueOf(message3.dialog_id));
                    if (num6 == null) {
                        num6 = Integer.valueOf(gj7Var.getMessagesStorage().V(message3.dialog_id, message3.out));
                        concurrentHashMap3.put(Long.valueOf(message3.dialog_id), num6);
                    }
                    message3.unread = num6.intValue() < message3.id;
                }
            }
            gj7Var.getMessagesStorage().i1(fbdVar2, 0);
        }
        final byte b = this.e;
        final ArrayList arrayList9 = this.f;
        final ArrayList arrayList10 = this.h;
        final ArrayList arrayList11 = this.n;
        final Runnable runnable = this.r;
        nm.h3(new Runnable() { // from class: jh7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v4 */
            @Override // java.lang.Runnable
            public final void run() {
                gj7 gj7Var2;
                byte b2;
                int i12;
                fbd fbdVar3;
                byte b3;
                gj7 gj7Var3;
                int i13;
                gj7 gj7Var4;
                jh7 jh7Var = this;
                gj7 gj7Var5 = gj7.this;
                ArrayList arrayList12 = gj7Var5.y;
                i0f i0fVar = gj7Var5.o4;
                SparseArray sparseArray3 = gj7Var5.O0;
                xo6 xo6Var5 = gj7Var5.X;
                xo6 xo6Var6 = gj7Var5.Y;
                SparseArray sparseArray4 = gj7Var5.a0;
                xo6 xo6Var7 = gj7Var5.W;
                byte b4 = b;
                boolean z = true;
                if (b4 != 2) {
                    gj7Var5.L0 = arrayList9;
                    sparseArray3.clear();
                    int size2 = gj7Var5.L0.size();
                    for (int i14 = 0; i14 < size2; i14++) {
                        ni7 ni7Var = (ni7) gj7Var5.L0.get(i14);
                        sparseArray3.put(ni7Var.a, ni7Var);
                    }
                    Iterator it = gj7Var5.u4.iterator();
                    boolean z2 = false;
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (intValue != 0 && sparseArray3.get(intValue) == null) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        gj7Var5.R4();
                    }
                    Collections.sort(gj7Var5.L0, new uf6((byte) 23));
                    gj7Var5.q4(arrayList10, true);
                    gj7Var5.j4(arrayList11, true);
                    gj7Var5.Q0 = true;
                    gj7Var5.getNotificationCenter().k(yv7.P2, new Object[0]);
                    if (b4 == 0) {
                        gj7Var5.p3(false, null);
                    }
                    fbd fbdVar4 = fbdVar2;
                    if (fbdVar4 != null && !fbdVar4.dialogs.isEmpty()) {
                        gj7Var5.n(fbdVar4.dialogs);
                    }
                    ArrayList arrayList13 = arrayList8;
                    if (arrayList13 != null) {
                        int i15 = 0;
                        while (i15 < arrayList13.size()) {
                            TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList13.get(i15);
                            if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                int i16 = encryptedChat2.layer;
                                Typeface typeface = nm.a;
                                if ((i16 & 65535) < 151) {
                                    gj7Var5.getSecretChatHelper().w(encryptedChat2, null);
                                }
                                z = true;
                            }
                            gj7Var5.m4(encryptedChat2, z);
                            i15++;
                            z = true;
                        }
                    }
                    int i17 = 0;
                    while (true) {
                        xo6 xo6Var8 = xo6Var;
                        if (i17 >= xo6Var8.m()) {
                            break;
                        }
                        long j8 = xo6Var8.j(i17);
                        yxb yxbVar2 = (yxb) xo6Var8.n(i17);
                        yxb yxbVar3 = (yxb) xo6Var7.f(j8);
                        if (fbdVar4 == null || !fbdVar4.dialogs.contains(yxbVar2)) {
                            fbdVar3 = fbdVar4;
                            b3 = b4;
                        } else {
                            fbdVar3 = fbdVar4;
                            b3 = b4;
                            gj7Var5.getMediaDataController().D1(yxbVar2.id, 0L, yxbVar2.draft);
                            if (yxbVar2.draft instanceof nyb) {
                                gj7Var5.getMediaDataController().V1(yxbVar2.id, 0L, yxbVar2.draft, null, false);
                            }
                            if (yxbVar3 != null) {
                                yxbVar3.notify_settings = yxbVar2.notify_settings;
                            }
                        }
                        ArrayList arrayList14 = (ArrayList) xo6Var2.f(yxbVar2.id);
                        if (yxbVar3 == null) {
                            xo6Var7.k(j8, yxbVar2);
                            xo6Var5.k(j8, arrayList14);
                            if (arrayList14 != null) {
                                for (int i18 = 0; i18 < arrayList14.size(); i18++) {
                                    xa7 xa7Var4 = (xa7) arrayList14.get(i18);
                                    if (xa7Var4 != null && xa7Var4.k.peer_id.channel_id == 0) {
                                        sparseArray4.put(xa7Var4.j1(), xa7Var4);
                                        long j9 = xa7Var4.k.random_id;
                                        if (j9 != 0) {
                                            xo6Var6.k(j9, xa7Var4);
                                        }
                                    }
                                }
                            }
                            i0fVar.d(j8);
                            gj7Var3 = gj7Var5;
                            i13 = i17;
                        } else {
                            yxbVar3.pinned = yxbVar2.pinned;
                            yxbVar3.pinnedNum = yxbVar2.pinnedNum;
                            ArrayList arrayList15 = (ArrayList) xo6Var5.f(j8);
                            int i19 = 0;
                            while (arrayList15 != null) {
                                i13 = i17;
                                if (i19 < arrayList15.size()) {
                                    if (arrayList15.get(i19) == null || !((xa7) arrayList15.get(i19)).Z) {
                                        i19++;
                                        i17 = i13;
                                    }
                                } else if (yxbVar3.top_message <= 0) {
                                    xo6Var7.k(j8, yxbVar2);
                                    xo6Var5.k(j8, arrayList14);
                                    int i20 = 0;
                                    while (i20 < arrayList15.size()) {
                                        xa7 xa7Var5 = (xa7) arrayList15.get(i20);
                                        if (xa7Var5 == null) {
                                            gj7Var4 = gj7Var5;
                                        } else {
                                            gj7Var4 = gj7Var5;
                                            if (xa7Var5.k.peer_id.channel_id == 0) {
                                                sparseArray4.remove(xa7Var5.j1());
                                            }
                                            long j10 = xa7Var5.k.random_id;
                                            if (j10 != 0) {
                                                xo6Var6.l(j10);
                                            }
                                        }
                                        i20++;
                                        gj7Var5 = gj7Var4;
                                    }
                                    gj7Var3 = gj7Var5;
                                    if (arrayList14 != null) {
                                        for (int i21 = 0; i21 < arrayList14.size(); i21++) {
                                            xa7 xa7Var6 = (xa7) arrayList14.get(i21);
                                            if (xa7Var6 != null && xa7Var6.k.peer_id.channel_id == 0) {
                                                int i22 = 0;
                                                while (true) {
                                                    if (i22 >= arrayList15.size()) {
                                                        break;
                                                    }
                                                    xa7 xa7Var7 = (xa7) arrayList15.get(i22);
                                                    if (xa7Var7 != null && xa7Var7.j1() == xa7Var6.j1()) {
                                                        xa7Var6.Z = xa7Var7.Z;
                                                        break;
                                                    }
                                                    i22++;
                                                }
                                                sparseArray4.put(xa7Var6.j1(), xa7Var6);
                                                long j11 = xa7Var6.k.random_id;
                                                if (j11 != 0) {
                                                    xo6Var6.k(j11, xa7Var6);
                                                }
                                            }
                                        }
                                    }
                                    i0fVar.d(j8);
                                }
                                gj7Var3 = gj7Var5;
                                break;
                            }
                            gj7Var3 = gj7Var5;
                            i13 = i17;
                            if (yxbVar2.top_message < yxbVar3.top_message) {
                                if ((arrayList15 == null) == (arrayList14 == null)) {
                                    if (arrayList15 != null) {
                                        if (arrayList14 != null) {
                                            if (arrayList15.size() == arrayList14.size()) {
                                            }
                                        }
                                    }
                                }
                            }
                            xo6Var7.k(j8, yxbVar2);
                            xo6Var5.k(j8, arrayList14);
                            if (arrayList15 != null) {
                                for (int i23 = 0; i23 < arrayList15.size(); i23++) {
                                    xa7 xa7Var8 = (xa7) arrayList15.get(i23);
                                    if (xa7Var8 != null) {
                                        if (xa7Var8.k.peer_id.channel_id == 0) {
                                            sparseArray4.remove(xa7Var8.j1());
                                        }
                                        long j12 = xa7Var8.k.random_id;
                                        if (j12 != 0) {
                                            xo6Var6.l(j12);
                                        }
                                    }
                                }
                            }
                            if (arrayList14 != null) {
                                for (int i24 = 0; i24 < arrayList14.size(); i24++) {
                                    xa7 xa7Var9 = (xa7) arrayList14.get(i24);
                                    if (xa7Var9 != null && xa7Var9.k.peer_id.channel_id == 0) {
                                        int i25 = 0;
                                        while (true) {
                                            if (arrayList15 == null || i25 >= arrayList15.size()) {
                                                break;
                                            }
                                            xa7 xa7Var10 = (xa7) arrayList15.get(i25);
                                            if (xa7Var10 != null && xa7Var10.j1() == xa7Var9.j1()) {
                                                xa7Var9.Z = xa7Var10.Z;
                                                break;
                                            }
                                            i25++;
                                        }
                                        sparseArray4.put(xa7Var9.j1(), xa7Var9);
                                        long j13 = xa7Var9.k.random_id;
                                        if (j13 != 0) {
                                            xo6Var6.k(j13, xa7Var9);
                                        }
                                    }
                                }
                            }
                            i0fVar.d(j8);
                        }
                        i17 = i13 + 1;
                        jh7Var = this;
                        gj7Var5 = gj7Var3;
                        fbdVar4 = fbdVar3;
                        b4 = b3;
                    }
                    gj7 gj7Var6 = gj7Var5;
                    b2 = b4;
                    arrayList12.clear();
                    int m = xo6Var7.m();
                    int i26 = 0;
                    while (i26 < m) {
                        yxb yxbVar4 = (yxb) xo6Var7.n(i26);
                        gj7 gj7Var7 = gj7Var6;
                        if (gj7Var7.z0.h(yxbVar4.id) < 0) {
                            arrayList12.add(yxbVar4);
                        }
                        i26++;
                        gj7Var6 = gj7Var7;
                    }
                    gj7Var2 = gj7Var6;
                    gj7Var2.o5(null);
                    i12 = 0;
                    gj7Var2.getNotificationCenter().k(yv7.r, new Object[0]);
                } else {
                    gj7Var2 = gj7Var5;
                    b2 = b4;
                    i12 = 0;
                }
                if (b2 != 0) {
                    gj7Var2.getUserConfig().T = true;
                    gj7Var2.getUserConfig().u(i12);
                    gj7Var2.getNotificationCenter().k(yv7.S2, new Object[i12]);
                }
                gj7Var2.v3();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
