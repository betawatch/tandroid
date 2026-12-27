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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yi2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        k92 k92Var;
        m92 m92Var = (m92) this.c;
        k92 k92Var2 = (k92) this.d;
        n92 n92Var = m92Var.T;
        if (!n92Var.N.M1 && m92Var.H == this.b && (k92Var = m92Var.J) == k92Var2) {
            n92Var.b0 = k92Var;
            n92Var.e0 = k92Var.a.a;
            n92Var.c0 = false;
            m92Var.K = 0.0f;
            m92Var.invalidate();
            ValueAnimator valueAnimator = n92Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            n92Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new i92(m92Var, (byte) 1));
            n92Var.d0.setDuration(200L);
            n92Var.d0.start();
            k92 k92Var3 = n92Var.b0;
            RectF e = k92Var3.e(k92Var3.c());
            RectF b = n92Var.b0.b();
            n92Var.V = (((n92Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            n92Var.U = (n92Var.T - e.top) / e.height();
            n92Var.W = b.width();
            n92Var.a0 = b.height();
            try {
                n92Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        gk2 gk2Var = (gk2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        gk2Var.getMessagesController().e0(gk2Var.Q, user);
        gk2Var.H0(this.b);
        if (gk2Var.n == null || user == null || !w51.a(gk2Var)) {
            return;
        }
        w51.D(gk2Var, user, gk2Var.n.title).j();
    }

    private final void c() {
        ((le3) this.c).g.c(lie.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        wm3 wm3Var = (wm3) this.c;
        vm3 vm3Var = (vm3) this.d;
        nob nobVar = wm3Var.s;
        ArrayList arrayList = wm3Var.y;
        yp3 yp3Var = wm3Var.i0;
        if (yp3Var == null || yp3Var.getParentActivity() == null) {
            return;
        }
        int i = vm3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((tm3) arrayList.get(i2)).c;
            if (j != aee.h(wm3Var.f).n && nobVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (vm3Var.J && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(vm3Var.I));
            z3 = false;
            z2 = true;
        } else if (vm3Var.J || !nobVar.K(vm3Var.I)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (nobVar.J(((tm3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((tm3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((tm3) arrayList.get(i4)).c;
                if (!vm3Var.J && nobVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == vm3Var.I) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        gvb orCreateStoryViewer = yp3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new hv((Object) wm3Var, this.b, (byte) 12));
        Context context = wm3Var.getContext();
        vob a = vob.a(wm3Var.h);
        a.e = new m71((byte) 4, wm3Var, z2);
        a.f = wm3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void e() {
        yp3 yp3Var = (yp3) this.c;
        e60 e60Var = (e60) this.d;
        if (yp3Var.K.bot_admin_rights == null) {
            e60Var.run();
        } else {
            yp3Var.getMessagesController().k5(-this.b, yp3Var.getMessagesController().b2(Long.valueOf(yp3Var.L)), yp3Var.K.bot_admin_rights, null, false, yp3Var, true, true, null, e60Var, new nq2(e60Var, (byte) 25));
        }
    }

    private final void f() {
        ((iq4) this.c).j.c(lie.a((Exception) this.d, this.b));
    }

    private final void g() {
        g55 g55Var = (g55) this.c;
        ((d55) this.d).d = null;
        g55Var.m(this.b);
    }

    private final void h() {
        w85 w85Var = (w85) this.c;
        ege egeVar = (ege) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        w85Var.dismiss();
        if (egeVar != null) {
            egeVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        nl5 nl5Var = (nl5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        nl5Var.getClass();
        p8c p8cVar = updates.update;
        int i = 0;
        if (p8cVar instanceof wbc) {
            TLRPC.Message message = ((wbc) p8cVar).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
        } else if (p8cVar instanceof kbc) {
            i = ((kbc) p8cVar).id;
        } else if (updates.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= updates.updates.size()) {
                    break;
                }
                p8c p8cVar2 = updates.updates.get(i2);
                if (p8cVar2 instanceof wbc) {
                    TLRPC.Message message2 = ((wbc) p8cVar2).message;
                    if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else {
                    if (p8cVar2 instanceof kbc) {
                        i = ((kbc) p8cVar2).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        vg2 vg2Var = nl5Var.S2;
        if (vg2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = vg2Var.k;
        Long valueOf = Long.valueOf(this.b);
        ug2 ug2Var = new ug2();
        ug2Var.a = i;
        ug2Var.b = true;
        ug2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, ug2Var);
        nl5Var.z0(true);
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            qx1 ra = qx1.ra(l.longValue());
            T.presentFragment(ra);
            TLRPC.Chat O0 = wp7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                an.i3(new sd6(ra, this.b, O0, (byte) 0), 250L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0601 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        Consumer consumer;
        ArrayList arrayList;
        boolean z;
        SQLiteCursor queryFinalized;
        ArrayList arrayList2;
        SparseArray sparseArray;
        HashSet hashSet;
        SQLiteCursor sQLiteCursor2;
        int i;
        ArrayList arrayList3;
        ArrayList arrayList4;
        dv6 dv6Var;
        dv6 dv6Var2;
        String sb;
        int i2;
        ArrayList arrayList5;
        dv6 dv6Var3;
        dv6 dv6Var4;
        String str;
        int size;
        int i3;
        byte b;
        String str2;
        String str3;
        String str4;
        SparseArray sparseArray2;
        NativeByteBuffer byteBufferValue;
        SparseArray sparseArray3;
        HashSet hashSet2;
        int i4;
        ArrayList arrayList6;
        Boolean bool;
        int i5;
        byte b2 = 6;
        byte b3 = 7;
        int i6 = 2;
        int i7 = 1;
        ?? r10 = 0;
        switch (this.a) {
            case 0:
                q28.f(((ej2) this.c).currentAccount).k(70, Long.valueOf(this.b), (TLRPC.UserFull) this.d);
                return;
            case 1:
                jq6 jq6Var = (jq6) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                jq6Var.K.e(j);
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                int i8 = 0;
                while (i8 < messages_messages.messages.size()) {
                    if (!(messages_messages.messages.get(i8).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                        messages_messages.messages.remove(i8);
                        i8--;
                    }
                    i8++;
                }
                jq6Var.getMessagesStorage().r1(messages_messages.users, messages_messages.chats, true, true);
                jq6Var.getMessagesController().q4(messages_messages.users, false);
                jq6Var.getMessagesController().j4(messages_messages.chats, false);
                jq6Var.c.k(j, messages_messages.messages);
                q28.e().k(q28.O4, Long.valueOf(j), Integer.valueOf(jq6Var.currentAccount));
                return;
            case 2:
                wp7 wp7Var = (wp7) this.c;
                long j2 = this.b;
                obc obcVar = (obc) this.d;
                int i9 = wp7Var.currentAccount;
                int i10 = obcVar.msg_id;
                String str5 = obcVar.public_data;
                long j3 = obcVar.public_data_hash;
                String str6 = obcVar.chat_data;
                for (c6f c6fVar : g6f.a.values()) {
                    if (!c6fVar.k && c6fVar.b == i9 && c6fVar.c == j2 && c6fVar.d == i10) {
                        if (str5 != null) {
                            c6fVar.s = j3;
                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = c6fVar.t;
                            if (tL_messageMediaWidget != null) {
                                tL_messageMediaWidget.public_data_hash = j3;
                            }
                        }
                        g6f.a(c6fVar, str6 != null ? g6f.C(str6) : c6fVar.q, str5 != null ? g6f.C(str5) : c6fVar.r);
                    }
                }
                return;
            case 3:
                wp7 wp7Var2 = (wp7) this.c;
                xjc xjcVar = (xjc) this.d;
                long j4 = this.b;
                wp7Var2.q4(xjcVar.users, false);
                vs0.b(wp7Var2.currentAccount).c(-j4, xjcVar.bot_id, xjcVar.query_id, false);
                return;
            case 4:
                wp7 wp7Var3 = (wp7) this.c;
                clc clcVar = (clc) this.d;
                long j5 = this.b;
                wp7Var3.q4(clcVar.updates.users, false);
                wp7Var3.j4(clcVar.updates.chats, false);
                dl.f(wp7Var3.currentAccount, wp7Var3.O0(Long.valueOf(j5)), clcVar);
                return;
            case 5:
                ms7 ms7Var = (ms7) this.c;
                long j6 = this.b;
                Consumer consumer2 = (Consumer) this.d;
                String str7 = ")";
                String str8 = " AND mid IN (";
                String str9 = ",";
                try {
                    SQLiteDatabase sQLiteDatabase = ms7Var.b;
                    Locale locale = Locale.US;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT top_message, data, topic_message, unread_count, max_read_id, unread_mentions, unread_reactions, read_outbox, pinned, total_messages_count, nopaid_messages_exception, unread_poll_votes FROM topics WHERE did = " + j6 + " ORDER BY pinned ASC", new Object[0]);
                    arrayList2 = null;
                    sparseArray = null;
                    hashSet = null;
                    while (queryFinalized.next()) {
                        try {
                            if (arrayList2 == null) {
                                try {
                                    try {
                                        ArrayList arrayList7 = new ArrayList();
                                        try {
                                            sparseArray3 = new SparseArray();
                                            hashSet2 = new HashSet();
                                            arrayList2 = arrayList7;
                                        } catch (Exception e) {
                                            e = e;
                                            consumer = consumer2;
                                            sQLiteCursor = queryFinalized;
                                            z = i7;
                                            arrayList = arrayList7;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        consumer = consumer2;
                                        sQLiteCursor = queryFinalized;
                                        arrayList = arrayList2;
                                        z = i7;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    sQLiteCursor = queryFinalized;
                                    if (sQLiteCursor != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                sparseArray3 = sparseArray;
                                hashSet2 = hashSet;
                            }
                            try {
                                int intValue = queryFinalized.intValue(r10);
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(i7);
                                if (byteBufferValue2 != 0) {
                                    i4 = i7;
                                    try {
                                        TLRPC.TL_forumTopic TLdeserialize = TLRPC.TL_forumTopic.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r10), r10);
                                        if (TLdeserialize != null) {
                                            TLdeserialize.top_message = intValue;
                                            ArrayList arrayList8 = (ArrayList) sparseArray3.get(intValue);
                                            if (arrayList8 == null) {
                                                arrayList6 = new ArrayList();
                                                sparseArray3.put(intValue, arrayList6);
                                            } else {
                                                arrayList6 = arrayList8;
                                            }
                                            arrayList6.add(TLdeserialize);
                                            hashSet2.add(Integer.valueOf(intValue));
                                            arrayList2.add(TLdeserialize);
                                            NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(i6);
                                            TLdeserialize.topicStartMessage = TLRPC.Message.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                            byteBufferValue3.reuse();
                                            TLdeserialize.unread_count = queryFinalized.intValue(3);
                                            TLdeserialize.read_inbox_max_id = queryFinalized.intValue(4);
                                            TLdeserialize.unread_mentions_count = queryFinalized.intValue(5);
                                            TLdeserialize.unread_reactions_count = queryFinalized.intValue(6);
                                            TLdeserialize.read_outbox_max_id = queryFinalized.intValue(7);
                                            int intValue2 = queryFinalized.intValue(8) - 1;
                                            TLdeserialize.pinnedOrder = intValue2;
                                            TLdeserialize.pinned = intValue2 >= 0 ? i4 : 0;
                                            TLdeserialize.totalMessagesCount = queryFinalized.intValue(9);
                                            TLdeserialize.nopaid_messages_exception = queryFinalized.intValue(10) != 0 ? i4 : 0;
                                            TLdeserialize.unread_poll_votes_count = queryFinalized.intValue(11);
                                        }
                                        byteBufferValue2.reuse();
                                    } catch (Exception e3) {
                                        e = e3;
                                        consumer = consumer2;
                                        sQLiteCursor = queryFinalized;
                                        arrayList = arrayList2;
                                        z = i4;
                                        try {
                                            ms7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            consumer.x(arrayList);
                                            return;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            throw th;
                                        }
                                    }
                                } else {
                                    i4 = i7;
                                }
                                sparseArray = sparseArray3;
                                hashSet = hashSet2;
                                i7 = i4;
                                i6 = 2;
                                r10 = 0;
                            } catch (Exception e4) {
                                e = e4;
                                i4 = i7;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            consumer = consumer2;
                            sQLiteCursor2 = queryFinalized;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor2 = queryFinalized;
                        }
                    }
                    i = i7;
                    arrayList3 = new ArrayList();
                    arrayList4 = new ArrayList();
                    dv6Var = new dv6();
                    dv6Var2 = new dv6();
                } catch (Exception e6) {
                    e = e6;
                    consumer = consumer2;
                    arrayList = null;
                    sQLiteCursor = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteCursor = null;
                }
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    SQLiteDatabase sQLiteDatabase2 = ms7Var.b;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SELECT mid, data, replydata FROM messages_v2 WHERE uid = ");
                    sb2.append(j6);
                    sb2.append(" AND mid IN (");
                    sQLiteCursor2 = queryFinalized;
                    HashSet hashSet3 = hashSet;
                    try {
                        try {
                            sb2.append(TextUtils.join(",", hashSet3));
                            sb2.append(")");
                            sb = sb2.toString();
                            consumer = consumer2;
                            i2 = 0;
                        } catch (Exception e7) {
                            e = e7;
                            consumer = consumer2;
                        }
                        try {
                            SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized(sb, new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    int intValue3 = queryFinalized2.intValue(i2);
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(i);
                                    if (byteBufferValue4 != null) {
                                        arrayList5 = arrayList2;
                                        try {
                                            TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                            if (TLdeserialize2 != null) {
                                                str3 = str7;
                                                str4 = str8;
                                                TLdeserialize2.readAttachPath(byteBufferValue4, aee.h(ms7Var.currentAccount).n);
                                            } else {
                                                str3 = str7;
                                                str4 = str8;
                                            }
                                            byteBufferValue4.reuse();
                                            hashSet3.remove(Integer.valueOf(intValue3));
                                            sparseArray2 = sparseArray;
                                            ArrayList arrayList9 = (ArrayList) sparseArray2.get(intValue3);
                                            if (arrayList9 != null) {
                                                for (int i11 = 0; i11 < arrayList9.size(); i11++) {
                                                    ((TLRPC.TL_forumTopic) arrayList9.get(i11)).topMessage = TLdeserialize2;
                                                }
                                            }
                                            ms7.d(TLdeserialize2, arrayList3, arrayList4, null);
                                            try {
                                                TLRPC.MessageReplyHeader messageReplyHeader = TLdeserialize2.reply_to;
                                                if (messageReplyHeader == null || messageReplyHeader.reply_to_msg_id == 0 || !ms7.w0(TLdeserialize2.action)) {
                                                    str2 = str9;
                                                } else {
                                                    if (queryFinalized2.isNull(2) || (byteBufferValue = queryFinalized2.byteBufferValue(2)) == null) {
                                                        str2 = str9;
                                                    } else {
                                                        TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        TLdeserialize2.replyMessage = TLdeserialize3;
                                                        str2 = str9;
                                                        try {
                                                            TLdeserialize3.readAttachPath(byteBufferValue, ms7Var.getUserConfig().n);
                                                            byteBufferValue.reuse();
                                                            TLRPC.Message message = TLdeserialize2.replyMessage;
                                                            if (message != null) {
                                                                ms7.d(message, arrayList3, arrayList4, null);
                                                            }
                                                        } catch (Exception e8) {
                                                            e = e8;
                                                            ms7Var.p(e, true);
                                                            sparseArray = sparseArray2;
                                                            arrayList2 = arrayList5;
                                                            str7 = str3;
                                                            str8 = str4;
                                                            str9 = str2;
                                                            i2 = 0;
                                                            i = 1;
                                                        }
                                                    }
                                                    if (TLdeserialize2.replyMessage == null) {
                                                        ms7.c(TLdeserialize2, dv6Var, dv6Var2);
                                                    }
                                                }
                                            } catch (Exception e9) {
                                                e = e9;
                                                str2 = str9;
                                            }
                                        } catch (Exception e10) {
                                            e = e10;
                                            sQLiteCursor = sQLiteCursor2;
                                            arrayList = arrayList5;
                                            z = 1;
                                            ms7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            consumer.x(arrayList);
                                            return;
                                        }
                                    } else {
                                        arrayList5 = arrayList2;
                                        str2 = str9;
                                        str3 = str7;
                                        str4 = str8;
                                        sparseArray2 = sparseArray;
                                    }
                                    sparseArray = sparseArray2;
                                    arrayList2 = arrayList5;
                                    str7 = str3;
                                    str8 = str4;
                                    str9 = str2;
                                    i2 = 0;
                                    i = 1;
                                } catch (Exception e11) {
                                    e = e11;
                                    arrayList5 = arrayList2;
                                    sQLiteCursor = sQLiteCursor2;
                                    arrayList = arrayList5;
                                    z = 1;
                                    ms7Var.p(e, z);
                                    if (sQLiteCursor != null) {
                                    }
                                    consumer.x(arrayList);
                                    return;
                                }
                            }
                            arrayList5 = arrayList2;
                            String str10 = str9;
                            String str11 = str7;
                            String str12 = str8;
                            SparseArray sparseArray4 = sparseArray;
                            try {
                                queryFinalized2.dispose();
                                if (hashSet3.isEmpty()) {
                                    dv6Var3 = dv6Var;
                                    dv6Var4 = dv6Var2;
                                    str = str10;
                                } else {
                                    SQLiteDatabase sQLiteDatabase3 = ms7Var.b;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("SELECT mid, data FROM messages_topics WHERE uid = ");
                                    sb3.append(j6);
                                    sb3.append(str12);
                                    str = str10;
                                    sb3.append(TextUtils.join(str, hashSet3));
                                    sb3.append(str11);
                                    ?? r9 = 0;
                                    SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized(sb3.toString(), new Object[0]);
                                    while (queryFinalized3.next()) {
                                        try {
                                            int intValue4 = queryFinalized3.intValue(r9);
                                            NativeByteBuffer byteBufferValue5 = queryFinalized3.byteBufferValue(1);
                                            if (byteBufferValue5 != 0) {
                                                TLRPC.Message TLdeserialize4 = TLRPC.Message.TLdeserialize(byteBufferValue5, byteBufferValue5.readInt32(r9), r9);
                                                if (TLdeserialize4 != null) {
                                                    dv6Var3 = dv6Var;
                                                    dv6Var4 = dv6Var2;
                                                    try {
                                                        TLdeserialize4.readAttachPath(byteBufferValue5, aee.h(ms7Var.currentAccount).n);
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        ms7Var.p(e, true);
                                                        size = arrayList5.size();
                                                        i3 = 0;
                                                        while (true) {
                                                            arrayList = arrayList5;
                                                            if (i3 >= size) {
                                                            }
                                                            e = e;
                                                            sQLiteCursor = sQLiteCursor2;
                                                            z = 1;
                                                            ms7Var.p(e, z);
                                                            if (sQLiteCursor != null) {
                                                            }
                                                            consumer.x(arrayList);
                                                            return;
                                                            arrayList5 = arrayList;
                                                        }
                                                    }
                                                } else {
                                                    dv6Var3 = dv6Var;
                                                    dv6Var4 = dv6Var2;
                                                }
                                                byteBufferValue5.reuse();
                                                hashSet3.remove(Integer.valueOf(intValue4));
                                                ms7.d(TLdeserialize4, arrayList3, arrayList4, null);
                                                ArrayList arrayList10 = (ArrayList) sparseArray4.get(intValue4);
                                                if (arrayList10 != null) {
                                                    for (int i12 = 0; i12 < arrayList10.size(); i12++) {
                                                        ((TLRPC.TL_forumTopic) arrayList10.get(i12)).topMessage = TLdeserialize4;
                                                    }
                                                }
                                            } else {
                                                dv6Var3 = dv6Var;
                                                dv6Var4 = dv6Var2;
                                            }
                                            dv6Var = dv6Var3;
                                            dv6Var2 = dv6Var4;
                                            r9 = 0;
                                        } catch (Exception e13) {
                                            e = e13;
                                            dv6Var3 = dv6Var;
                                            dv6Var4 = dv6Var2;
                                        }
                                    }
                                    dv6Var3 = dv6Var;
                                    dv6Var4 = dv6Var2;
                                }
                                size = arrayList5.size();
                                i3 = 0;
                            } catch (Exception e14) {
                                e = e14;
                                arrayList = arrayList5;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            arrayList = arrayList2;
                            sQLiteCursor = sQLiteCursor2;
                            z = 1;
                            ms7Var.p(e, z);
                            if (sQLiteCursor != null) {
                            }
                            consumer.x(arrayList);
                            return;
                        }
                        while (true) {
                            arrayList = arrayList5;
                            if (i3 >= size) {
                                try {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    long n = cm3.n(((TLRPC.TL_forumTopic) obj).from_id);
                                    if (n != 0) {
                                        if (n > 0) {
                                            if (!arrayList3.contains(Long.valueOf(n))) {
                                                arrayList3.add(Long.valueOf(n));
                                            }
                                        } else if (!arrayList4.contains(Long.valueOf(n))) {
                                            arrayList4.add(Long.valueOf(n));
                                        }
                                    }
                                    arrayList5 = arrayList;
                                } catch (Exception e16) {
                                    e = e16;
                                }
                            } else {
                                ms7Var.O0(dv6Var3, dv6Var4, arrayList3, arrayList4, 0);
                                ArrayList arrayList11 = new ArrayList();
                                ArrayList arrayList12 = new ArrayList();
                                if (!arrayList4.isEmpty()) {
                                    ms7Var.S(TextUtils.join(str, arrayList4), arrayList11);
                                }
                                if (arrayList3.isEmpty()) {
                                    b = 0;
                                } else {
                                    b = 0;
                                    ms7Var.n0(arrayList3, arrayList12, false);
                                }
                                an.h3(new tq7(ms7Var, arrayList12, arrayList11, b));
                                ms7Var.N0(arrayList, j6);
                            }
                            e = e16;
                            sQLiteCursor = sQLiteCursor2;
                            z = 1;
                            ms7Var.p(e, z);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            consumer.x(arrayList);
                            return;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        sQLiteCursor = sQLiteCursor2;
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                }
                consumer = consumer2;
                sQLiteCursor2 = queryFinalized;
                arrayList = arrayList2;
                sQLiteCursor2.dispose();
                consumer.x(arrayList);
                return;
            case 6:
                o48 o48Var = (o48) this.c;
                long j7 = this.b;
                u59 u59Var = (u59) this.d;
                HashSet hashSet4 = new HashSet();
                Iterator<Map.Entry<String, ?>> it = wp7.w1(o48Var.currentAccount).c4.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.startsWith("notify2_" + j7)) {
                        Integer z2 = Utilities.z(key.replace("notify2_" + j7, ""));
                        int intValue5 = z2.intValue();
                        if (intValue5 != 0 && o48Var.getMessagesController().t2(j7, intValue5, null) != o48Var.getMessagesController().t2(j7, 0L, null)) {
                            hashSet4.add(z2);
                        }
                    }
                }
                an.h3(new n18(u59Var, hashSet4, b2));
                return;
            case 7:
                uea ueaVar = (uea) this.c;
                TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.d;
                long j8 = this.b;
                ueaVar.getClass();
                if (tL_dialog.folder_id == 1) {
                    SharedPreferences.Editor edit = wp7.w1(ueaVar.currentAccount).c4.edit();
                    edit.putBoolean("dialog_bar_archived" + j8, true);
                    edit.commit();
                }
                ueaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                ueaVar.getMessagesController().y.add(tL_dialog);
                ueaVar.getMessagesController().o5(null);
                ueaVar.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                z7e z7eVar = (z7e) this.c;
                q28.f(z7eVar.currentAccount).k(q28.O1, (hh7) this.d, Boolean.FALSE, Boolean.valueOf(z7eVar.C(this.b)));
                return;
            case 9:
                z7e z7eVar2 = (z7e) this.c;
                long j9 = this.b;
                String str13 = (String) this.d;
                synchronized (z7eVar2) {
                    z7eVar2.d.put(Long.valueOf(j9), str13);
                    LongSparseArray longSparseArray = z7eVar2.a;
                    bool = Boolean.TRUE;
                    longSparseArray.put(j9, bool);
                    z7eVar2.J();
                }
                q28.f(z7eVar2.currentAccount).k(q28.R1, Long.valueOf(j9), bool);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                long j10 = this.b;
                u71[] u71VarArr = (u71[]) this.d;
                zArr[0] = false;
                if (j10 == -1) {
                    u71VarArr[0].setText(oo6.M0(2131743362, null));
                    hrd.X(u71VarArr[0], fqd.j7, null);
                    return;
                } else {
                    u71VarArr[0].setText(oo6.a0(null, null, 2131746799, Long.valueOf(j10)));
                    hrd.X(u71VarArr[0], fqd.q6, null);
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
                a31 a31Var = (a31) this.c;
                e eVar = (e) this.d;
                long j12 = this.b;
                if (a31Var != null) {
                    a31Var.run();
                }
                if (eVar != null) {
                    eVar.presentFragment(qx1.ra(j12));
                    return;
                }
                return;
            case 13:
                long[] jArr = (long[]) this.c;
                long j13 = this.b;
                ek7 ek7Var = (ek7) this.d;
                jArr[0] = j13;
                ek7Var.run();
                return;
            case 14:
                qx1 qx1Var = (qx1) this.c;
                qx1Var.getMessagesController().p0(this.b, ((hh7) this.d).i1(), qx1Var.q6);
                return;
            case 15:
                ax1 ax1Var = (ax1) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                long j14 = this.b;
                qx1 qx1Var2 = ax1Var.a;
                i5 = ((e) qx1Var2).currentAccount;
                dl.q0(xoa.B(i5).p0(arrayList13, j14, false, false, true, 0, 0, null, -1, 0L, qx1Var2.t7(), qx1Var2.D5), null, qx1Var2);
                return;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                g12 g12Var = (g12) this.d;
                long j15 = this.b;
                float f = ChatActivityEnterView.s9;
                g12Var.run();
                k5h.c(chatActivityEnterView.U, j15);
                return;
            case 17:
                s42 s42Var = (s42) this.c;
                xef I = dl.I(s42Var.getContext(), this.b, new v22(s42Var, (byte) 17), (bqd) this.d);
                s42Var.q1 = I != null ? (d01) I.b : null;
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
                ((a96) this.c).ae(this.b, (TLRPC.Chat) this.d);
                return;
            case 28:
                j();
                return;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                long j16 = this.b;
                ee6 ee6Var = (ee6) this.d;
                String str14 = LaunchActivity.I1;
                an.h3(new a56(launchActivity, ms7.b0(launchActivity.S).j0(j16), ee6Var, b3));
                return;
        }
    }

    public /* synthetic */ yi2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
