// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zi2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        l92 l92Var;
        n92 n92Var = (n92) this.c;
        l92 l92Var2 = (l92) this.d;
        o92 o92Var = n92Var.T;
        if (!o92Var.N.M1 && n92Var.H == this.b && (l92Var = n92Var.J) == l92Var2) {
            o92Var.b0 = l92Var;
            o92Var.e0 = l92Var.a.a;
            o92Var.c0 = false;
            n92Var.K = 0.0f;
            n92Var.invalidate();
            ValueAnimator valueAnimator = o92Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            o92Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new j92(n92Var, (byte) 1));
            o92Var.d0.setDuration(200L);
            o92Var.d0.start();
            l92 l92Var3 = o92Var.b0;
            RectF e = l92Var3.e(l92Var3.c());
            RectF b = o92Var.b0.b();
            o92Var.V = (((o92Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            o92Var.U = (o92Var.T - e.top) / e.height();
            o92Var.W = b.width();
            o92Var.a0 = b.height();
            try {
                o92Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        hk2 hk2Var = (hk2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        hk2Var.getMessagesController().e0(hk2Var.Q, user);
        hk2Var.H0(this.b);
        if (hk2Var.n == null || user == null || !x51.a(hk2Var)) {
            return;
        }
        x51.D(hk2Var, user, hk2Var.n.title).j();
    }

    private final void c() {
        ((me3) this.c).g.c(ake.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        xm3 xm3Var = (xm3) this.c;
        wm3 wm3Var = (wm3) this.d;
        npb npbVar = xm3Var.s;
        ArrayList arrayList = xm3Var.y;
        zp3 zp3Var = xm3Var.i0;
        if (zp3Var == null || zp3Var.getParentActivity() == null) {
            return;
        }
        int i = wm3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((um3) arrayList.get(i2)).c;
            if (j != mfe.h(xm3Var.f).n && npbVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (wm3Var.J && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(wm3Var.I));
            z3 = false;
            z2 = true;
        } else if (wm3Var.J || !npbVar.K(wm3Var.I)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (npbVar.J(((um3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((um3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((um3) arrayList.get(i4)).c;
                if (!wm3Var.J && npbVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == wm3Var.I) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        ewb orCreateStoryViewer = zp3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new hv((Object) xm3Var, this.b, (byte) 12));
        Context context = xm3Var.getContext();
        vpb a = vpb.a(xm3Var.h);
        a.e = new n71((byte) 4, xm3Var, z2);
        a.f = xm3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void e() {
        zp3 zp3Var = (zp3) this.c;
        e60 e60Var = (e60) this.d;
        if (zp3Var.K.bot_admin_rights == null) {
            e60Var.run();
        } else {
            zp3Var.getMessagesController().k5(-this.b, zp3Var.getMessagesController().b2(Long.valueOf(zp3Var.L)), zp3Var.K.bot_admin_rights, null, false, zp3Var, true, true, null, e60Var, new oq2(e60Var, (byte) 25));
        }
    }

    private final void f() {
        ((jq4) this.c).j.c(ake.a((Exception) this.d, this.b));
    }

    private final void g() {
        h55 h55Var = (h55) this.c;
        ((e55) this.d).d = null;
        h55Var.m(this.b);
    }

    private final void h() {
        x85 x85Var = (x85) this.c;
        qhe qheVar = (qhe) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        x85Var.dismiss();
        if (qheVar != null) {
            qheVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        pl5 pl5Var = (pl5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        pl5Var.getClass();
        x9c x9cVar = updates.update;
        int i = 0;
        if (x9cVar instanceof edc) {
            TLRPC.Message message = ((edc) x9cVar).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
        } else if (x9cVar instanceof scc) {
            i = ((scc) x9cVar).id;
        } else if (updates.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= updates.updates.size()) {
                    break;
                }
                x9c x9cVar2 = updates.updates.get(i2);
                if (x9cVar2 instanceof edc) {
                    TLRPC.Message message2 = ((edc) x9cVar2).message;
                    if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else {
                    if (x9cVar2 instanceof scc) {
                        i = ((scc) x9cVar2).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        wg2 wg2Var = pl5Var.S2;
        if (wg2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = wg2Var.k;
        Long valueOf = Long.valueOf(this.b);
        vg2 vg2Var = new vg2();
        vg2Var.a = i;
        vg2Var.b = true;
        vg2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, vg2Var);
        pl5Var.z0(true);
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            rx1 ra = rx1.ra(l.longValue());
            T.presentFragment(ra);
            TLRPC.Chat O0 = kq7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                an.i3(new ud6(ra, this.b, O0, (byte) 0), 250L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0608 A[Catch: Exception -> 0x062c, all -> 0x0630, TryCatch #4 {Exception -> 0x062c, blocks: (B:182:0x0425, B:183:0x042b, B:278:0x05ae, B:281:0x05c4, B:283:0x05ce, B:287:0x05d6, B:289:0x05e0, B:294:0x05ea, B:296:0x0608, B:297:0x060f, B:299:0x0615, B:300:0x061b), top: B:181:0x0425 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0615 A[Catch: Exception -> 0x062c, all -> 0x0630, TryCatch #4 {Exception -> 0x062c, blocks: (B:182:0x0425, B:183:0x042b, B:278:0x05ae, B:281:0x05c4, B:283:0x05ce, B:287:0x05d6, B:289:0x05e0, B:294:0x05ea, B:296:0x0608, B:297:0x060f, B:299:0x0615, B:300:0x061b), top: B:181:0x0425 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x061a  */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        Consumer consumer;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor2;
        SQLiteCursor queryFinalized;
        String str;
        String str2;
        SparseArray sparseArray;
        HashSet hashSet;
        fv6 fv6Var;
        fv6 fv6Var2;
        int size;
        int i;
        byte b;
        String str3;
        String str4;
        SparseArray sparseArray2;
        HashSet hashSet2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        NativeByteBuffer byteBufferValue;
        SparseArray sparseArray3;
        HashSet hashSet3;
        int i2;
        ArrayList arrayList3;
        Boolean bool;
        int i3;
        byte b2 = 7;
        int i4 = 2;
        int i5 = 1;
        ?? r9 = 0;
        switch (this.a) {
            case 0:
                e38.f(((fj2) this.c).currentAccount).k(70, Long.valueOf(this.b), (TLRPC.UserFull) this.d);
                return;
            case 1:
                lq6 lq6Var = (lq6) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                lq6Var.K.e(j);
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                int i6 = 0;
                while (i6 < messages_messages.messages.size()) {
                    if (!(messages_messages.messages.get(i6).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                        messages_messages.messages.remove(i6);
                        i6--;
                    }
                    i6++;
                }
                lq6Var.getMessagesStorage().r1(messages_messages.users, messages_messages.chats, true, true);
                lq6Var.getMessagesController().q4(messages_messages.users, false);
                lq6Var.getMessagesController().j4(messages_messages.chats, false);
                lq6Var.c.k(j, messages_messages.messages);
                e38.e().k(e38.O4, Long.valueOf(j), Integer.valueOf(lq6Var.currentAccount));
                return;
            case 2:
                kq7 kq7Var = (kq7) this.c;
                long j2 = this.b;
                wcc wccVar = (wcc) this.d;
                int i7 = kq7Var.currentAccount;
                int i8 = wccVar.msg_id;
                String str5 = wccVar.public_data;
                long j3 = wccVar.public_data_hash;
                String str6 = wccVar.chat_data;
                for (r7f r7fVar : v7f.a.values()) {
                    if (!r7fVar.k && r7fVar.b == i7 && r7fVar.c == j2 && r7fVar.d == i8) {
                        if (str5 != null) {
                            r7fVar.s = j3;
                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = r7fVar.t;
                            if (tL_messageMediaWidget != null) {
                                tL_messageMediaWidget.public_data_hash = j3;
                            }
                        }
                        v7f.a(r7fVar, str6 != null ? v7f.C(str6) : r7fVar.q, str5 != null ? v7f.C(str5) : r7fVar.r);
                    }
                }
                return;
            case 3:
                kq7 kq7Var2 = (kq7) this.c;
                flc flcVar = (flc) this.d;
                long j4 = this.b;
                kq7Var2.q4(flcVar.users, false);
                vs0.b(kq7Var2.currentAccount).c(-j4, flcVar.bot_id, flcVar.query_id, false);
                return;
            case 4:
                kq7 kq7Var3 = (kq7) this.c;
                kmc kmcVar = (kmc) this.d;
                long j5 = this.b;
                kq7Var3.q4(kmcVar.updates.users, false);
                kq7Var3.j4(kmcVar.updates.chats, false);
                dl.f(kq7Var3.currentAccount, kq7Var3.O0(Long.valueOf(j5)), kmcVar);
                return;
            case 5:
                at7 at7Var = (at7) this.c;
                long j6 = this.b;
                Consumer consumer2 = (Consumer) this.d;
                String str7 = ")";
                String str8 = " AND mid IN (";
                try {
                    SQLiteDatabase sQLiteDatabase = at7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT top_message, data, topic_message, unread_count, max_read_id, unread_mentions, unread_reactions, read_outbox, pinned, total_messages_count, nopaid_messages_exception, unread_poll_votes FROM topics WHERE did = " + j6 + " ORDER BY pinned ASC", new Object[0]);
                    arrayList2 = null;
                    SparseArray sparseArray4 = null;
                    HashSet hashSet4 = null;
                    while (queryFinalized2.next()) {
                        try {
                            if (arrayList2 == null) {
                                try {
                                    try {
                                        arrayList = new ArrayList();
                                        try {
                                            sparseArray3 = new SparseArray();
                                            hashSet3 = new HashSet();
                                            arrayList2 = arrayList;
                                        } catch (Exception e) {
                                            e = e;
                                            consumer = consumer2;
                                            sQLiteCursor = queryFinalized2;
                                            z = i5;
                                            try {
                                                at7Var.p(e, z);
                                                if (sQLiteCursor != null) {
                                                }
                                                arrayList2 = arrayList;
                                                consumer.x(arrayList2);
                                                return;
                                            } catch (Throwable th) {
                                                th = th;
                                                if (sQLiteCursor != null) {
                                                    sQLiteCursor.dispose();
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        consumer = consumer2;
                                        arrayList = arrayList2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteCursor = queryFinalized2;
                                    if (sQLiteCursor != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                sparseArray3 = sparseArray4;
                                hashSet3 = hashSet4;
                            }
                            try {
                                int intValue = queryFinalized2.intValue(r9);
                                NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i5);
                                if (byteBufferValue2 != 0) {
                                    i2 = i5;
                                    try {
                                        TLRPC.TL_forumTopic TLdeserialize = TLRPC.TL_forumTopic.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r9), r9);
                                        if (TLdeserialize != null) {
                                            TLdeserialize.top_message = intValue;
                                            ArrayList arrayList4 = (ArrayList) sparseArray3.get(intValue);
                                            if (arrayList4 == null) {
                                                arrayList3 = new ArrayList();
                                                sparseArray3.put(intValue, arrayList3);
                                            } else {
                                                arrayList3 = arrayList4;
                                            }
                                            arrayList3.add(TLdeserialize);
                                            hashSet3.add(Integer.valueOf(intValue));
                                            arrayList2.add(TLdeserialize);
                                            NativeByteBuffer byteBufferValue3 = queryFinalized2.byteBufferValue(i4);
                                            TLdeserialize.topicStartMessage = TLRPC.Message.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                            byteBufferValue3.reuse();
                                            TLdeserialize.unread_count = queryFinalized2.intValue(3);
                                            TLdeserialize.read_inbox_max_id = queryFinalized2.intValue(4);
                                            TLdeserialize.unread_mentions_count = queryFinalized2.intValue(5);
                                            TLdeserialize.unread_reactions_count = queryFinalized2.intValue(6);
                                            TLdeserialize.read_outbox_max_id = queryFinalized2.intValue(7);
                                            int intValue2 = queryFinalized2.intValue(8) - 1;
                                            TLdeserialize.pinnedOrder = intValue2;
                                            TLdeserialize.pinned = intValue2 >= 0 ? i2 : 0;
                                            TLdeserialize.totalMessagesCount = queryFinalized2.intValue(9);
                                            TLdeserialize.nopaid_messages_exception = queryFinalized2.intValue(10) != 0 ? i2 : 0;
                                            TLdeserialize.unread_poll_votes_count = queryFinalized2.intValue(11);
                                        }
                                        byteBufferValue2.reuse();
                                    } catch (Exception e3) {
                                        e = e3;
                                        consumer = consumer2;
                                        arrayList = arrayList2;
                                        sQLiteCursor = queryFinalized2;
                                        z = i2;
                                        at7Var.p(e, z);
                                        if (sQLiteCursor != null) {
                                        }
                                        arrayList2 = arrayList;
                                        consumer.x(arrayList2);
                                        return;
                                    }
                                } else {
                                    i2 = i5;
                                }
                                sparseArray4 = sparseArray3;
                                hashSet4 = hashSet3;
                                i5 = i2;
                                i4 = 2;
                                r9 = 0;
                            } catch (Exception e4) {
                                e = e4;
                                i2 = i5;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            consumer = consumer2;
                            sQLiteCursor2 = queryFinalized2;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor2 = queryFinalized2;
                        }
                    }
                    int i9 = i5;
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    fv6 fv6Var3 = new fv6();
                    fv6 fv6Var4 = new fv6();
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        consumer = consumer2;
                        sQLiteCursor2 = queryFinalized2;
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = at7Var.b;
                        StringBuilder sb = new StringBuilder();
                        sb.append("SELECT mid, data, replydata FROM messages_v2 WHERE uid = ");
                        sb.append(j6);
                        sb.append(" AND mid IN (");
                        sQLiteCursor2 = queryFinalized2;
                        HashSet hashSet5 = hashSet4;
                        try {
                            try {
                                sb.append(TextUtils.join(",", hashSet5));
                                sb.append(")");
                                String sb2 = sb.toString();
                                consumer = consumer2;
                                int i10 = 0;
                                try {
                                    queryFinalized = sQLiteDatabase2.queryFinalized(sb2, new Object[0]);
                                    while (queryFinalized.next()) {
                                        try {
                                            int intValue3 = queryFinalized.intValue(i10);
                                            NativeByteBuffer byteBufferValue4 = queryFinalized.byteBufferValue(i9);
                                            if (byteBufferValue4 != null) {
                                                arrayList = arrayList2;
                                                try {
                                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                                    if (TLdeserialize2 != null) {
                                                        str3 = str7;
                                                        str4 = str8;
                                                        TLdeserialize2.readAttachPath(byteBufferValue4, mfe.h(at7Var.currentAccount).n);
                                                    } else {
                                                        str3 = str7;
                                                        str4 = str8;
                                                    }
                                                    byteBufferValue4.reuse();
                                                    hashSet5.remove(Integer.valueOf(intValue3));
                                                    sparseArray2 = sparseArray4;
                                                    ArrayList arrayList7 = (ArrayList) sparseArray2.get(intValue3);
                                                    if (arrayList7 != null) {
                                                        for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                                            ((TLRPC.TL_forumTopic) arrayList7.get(i11)).topMessage = TLdeserialize2;
                                                        }
                                                    }
                                                    at7.d(TLdeserialize2, arrayList5, arrayList6, null);
                                                    try {
                                                        messageReplyHeader = TLdeserialize2.reply_to;
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        hashSet2 = hashSet5;
                                                    }
                                                    if (messageReplyHeader != null && messageReplyHeader.reply_to_msg_id != 0 && at7.w0(TLdeserialize2.action)) {
                                                        if (queryFinalized.isNull(2) || (byteBufferValue = queryFinalized.byteBufferValue(2)) == null) {
                                                            hashSet2 = hashSet5;
                                                        } else {
                                                            TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                            TLdeserialize2.replyMessage = TLdeserialize3;
                                                            hashSet2 = hashSet5;
                                                            try {
                                                                TLdeserialize3.readAttachPath(byteBufferValue, at7Var.getUserConfig().n);
                                                                byteBufferValue.reuse();
                                                                TLRPC.Message message = TLdeserialize2.replyMessage;
                                                                if (message != null) {
                                                                    at7.d(message, arrayList5, arrayList6, null);
                                                                }
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                at7Var.p(e, true);
                                                                sparseArray4 = sparseArray2;
                                                                hashSet5 = hashSet2;
                                                                arrayList2 = arrayList;
                                                                str7 = str3;
                                                                str8 = str4;
                                                                i10 = 0;
                                                                i9 = 1;
                                                            }
                                                        }
                                                        if (TLdeserialize2.replyMessage == null) {
                                                            at7.c(TLdeserialize2, fv6Var3, fv6Var4);
                                                        }
                                                        sparseArray4 = sparseArray2;
                                                        hashSet5 = hashSet2;
                                                        arrayList2 = arrayList;
                                                        str7 = str3;
                                                        str8 = str4;
                                                        i10 = 0;
                                                        i9 = 1;
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    sQLiteCursor = sQLiteCursor2;
                                                    z = 1;
                                                    at7Var.p(e, z);
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    arrayList2 = arrayList;
                                                    consumer.x(arrayList2);
                                                    return;
                                                }
                                            } else {
                                                arrayList = arrayList2;
                                                str3 = str7;
                                                str4 = str8;
                                                sparseArray2 = sparseArray4;
                                            }
                                            hashSet2 = hashSet5;
                                            sparseArray4 = sparseArray2;
                                            hashSet5 = hashSet2;
                                            arrayList2 = arrayList;
                                            str7 = str3;
                                            str8 = str4;
                                            i10 = 0;
                                            i9 = 1;
                                        } catch (Exception e9) {
                                            e = e9;
                                            arrayList = arrayList2;
                                            sQLiteCursor = sQLiteCursor2;
                                            z = 1;
                                            at7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            arrayList2 = arrayList;
                                            consumer.x(arrayList2);
                                            return;
                                        }
                                    }
                                    arrayList = arrayList2;
                                    str = str7;
                                    str2 = str8;
                                    sparseArray = sparseArray4;
                                    hashSet = hashSet5;
                                } catch (Exception e10) {
                                    e = e10;
                                    arrayList = arrayList2;
                                    z = 1;
                                    sQLiteCursor = sQLiteCursor2;
                                    at7Var.p(e, z);
                                    if (sQLiteCursor != null) {
                                    }
                                    arrayList2 = arrayList;
                                    consumer.x(arrayList2);
                                    return;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                consumer = consumer2;
                            }
                            try {
                                queryFinalized.dispose();
                                if (!hashSet.isEmpty()) {
                                    ?? r8 = 0;
                                    SQLiteCursor queryFinalized3 = at7Var.b.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = " + j6 + str2 + TextUtils.join(",", hashSet) + str, new Object[0]);
                                    while (queryFinalized3.next()) {
                                        try {
                                            int intValue4 = queryFinalized3.intValue(r8);
                                            NativeByteBuffer byteBufferValue5 = queryFinalized3.byteBufferValue(1);
                                            if (byteBufferValue5 != 0) {
                                                TLRPC.Message TLdeserialize4 = TLRPC.Message.TLdeserialize(byteBufferValue5, byteBufferValue5.readInt32(r8), r8);
                                                if (TLdeserialize4 != null) {
                                                    fv6Var = fv6Var3;
                                                    fv6Var2 = fv6Var4;
                                                    try {
                                                        TLdeserialize4.readAttachPath(byteBufferValue5, mfe.h(at7Var.currentAccount).n);
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        at7Var.p(e, true);
                                                        size = arrayList.size();
                                                        i = 0;
                                                        while (i < size) {
                                                        }
                                                        arrayList2 = arrayList;
                                                        at7Var.O0(fv6Var, fv6Var2, arrayList5, arrayList6, 0);
                                                        ArrayList arrayList8 = new ArrayList();
                                                        ArrayList arrayList9 = new ArrayList();
                                                        if (!arrayList6.isEmpty()) {
                                                        }
                                                        if (arrayList5.isEmpty()) {
                                                        }
                                                        an.h3(new hr7(at7Var, arrayList9, arrayList8, b));
                                                        at7Var.N0(arrayList2, j6);
                                                        sQLiteCursor2.dispose();
                                                        consumer.x(arrayList2);
                                                        return;
                                                    }
                                                } else {
                                                    fv6Var = fv6Var3;
                                                    fv6Var2 = fv6Var4;
                                                }
                                                byteBufferValue5.reuse();
                                                hashSet.remove(Integer.valueOf(intValue4));
                                                at7.d(TLdeserialize4, arrayList5, arrayList6, null);
                                                ArrayList arrayList10 = (ArrayList) sparseArray.get(intValue4);
                                                if (arrayList10 != null) {
                                                    for (int i12 = 0; i12 < arrayList10.size(); i12++) {
                                                        ((TLRPC.TL_forumTopic) arrayList10.get(i12)).topMessage = TLdeserialize4;
                                                    }
                                                }
                                            } else {
                                                fv6Var = fv6Var3;
                                                fv6Var2 = fv6Var4;
                                            }
                                            fv6Var3 = fv6Var;
                                            fv6Var4 = fv6Var2;
                                            r8 = 0;
                                        } catch (Exception e13) {
                                            e = e13;
                                            fv6Var = fv6Var3;
                                            fv6Var2 = fv6Var4;
                                        }
                                    }
                                }
                                fv6Var = fv6Var3;
                                fv6Var2 = fv6Var4;
                                size = arrayList.size();
                                i = 0;
                                while (i < size) {
                                    ArrayList arrayList11 = arrayList;
                                    Object obj = arrayList11.get(i);
                                    i++;
                                    long n = dm3.n(((TLRPC.TL_forumTopic) obj).from_id);
                                    if (n != 0) {
                                        if (n > 0) {
                                            if (!arrayList5.contains(Long.valueOf(n))) {
                                                arrayList5.add(Long.valueOf(n));
                                            }
                                        } else if (!arrayList6.contains(Long.valueOf(n))) {
                                            arrayList6.add(Long.valueOf(n));
                                        }
                                    }
                                    arrayList = arrayList11;
                                }
                                arrayList2 = arrayList;
                                at7Var.O0(fv6Var, fv6Var2, arrayList5, arrayList6, 0);
                                ArrayList arrayList82 = new ArrayList();
                                ArrayList arrayList92 = new ArrayList();
                                if (!arrayList6.isEmpty()) {
                                    at7Var.S(TextUtils.join(",", arrayList6), arrayList82);
                                }
                                if (arrayList5.isEmpty()) {
                                    b = 0;
                                    at7Var.n0(arrayList5, arrayList92, false);
                                } else {
                                    b = 0;
                                }
                                an.h3(new hr7(at7Var, arrayList92, arrayList82, b));
                                at7Var.N0(arrayList2, j6);
                            } catch (Exception e14) {
                                e = e14;
                                z = 1;
                                sQLiteCursor = sQLiteCursor2;
                                at7Var.p(e, z);
                                if (sQLiteCursor != null) {
                                }
                                arrayList2 = arrayList;
                                consumer.x(arrayList2);
                                return;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            sQLiteCursor = sQLiteCursor2;
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    sQLiteCursor2.dispose();
                } catch (Exception e15) {
                    e = e15;
                    consumer = consumer2;
                    sQLiteCursor = null;
                    arrayList = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteCursor = null;
                }
                consumer.x(arrayList2);
                return;
            case 6:
                c58 c58Var = (c58) this.c;
                long j7 = this.b;
                t69 t69Var = (t69) this.d;
                HashSet hashSet6 = new HashSet();
                Iterator<Map.Entry<String, ?>> it = kq7.w1(c58Var.currentAccount).c4.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.startsWith("notify2_" + j7)) {
                        Integer z2 = Utilities.z(key.replace("notify2_" + j7, ""));
                        int intValue5 = z2.intValue();
                        if (intValue5 != 0 && c58Var.getMessagesController().t2(j7, intValue5, null) != c58Var.getMessagesController().t2(j7, 0L, null)) {
                            hashSet6.add(z2);
                        }
                    }
                }
                an.h3(new y18(t69Var, hashSet6, b2));
                return;
            case 7:
                tfa tfaVar = (tfa) this.c;
                TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.d;
                long j8 = this.b;
                tfaVar.getClass();
                if (tL_dialog.folder_id == 1) {
                    SharedPreferences.Editor edit = kq7.w1(tfaVar.currentAccount).c4.edit();
                    edit.putBoolean("dialog_bar_archived" + j8, true);
                    edit.commit();
                }
                tfaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                tfaVar.getMessagesController().y.add(tL_dialog);
                tfaVar.getMessagesController().o5(null);
                tfaVar.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                l9e l9eVar = (l9e) this.c;
                e38.f(l9eVar.currentAccount).k(e38.O1, (vh7) this.d, Boolean.FALSE, Boolean.valueOf(l9eVar.C(this.b)));
                return;
            case 9:
                l9e l9eVar2 = (l9e) this.c;
                long j9 = this.b;
                String str9 = (String) this.d;
                synchronized (l9eVar2) {
                    l9eVar2.d.put(Long.valueOf(j9), str9);
                    LongSparseArray longSparseArray = l9eVar2.a;
                    bool = Boolean.TRUE;
                    longSparseArray.put(j9, bool);
                    l9eVar2.J();
                }
                e38.f(l9eVar2.currentAccount).k(e38.R1, Long.valueOf(j9), bool);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                long j10 = this.b;
                v71[] v71VarArr = (v71[]) this.d;
                zArr[0] = false;
                if (j10 == -1) {
                    v71VarArr[0].setText(qo6.M0(2131743362, null));
                    qsd.X(v71VarArr[0], ord.j7, null);
                    return;
                } else {
                    v71VarArr[0].setText(qo6.a0(null, null, 2131746799, Long.valueOf(j10)));
                    qsd.X(v71VarArr[0], ord.q6, null);
                    return;
                }
            case 11:
                c50 c50Var = (c50) this.c;
                long j11 = this.b;
                Exception exc = (Exception) this.d;
                y50 y50Var = (y50) c50Var.c;
                if (j11 == y50Var.o) {
                    y50Var.n = null;
                    int i13 = y50Var.G;
                    if (i13 != 10 && i13 != 9) {
                        y50Var.h(exc);
                        return;
                    }
                    y50Var.h.a("capture error after session end", exc);
                    y50Var.c();
                    y50Var.v();
                    return;
                }
                return;
            case 12:
                b31 b31Var = (b31) this.c;
                e eVar = (e) this.d;
                long j12 = this.b;
                if (b31Var != null) {
                    b31Var.run();
                }
                if (eVar != null) {
                    eVar.presentFragment(rx1.ra(j12));
                    return;
                }
                return;
            case 13:
                long[] jArr = (long[]) this.c;
                long j13 = this.b;
                tk7 tk7Var = (tk7) this.d;
                jArr[0] = j13;
                tk7Var.run();
                return;
            case 14:
                rx1 rx1Var = (rx1) this.c;
                rx1Var.getMessagesController().p0(this.b, ((vh7) this.d).i1(), rx1Var.q6);
                return;
            case 15:
                bx1 bx1Var = (bx1) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                long j14 = this.b;
                rx1 rx1Var2 = bx1Var.a;
                i3 = ((e) rx1Var2).currentAccount;
                dl.q0(wpa.B(i3).p0(arrayList12, j14, false, false, true, 0, 0, null, -1, 0L, rx1Var2.t7(), rx1Var2.D5), null, rx1Var2);
                return;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                h12 h12Var = (h12) this.d;
                long j15 = this.b;
                float f = ChatActivityEnterView.s9;
                h12Var.run();
                y6h.c(chatActivityEnterView.U, j15);
                return;
            case 17:
                t42 t42Var = (t42) this.c;
                mgf I = dl.I(t42Var.getContext(), this.b, new w22(t42Var, (byte) 17), (krd) this.d);
                t42Var.q1 = I != null ? (d01) I.b : null;
                return;
            case 18:
                a();
                return;
            case 19:
                b();
                return;
            case 20:
                c();
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                f();
                return;
            case 24:
                g();
                return;
            case 25:
                h();
                return;
            case 26:
                i();
                return;
            case 27:
                ((c96) this.c).ae(this.b, (TLRPC.Chat) this.d);
                return;
            case 28:
                j();
                return;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                long j16 = this.b;
                ge6 ge6Var = (ge6) this.d;
                String str10 = LaunchActivity.I1;
                an.h3(new c56(launchActivity, at7.b0(launchActivity.S).j0(j16), ge6Var, b2));
                return;
        }
    }

    public /* synthetic */ zi2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
