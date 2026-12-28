// default package

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class xe7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xe7(m5b m5bVar, gj7 gj7Var, long j) {
        this.a = (byte) 18;
        this.d = m5bVar;
        this.b = gj7Var;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0522  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Integer num;
        Integer num2;
        Integer num3;
        long j;
        long j2;
        byte b = 1;
        boolean z = false;
        switch (this.a) {
            case 0:
                gj7 gj7Var = (gj7) this.b;
                long j3 = this.c;
                dj7 dj7Var = (dj7) this.d;
                gj7Var.getClass();
                Integer num4 = null;
                if (tLObject instanceof wdd) {
                    wdd wddVar = (wdd) tLObject;
                    if (wddVar.messages.isEmpty()) {
                        num3 = null;
                    } else {
                        if ((wddVar instanceof xdd) && (wddVar.flags & 1) > 0) {
                            num4 = Integer.valueOf(wddVar.posts_between);
                        }
                        ArrayList arrayList = new ArrayList();
                        nm.h3(new d77(gj7Var, wddVar, (byte) 20));
                        xo6 xo6Var = new xo6();
                        xo6 xo6Var2 = new xo6();
                        for (int i = 0; i < wddVar.users.size(); i++) {
                            qzc qzcVar = wddVar.users.get(i);
                            xo6Var.k(qzcVar.id, qzcVar);
                        }
                        for (int i2 = 0; i2 < wddVar.chats.size(); i2++) {
                            tub tubVar = wddVar.chats.get(i2);
                            xo6Var2.k(tubVar.id, tubVar);
                        }
                        int size = wddVar.messages.size();
                        int i3 = -10000000;
                        int i4 = 0;
                        xo6 xo6Var3 = xo6Var;
                        while (i4 < size) {
                            bpc bpcVar = wddVar.messages.get(i4);
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            if (!bpcVar.entities.isEmpty()) {
                                tL_message.entities = bpcVar.entities;
                                tL_message.flags |= 128;
                            }
                            tL_message.peer_id = gj7Var.C1(j3);
                            tL_message.flags |= 256;
                            tL_message.date = gj7Var.getConnectionsManager().getCurrentTime();
                            int i5 = i3 - 1;
                            tL_message.id = i3;
                            tL_message.message = bpcVar.message;
                            TLRPC.MessageMedia messageMedia = bpcVar.media;
                            if (messageMedia != null) {
                                tL_message.flags |= 512;
                            }
                            tL_message.media = messageMedia;
                            xo6 xo6Var4 = xo6Var3;
                            xa7 xa7Var = new xa7(gj7Var.currentAccount, (TLRPC.Message) tL_message, xo6Var4, xo6Var2, true, true);
                            xa7Var.R0 = bpcVar.random_id;
                            xa7Var.S0 = bpcVar.title;
                            xa7Var.T0 = bpcVar.url;
                            xa7Var.U0 = bpcVar.recommended;
                            xa7Var.V0 = bpcVar.photo;
                            xa7Var.W0 = bpcVar.sponsor_info;
                            xa7Var.X0 = bpcVar.additional_info;
                            xa7Var.Y0 = bpcVar.button_text;
                            xa7Var.b1 = bpcVar.can_report;
                            xa7Var.Z0 = bpcVar.color;
                            xa7Var.a1 = bpcVar.media;
                            xa7Var.a6();
                            xa7Var.C2 = new ArrayList();
                            xa7Var.s0(true);
                            arrayList.add(xa7Var);
                            i4++;
                            xo6Var3 = xo6Var4;
                            i3 = i5;
                        }
                        num3 = num4;
                        num4 = arrayList;
                    }
                    num2 = num3;
                    num = num4;
                } else {
                    num = null;
                    num2 = null;
                }
                nm.h3(new mg7((Object) gj7Var, (Object) num, j3, (Object) dj7Var, (Object) num2, (byte) 9));
                break;
            case 1:
                gj7 gj7Var2 = (gj7) this.b;
                long j4 = this.c;
                raa raaVar = (raa) this.d;
                if (tLObject instanceof j7d) {
                    j7d j7dVar = (j7d) tLObject;
                    gj7Var2.j4(j7dVar.chats, false);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < j7dVar.chats.size(); i6++) {
                        tub tubVar2 = j7dVar.chats.get(i6);
                        p5c o1 = gj7.o1(tubVar2);
                        if (tubVar2.id != j4 && pe2.R(tubVar2)) {
                            arrayList2.add(o1);
                        }
                    }
                    nm.h3(new j20(raaVar, arrayList2, (byte) 12));
                    break;
                }
                break;
            case 2:
                ((ConferenceCall) this.b).lambda$requestLastBlock$3(this.c, (Runnable) this.d, tLObject, tL_error);
                break;
            case 3:
                gj7 gj7Var3 = (gj7) this.b;
                long j5 = this.c;
                oz5 oz5Var = (oz5) this.d;
                String str = LaunchActivity.I1;
                nm.h3(new kg7(tLObject, gj7Var3, j5, oz5Var));
                break;
            case 4:
                sy6 sy6Var = (sy6) this.b;
                long j6 = this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                if (tL_error == null) {
                    pcd pcdVar = (pcd) tLObject;
                    sy6.P1(pcdVar.messages);
                    if (!pcdVar.messages.isEmpty()) {
                        xt5.T(pcdVar.messages);
                        sy6Var.n(pcdVar.messages, pcdVar.users, pcdVar.chats, false, false);
                        sy6Var.getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                        ArrayList<TLRPC.Message> arrayList4 = pcdVar.messages;
                        if (!arrayList4.isEmpty()) {
                            sy6Var.getMessagesStorage().a.b(new ti6((Object) sy6Var, (Object) arrayList4, j6, (byte) 2));
                            break;
                        }
                    }
                }
                sy6Var.getMessagesStorage().j2(j6, arrayList3, false, -1, 0, false, null);
                break;
            case 5:
                gj7 gj7Var4 = (gj7) this.b;
                long j7 = this.c;
                tub tubVar3 = (tub) this.d;
                if (tLObject != null) {
                    vcd vcdVar = (vcd) tLObject;
                    if (!vcdVar.dialogs.isEmpty() && !vcdVar.chats.isEmpty()) {
                        iyb iybVar = (iyb) vcdVar.dialogs.get(0);
                        fbd fbdVar = new fbd();
                        fbdVar.dialogs.addAll(vcdVar.dialogs);
                        fbdVar.messages.addAll(vcdVar.messages);
                        fbdVar.users.addAll(vcdVar.users);
                        fbdVar.chats.addAll(vcdVar.chats);
                        j = 0;
                        j2 = j7;
                        gj7Var4.a4(fbdVar, null, null, iybVar.folder_id, 0, 1, gj7Var4.M4, false, false, false);
                        if (j2 != j) {
                            gj7Var4.getMessagesStorage().v1(j2);
                        }
                        gj7Var4.X0.e(tubVar3.id);
                        break;
                    }
                }
                j = 0;
                j2 = j7;
                if (j2 != j) {
                }
                gj7Var4.X0.e(tubVar3.id);
                break;
            case 6:
                gj7 gj7Var5 = (gj7) this.b;
                long j8 = this.c;
                dzd dzdVar = (dzd) this.d;
                if (tLObject != null) {
                    ocd ocdVar = (ocd) tLObject;
                    xo6 xo6Var5 = new xo6();
                    xo6 xo6Var6 = new xo6();
                    xo6 xo6Var7 = new xo6();
                    SparseIntArray sparseIntArray = (SparseIntArray) xo6Var5.f(j8);
                    SparseIntArray sparseIntArray2 = (SparseIntArray) xo6Var6.f(j8);
                    SparseArray sparseArray = (SparseArray) xo6Var7.f(j8);
                    for (int i7 = 0; i7 < dzdVar.id.size() && i7 < ocdVar.views.size(); i7++) {
                        zfc zfcVar = ocdVar.views.get(i7);
                        if ((zfcVar.flags & 1) != 0) {
                            if (sparseIntArray == null) {
                                sparseIntArray = new SparseIntArray();
                                xo6Var5.k(j8, sparseIntArray);
                            }
                            sparseIntArray.put(dzdVar.id.get(i7).intValue(), zfcVar.views);
                        }
                        if ((zfcVar.flags & 2) != 0) {
                            if (sparseIntArray2 == null) {
                                sparseIntArray2 = new SparseIntArray();
                                xo6Var6.k(j8, sparseIntArray2);
                            }
                            sparseIntArray2.put(dzdVar.id.get(i7).intValue(), zfcVar.forwards);
                        }
                        if ((zfcVar.flags & 4) != 0) {
                            if (sparseArray == null) {
                                sparseArray = new SparseArray();
                                xo6Var7.k(j8, sparseArray);
                            }
                            sparseArray.put(dzdVar.id.get(i7).intValue(), zfcVar.replies);
                        }
                    }
                    gj7Var5.getMessagesStorage().r1(ocdVar.users, ocdVar.chats, true, true);
                    gj7Var5.getMessagesStorage().f1(xo6Var5, xo6Var6, xo6Var7, false);
                    nm.h3(new i35((Object) gj7Var5, (Object) ocdVar, (Object) xo6Var5, (Object) xo6Var6, (Object) xo6Var7, (byte) 27));
                    break;
                }
                break;
            case 7:
                gj7 gj7Var6 = (gj7) this.b;
                long j9 = this.c;
                g3e g3eVar = (g3e) this.d;
                if (tLObject != null) {
                    gj7Var6.f4((ezc) tLObject, false);
                    vub P0 = gj7Var6.P0(j9);
                    if (P0 != null) {
                        if (P0 instanceof qvb) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof wub) {
                            P0.flags |= TLObject.FLAG_30;
                        }
                        P0.available_reactions = g3eVar.available_reactions;
                        gj7Var6.getMessagesStorage().T1(P0, false);
                    }
                    nm.h3(new fh7(gj7Var6, j9, (byte) 16));
                    break;
                }
                break;
            case 8:
                gj7 gj7Var7 = (gj7) this.b;
                brd brdVar = (brd) this.d;
                long j10 = this.c;
                if (tL_error != null) {
                    nm.h3(new jy6((Object) gj7Var7, (Object) tL_error, (Object) brdVar, b));
                    break;
                } else if (tLObject instanceof kcd) {
                    kcd kcdVar = (kcd) tLObject;
                    gj7Var7.f4(kcdVar.updates, false);
                    nm.h3(new ng2((Object) gj7Var7, (Object) kcdVar, j10, (byte) 4));
                    break;
                }
                break;
            case 9:
                gj7 gj7Var8 = (gj7) this.b;
                gb7 gb7Var = (gb7) this.d;
                long j11 = this.c;
                if (tLObject instanceof b0c) {
                    gj7Var8.V4 = (b0c) tLObject;
                    nm.i3(new d77(gj7Var8, gb7Var, (byte) 22), Math.max(0L, 0 - (System.currentTimeMillis() - j11)));
                    break;
                } else {
                    gj7Var8.U4 = false;
                    break;
                }
            case 10:
                nm.h3(new mg7(this.b, (Object) tL_error, (Object) tLObject, this.c, this.d, (byte) 10));
                break;
            case 11:
                nm.h3(new kg7(this.b, (Object) tLObject, this.c, this.d, (byte) 18));
                break;
            case 12:
                gj7 gj7Var9 = (gj7) this.b;
                p5c p5cVar = (p5c) this.d;
                long j12 = this.c;
                pcd pcdVar2 = (pcd) tLObject;
                if (pcdVar2 != null) {
                    int i8 = pcdVar2.count;
                    if (i8 == 0) {
                        i8 = pcdVar2.messages.size();
                    }
                    int i9 = i8;
                    xl7 messagesStorage = gj7Var9.getMessagesStorage();
                    messagesStorage.a.b(new lk7(messagesStorage, 0L, -p5cVar.channel_id, i9, (byte) 1));
                }
                if (j12 != 0) {
                    gj7Var9.getMessagesStorage().v1(j12);
                    break;
                }
                break;
            case 13:
                gj7 gj7Var10 = (gj7) this.b;
                yxb yxbVar = (yxb) this.d;
                long j13 = this.c;
                if (tLObject != null) {
                    pcd pcdVar3 = (pcd) tLObject;
                    gj7Var10.w4(pcdVar3.messages, yxbVar.id);
                    if (pcdVar3.messages.isEmpty()) {
                        nm.h3(new kh7(gj7Var10, yxbVar, false ? 1 : 0));
                    } else {
                        if (y21.a) {
                            tg4.b("checkLastDialogMessage for " + yxbVar.id + " has message");
                        }
                        fbd fbdVar2 = new fbd();
                        TLRPC.Message message = pcdVar3.messages.get(0);
                        iyb iybVar2 = new iyb();
                        iybVar2.flags = yxbVar.flags;
                        iybVar2.top_message = message.id;
                        iybVar2.last_message_date = message.date;
                        iybVar2.notify_settings = yxbVar.notify_settings;
                        iybVar2.pts = yxbVar.pts;
                        iybVar2.unread_count = yxbVar.unread_count;
                        iybVar2.unread_mark = yxbVar.unread_mark;
                        iybVar2.unread_mentions_count = yxbVar.unread_mentions_count;
                        iybVar2.unread_reactions_count = yxbVar.unread_reactions_count;
                        iybVar2.unread_poll_votes_count = yxbVar.unread_poll_votes_count;
                        iybVar2.read_inbox_max_id = yxbVar.read_inbox_max_id;
                        iybVar2.read_outbox_max_id = yxbVar.read_outbox_max_id;
                        iybVar2.pinned = yxbVar.pinned;
                        iybVar2.pinnedNum = yxbVar.pinnedNum;
                        iybVar2.folder_id = yxbVar.folder_id;
                        iybVar2.spam = gj7Var10.v2(yxbVar.id);
                        long j14 = yxbVar.id;
                        iybVar2.id = j14;
                        message.dialog_id = j14;
                        fbdVar2.users.addAll(pcdVar3.users);
                        fbdVar2.chats.addAll(pcdVar3.chats);
                        fbdVar2.dialogs.add(iybVar2);
                        fbdVar2.messages.addAll(pcdVar3.messages);
                        fbdVar2.count = 1;
                        Utilities.d.b(new eg7((Object) gj7Var10, z, (Object) fbdVar2, (byte) (false ? 1 : 0)));
                        gj7Var10.getMessagesStorage().o1(pcdVar3.messages, true, true, false, gj7Var10.getDownloadController().l(), true, 0, 0L);
                    }
                }
                if (j13 != 0) {
                    gj7Var10.getMessagesStorage().v1(j13);
                }
                nm.h3(new kh7(gj7Var10, yxbVar, b));
                break;
            case 14:
                final qb9 qb9Var = (qb9) this.b;
                long j15 = this.c;
                tub tubVar4 = (tub) this.d;
                int i10 = qb9Var.f;
                if (tLObject instanceof Vector) {
                    final ArrayList arrayList5 = new ArrayList();
                    final ArrayList arrayList6 = new ArrayList();
                    ArrayList<T> arrayList7 = ((Vector) tLObject).objects;
                    int size2 = arrayList7.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj = arrayList7.get(i11);
                        i11++;
                        if (obj instanceof Long) {
                            Long l = (Long) obj;
                            if (j15 != l.longValue()) {
                                arrayList5.add(l);
                                arrayList6.add(0);
                            }
                        } else if (obj instanceof elc) {
                            elc elcVar = (elc) obj;
                            long j16 = elcVar.user_id;
                            int i12 = elcVar.date;
                            if (j15 != j16) {
                                arrayList5.add(Long.valueOf(j16));
                                arrayList6.add(Integer.valueOf(i12));
                            }
                        }
                    }
                    arrayList5.add(Long.valueOf(j15));
                    arrayList6.add(0);
                    final ArrayList arrayList8 = new ArrayList();
                    final e89 e89Var = new e89(qb9Var, arrayList8, (byte) 10);
                    if (pe2.T(tubVar4)) {
                        zqd zqdVar = new zqd();
                        zqdVar.limit = gj7.w1(i10).r4.d1.f();
                        zqdVar.offset = 0;
                        zqdVar.filter = new oub((byte) 3);
                        zqdVar.channel = gj7.w1(i10).j1(tubVar4.id);
                        final byte b2 = 0;
                        ConnectionsManager.getInstance(i10).sendRequest(zqdVar, new RequestDelegate() { // from class: nb9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b2) {
                                    case 0:
                                        final byte b3 = 0;
                                        final qb9 qb9Var2 = qb9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final e89 e89Var2 = e89Var;
                                        nm.h3(new Runnable() { // from class: ob9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b4 = b3;
                                                e89 e89Var3 = e89Var2;
                                                ArrayList arrayList12 = arrayList11;
                                                ArrayList arrayList13 = arrayList10;
                                                ArrayList arrayList14 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                qb9 qb9Var3 = qb9Var2;
                                                switch (b4) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            m6d m6dVar = (m6d) tLObject3;
                                                            for (int i13 = 0; i13 < m6dVar.users.size(); i13++) {
                                                                qzc qzcVar2 = m6dVar.users.get(i13);
                                                                gj7.w1(qb9Var3.f).p4(qzcVar2, false, false);
                                                                int indexOf = arrayList14.indexOf(Long.valueOf(qzcVar2.id));
                                                                if (!qzcVar2.self && indexOf >= 0) {
                                                                    arrayList13.add(new pb9(((Integer) arrayList12.get(indexOf)).intValue(), qzcVar2));
                                                                }
                                                            }
                                                        }
                                                        e89Var3.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            pad padVar = (pad) tLObject3;
                                                            for (int i14 = 0; i14 < padVar.users.size(); i14++) {
                                                                qzc qzcVar3 = padVar.users.get(i14);
                                                                gj7.w1(qb9Var3.f).p4(qzcVar3, false, false);
                                                                int indexOf2 = arrayList14.indexOf(Long.valueOf(qzcVar3.id));
                                                                if (!qzcVar3.self && indexOf2 >= 0) {
                                                                    arrayList13.add(new pb9(((Integer) arrayList12.get(indexOf2)).intValue(), qzcVar3));
                                                                }
                                                            }
                                                        }
                                                        e89Var3.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final qb9 qb9Var3 = qb9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final e89 e89Var3 = e89Var;
                                        nm.h3(new Runnable() { // from class: ob9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                e89 e89Var32 = e89Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                qb9 qb9Var32 = qb9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            m6d m6dVar = (m6d) tLObject3;
                                                            for (int i13 = 0; i13 < m6dVar.users.size(); i13++) {
                                                                qzc qzcVar2 = m6dVar.users.get(i13);
                                                                gj7.w1(qb9Var32.f).p4(qzcVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(qzcVar2.id));
                                                                if (!qzcVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new pb9(((Integer) arrayList122.get(indexOf)).intValue(), qzcVar2));
                                                                }
                                                            }
                                                        }
                                                        e89Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            pad padVar = (pad) tLObject3;
                                                            for (int i14 = 0; i14 < padVar.users.size(); i14++) {
                                                                qzc qzcVar3 = padVar.users.get(i14);
                                                                gj7.w1(qb9Var32.f).p4(qzcVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(qzcVar3.id));
                                                                if (!qzcVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new pb9(((Integer) arrayList122.get(indexOf2)).intValue(), qzcVar3));
                                                                }
                                                            }
                                                        }
                                                        e89Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        tyd tydVar = new tyd();
                        tydVar.chat_id = tubVar4.id;
                        final byte b3 = 1;
                        ConnectionsManager.getInstance(i10).sendRequest(tydVar, new RequestDelegate() { // from class: nb9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b3) {
                                    case 0:
                                        final byte b32 = 0;
                                        final qb9 qb9Var2 = qb9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final e89 e89Var2 = e89Var;
                                        nm.h3(new Runnable() { // from class: ob9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b32;
                                                e89 e89Var32 = e89Var2;
                                                ArrayList arrayList122 = arrayList11;
                                                ArrayList arrayList132 = arrayList10;
                                                ArrayList arrayList142 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                qb9 qb9Var32 = qb9Var2;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            m6d m6dVar = (m6d) tLObject3;
                                                            for (int i13 = 0; i13 < m6dVar.users.size(); i13++) {
                                                                qzc qzcVar2 = m6dVar.users.get(i13);
                                                                gj7.w1(qb9Var32.f).p4(qzcVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(qzcVar2.id));
                                                                if (!qzcVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new pb9(((Integer) arrayList122.get(indexOf)).intValue(), qzcVar2));
                                                                }
                                                            }
                                                        }
                                                        e89Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            pad padVar = (pad) tLObject3;
                                                            for (int i14 = 0; i14 < padVar.users.size(); i14++) {
                                                                qzc qzcVar3 = padVar.users.get(i14);
                                                                gj7.w1(qb9Var32.f).p4(qzcVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(qzcVar3.id));
                                                                if (!qzcVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new pb9(((Integer) arrayList122.get(indexOf2)).intValue(), qzcVar3));
                                                                }
                                                            }
                                                        }
                                                        e89Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final qb9 qb9Var3 = qb9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final e89 e89Var3 = e89Var;
                                        nm.h3(new Runnable() { // from class: ob9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                e89 e89Var32 = e89Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                qb9 qb9Var32 = qb9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            m6d m6dVar = (m6d) tLObject3;
                                                            for (int i13 = 0; i13 < m6dVar.users.size(); i13++) {
                                                                qzc qzcVar2 = m6dVar.users.get(i13);
                                                                gj7.w1(qb9Var32.f).p4(qzcVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(qzcVar2.id));
                                                                if (!qzcVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new pb9(((Integer) arrayList122.get(indexOf)).intValue(), qzcVar2));
                                                                }
                                                            }
                                                        }
                                                        e89Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            pad padVar = (pad) tLObject3;
                                                            for (int i14 = 0; i14 < padVar.users.size(); i14++) {
                                                                qzc qzcVar3 = padVar.users.get(i14);
                                                                gj7.w1(qb9Var32.f).p4(qzcVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(qzcVar3.id));
                                                                if (!qzcVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new pb9(((Integer) arrayList122.get(indexOf2)).intValue(), qzcVar3));
                                                                }
                                                            }
                                                        }
                                                        e89Var32.run();
                                                        break;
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
            case 15:
                ny9 ny9Var = (ny9) this.b;
                int[] iArr = (int[]) this.d;
                long j17 = this.c;
                int i13 = ny9Var.e;
                if (tLObject instanceof sgd) {
                    sgd sgdVar = (sgd) tLObject;
                    gj7.w1(i13).q4(sgdVar.users, false);
                    gj7.w1(i13).j4(sgdVar.chats, false);
                    if (ny9Var.S != null) {
                        b6f.h(i13).e();
                        ArrayList arrayList9 = new ArrayList();
                        for (int i14 : iArr) {
                            ArrayList<d1c> arrayList10 = sgdVar.participants;
                            int size3 = arrayList10.size();
                            int i15 = 0;
                            while (true) {
                                if (i15 < size3) {
                                    d1c d1cVar = arrayList10.get(i15);
                                    i15++;
                                    d1c d1cVar2 = d1cVar;
                                    if (d1cVar2.source == i14) {
                                        arrayList9.add(new VoIPService.RequestedParticipant(d1cVar2, i14));
                                    }
                                }
                            }
                        }
                        ny9Var.S.onMediaDescriptionAvailable(j17, (VoIPService.RequestedParticipant[]) arrayList9.toArray(new VoIPService.RequestedParticipant[0]));
                        break;
                    }
                }
                break;
            case 16:
                nm.h3(new mg7(this.b, this.d, (Object) tLObject, this.c, (Object) tL_error, (byte) 16));
                break;
            case 17:
                nm.h3(new o99(this.b, (Object) tLObject, this.c, this.d, (byte) 9));
                break;
            case 18:
                m5b m5bVar = (m5b) this.d;
                gj7 gj7Var11 = (gj7) this.b;
                long j18 = this.c;
                m5bVar.getClass();
                nm.h3(new mg7(m5bVar, tLObject, gj7Var11, tL_error, j18));
                break;
            case 19:
                tte tteVar = (tte) this.b;
                long j19 = this.c;
                cve cveVar = (cve) this.d;
                tteVar.getClass();
                nm.h3(new o99((Object) tteVar, (Object) tLObject, j19, (Object) cveVar, (byte) 16));
                break;
            case 20:
                nm.h3(new mg7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 23));
                break;
            default:
                nm.h3(new mg7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 22));
                break;
        }
    }

    public /* synthetic */ xe7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public /* synthetic */ xe7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
