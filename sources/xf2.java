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
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xf2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        yu1 yu1Var = (yu1) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ov1 ov1Var = yu1Var.a;
        i = ((e) ov1Var).currentAccount;
        ij.q0(nca.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, ov1Var.i7(), ov1Var.y5), null, ov1Var);
    }

    private final void b() {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        zy1 zy1Var = (zy1) this.d;
        int i = ChatActivityEnterView.X7;
        zy1Var.run();
        r4f.c(chatActivityEnterView.R, this.b);
    }

    private final void c() {
        j22 j22Var = (j22) this.c;
        red I = ij.I(j22Var.getContext(), this.b, new l02(j22Var, (byte) 17), (ysb) this.d);
        j22Var.n1 = I != null ? (yx0) I.a : null;
    }

    private final void d() {
        z62 z62Var;
        b72 b72Var = (b72) this.c;
        z62 z62Var2 = (z62) this.d;
        c72 c72Var = b72Var.Q;
        if (!c72Var.K.J1 && b72Var.E == this.b && (z62Var = b72Var.G) == z62Var2) {
            c72Var.V = z62Var;
            c72Var.b0 = z62Var.a.a;
            c72Var.W = false;
            b72Var.H = 0.0f;
            b72Var.invalidate();
            ValueAnimator valueAnimator = c72Var.a0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            c72Var.a0 = ofFloat;
            ofFloat.addUpdateListener(new x62(b72Var, (byte) 1));
            c72Var.a0.setDuration(200L);
            c72Var.a0.start();
            z62 z62Var3 = c72Var.V;
            RectF e = z62Var3.e(z62Var3.c());
            RectF b = c72Var.V.b();
            c72Var.S = (((c72Var.P - e.left) / e.width()) + 0.5f) / 2.0f;
            c72Var.R = (c72Var.Q - e.top) / e.height();
            c72Var.T = b.width();
            c72Var.U = b.height();
            try {
                c72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        eh2 eh2Var = (eh2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        eh2Var.getMessagesController().d0(eh2Var.N, user);
        eh2Var.y0(this.b);
        if (eh2Var.n == null || user == null || !p31.a(eh2Var)) {
            return;
        }
        p31.D(eh2Var, user, eh2Var.n.title).j();
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        uh3 uh3Var = (uh3) this.c;
        th3 th3Var = (th3) this.d;
        dbb dbbVar = uh3Var.s;
        ArrayList arrayList = uh3Var.y;
        yk3 yk3Var = uh3Var.f0;
        if (yk3Var == null || yk3Var.getParentActivity() == null) {
            return;
        }
        int i = th3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((rh3) arrayList.get(i2)).c;
            if (j != bgc.h(uh3Var.f).n && dbbVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (th3Var.G && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(th3Var.F));
            z3 = false;
            z2 = true;
        } else if (th3Var.G || !dbbVar.K(th3Var.F)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (dbbVar.J(((rh3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((rh3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((rh3) arrayList.get(i4)).c;
                if (!th3Var.G && dbbVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == th3Var.F) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        nhb orCreateStoryViewer = yk3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new ht((Object) uh3Var, this.b, (byte) 13));
        Context context = uh3Var.getContext();
        lbb a = lbb.a(uh3Var.h);
        a.e = new f51((byte) 4, uh3Var, z2);
        a.f = uh3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void g() {
        yk3 yk3Var = (yk3) this.c;
        x30 x30Var = (x30) this.d;
        if (yk3Var.H.bot_admin_rights == null) {
            x30Var.run();
        } else {
            yk3Var.getMessagesController().d5(-this.b, yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.I)), yk3Var.H.bot_admin_rights, null, false, yk3Var, true, true, null, x30Var, new ku2(x30Var, (byte) 24));
        }
    }

    private final void h() {
        n05 n05Var = (n05) this.c;
        shc shcVar = (shc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        n05Var.dismiss();
        if (shcVar != null) {
            shcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        jc5 jc5Var = (jc5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        jc5Var.getClass();
        TLRPC.Update update = updates.update;
        int i = 0;
        if (update instanceof TL_update.TL_updateNewMessage) {
            TLRPC.Message message = ((TL_update.TL_updateNewMessage) update).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
        } else if (update instanceof TL_update.TL_updateMessageID) {
            i = ((TL_update.TL_updateMessageID) update).id;
        } else if (updates.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= updates.updates.size()) {
                    break;
                }
                TLRPC.Update update2 = updates.updates.get(i2);
                if (update2 instanceof TL_update.TL_updateNewMessage) {
                    TLRPC.Message message2 = ((TL_update.TL_updateNewMessage) update2).message;
                    if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else {
                    if (update2 instanceof TL_update.TL_updateMessageID) {
                        i = ((TL_update.TL_updateMessageID) update2).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        yd2 yd2Var = jc5Var.P2;
        if (yd2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = yd2Var.k;
        Long valueOf = Long.valueOf(this.b);
        xd2 xd2Var = new xd2();
        xd2Var.a = i;
        xd2Var.b = true;
        xd2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, xd2Var);
        jc5Var.y0(true);
    }

    private final void j() {
        ((lz5) this.c).Fd(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            ov1 fa = ov1.fa(l.longValue());
            S.presentFragment(fa);
            TLRPC.Chat M0 = fg7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                gl.e3(new b46(fa, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        m46 m46Var = (m46) this.d;
        String str = LaunchActivity.C1;
        gl.d3(new vv5(launchActivity, vi7.a0(launchActivity.P).i0(this.b), m46Var, (byte) 9));
    }

    private final void m() {
        bg6 bg6Var = (bg6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (bg6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            byte b = 0;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            bg6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
            bg6Var.getMessagesController().j4(messages_messages.users, false);
            bg6Var.getMessagesController().c4(messages_messages.chats, false);
            gl6 gl6Var = bg6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            gl6Var.k(j, arrayList);
            bg6Var.getNotificationCenter().k(nr7.I4, Long.valueOf(j));
            bg6Var.j0(messages_messages.messages);
            bg6Var.getLocationController().j(bg6Var.m0);
            if (bg6Var.Q0 == null) {
                kf6 kf6Var = new kf6(bg6Var, b);
                bg6Var.Q0 = kf6Var;
                gl.e3(kf6Var, 5000L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x062d  */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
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
        byte b;
        SparseArray sparseArray;
        String str3;
        String str4;
        SQLiteCursor sQLiteCursor3;
        NativeByteBuffer byteBufferValue;
        SparseArray sparseArray2;
        HashSet hashSet;
        int i;
        ArrayList arrayList3;
        Boolean bool;
        byte b2 = 11;
        int i2 = 2;
        int i3 = 1;
        ?? r9 = 0;
        switch (this.a) {
            case 0:
                nr7.f(((dg2) this.c).currentAccount).k(68, Long.valueOf(this.b), (TLRPC.UserFull) this.d);
                return;
            case 1:
                pg6 pg6Var = (pg6) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                pg6Var.H.e(j);
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                int i4 = 0;
                while (i4 < messages_messages.messages.size()) {
                    if (!(messages_messages.messages.get(i4).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                        messages_messages.messages.remove(i4);
                        i4--;
                    }
                    i4++;
                }
                pg6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                pg6Var.getMessagesController().j4(messages_messages.users, false);
                pg6Var.getMessagesController().c4(messages_messages.chats, false);
                pg6Var.c.k(j, messages_messages.messages);
                nr7.e().k(nr7.I4, Long.valueOf(j), Integer.valueOf(pg6Var.currentAccount));
                return;
            case 2:
                fg7 fg7Var = (fg7) this.c;
                long j2 = this.b;
                TL_update.TL_updateMessageWidgetData tL_updateMessageWidgetData = (TL_update.TL_updateMessageWidgetData) this.d;
                int i5 = fg7Var.currentAccount;
                int i6 = tL_updateMessageWidgetData.msg_id;
                String str5 = tL_updateMessageWidgetData.public_data;
                long j3 = tL_updateMessageWidgetData.public_data_hash;
                String str6 = tL_updateMessageWidgetData.chat_data;
                for (z5d z5dVar : d6d.a.values()) {
                    if (!z5dVar.k && z5dVar.b == i5 && z5dVar.c == j2 && z5dVar.d == i6) {
                        if (str5 != null) {
                            z5dVar.s = j3;
                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = z5dVar.t;
                            if (tL_messageMediaWidget != null) {
                                tL_messageMediaWidget.public_data_hash = j3;
                            }
                        }
                        d6d.a(z5dVar, str6 != null ? d6d.D(str6) : z5dVar.q, str5 != null ? d6d.D(str5) : z5dVar.r);
                    }
                }
                return;
            case 3:
                fg7 fg7Var2 = (fg7) this.c;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.d;
                long j4 = this.b;
                fg7Var2.j4(tL_chatInviteJoinResultWebView.users, false);
                mq0.b(fg7Var2.currentAccount).c(-j4, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 4:
                fg7 fg7Var3 = (fg7) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.d;
                long j5 = this.b;
                fg7Var3.j4(tL_messages_invitedUsers.updates.users, false);
                fg7Var3.c4(tL_messages_invitedUsers.updates.chats, false);
                ij.f(fg7Var3.currentAccount, fg7Var3.M0(Long.valueOf(j5)), tL_messages_invitedUsers);
                return;
            case 5:
                vi7 vi7Var = (vi7) this.c;
                long j6 = this.b;
                Consumer consumer2 = (Consumer) this.d;
                String str7 = ")";
                String str8 = " AND mid IN (";
                try {
                    SQLiteDatabase sQLiteDatabase = vi7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT top_message, data, topic_message, unread_count, max_read_id, unread_mentions, unread_reactions, read_outbox, pinned, total_messages_count, nopaid_messages_exception, unread_poll_votes FROM topics WHERE did = " + j6 + " ORDER BY pinned ASC", new Object[0]);
                    arrayList2 = null;
                    SparseArray sparseArray3 = null;
                    HashSet hashSet2 = null;
                    while (queryFinalized2.next()) {
                        try {
                            if (arrayList2 == null) {
                                try {
                                    try {
                                        ArrayList arrayList4 = new ArrayList();
                                        try {
                                            sparseArray2 = new SparseArray();
                                            hashSet = new HashSet();
                                            arrayList2 = arrayList4;
                                        } catch (Exception e) {
                                            e = e;
                                            consumer = consumer2;
                                            sQLiteCursor = queryFinalized2;
                                            z = i3;
                                            arrayList = arrayList4;
                                            try {
                                                vi7Var.p(e, z);
                                                if (sQLiteCursor != null) {
                                                }
                                                arrayList2 = arrayList;
                                                consumer.x(arrayList2);
                                                return;
                                            } catch (Throwable th) {
                                                th = th;
                                                if (sQLiteCursor != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sQLiteCursor = queryFinalized2;
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    consumer = consumer2;
                                    arrayList = arrayList2;
                                    sQLiteCursor = queryFinalized2;
                                    z = i3;
                                }
                            } else {
                                sparseArray2 = sparseArray3;
                                hashSet = hashSet2;
                            }
                            try {
                                int intValue = queryFinalized2.intValue(r9);
                                NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i3);
                                if (byteBufferValue2 != 0) {
                                    i = i3;
                                    try {
                                        TLRPC.TL_forumTopic TLdeserialize = TLRPC.TL_forumTopic.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r9), r9);
                                        if (TLdeserialize != null) {
                                            TLdeserialize.top_message = intValue;
                                            ArrayList arrayList5 = (ArrayList) sparseArray2.get(intValue);
                                            if (arrayList5 == null) {
                                                arrayList3 = new ArrayList();
                                                sparseArray2.put(intValue, arrayList3);
                                            } else {
                                                arrayList3 = arrayList5;
                                            }
                                            arrayList3.add(TLdeserialize);
                                            hashSet.add(Integer.valueOf(intValue));
                                            arrayList2.add(TLdeserialize);
                                            NativeByteBuffer byteBufferValue3 = queryFinalized2.byteBufferValue(i2);
                                            TLdeserialize.topicStartMessage = TLRPC.Message.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                            byteBufferValue3.reuse();
                                            TLdeserialize.unread_count = queryFinalized2.intValue(3);
                                            TLdeserialize.read_inbox_max_id = queryFinalized2.intValue(4);
                                            TLdeserialize.unread_mentions_count = queryFinalized2.intValue(5);
                                            TLdeserialize.unread_reactions_count = queryFinalized2.intValue(6);
                                            TLdeserialize.read_outbox_max_id = queryFinalized2.intValue(7);
                                            int intValue2 = queryFinalized2.intValue(8) - 1;
                                            TLdeserialize.pinnedOrder = intValue2;
                                            TLdeserialize.pinned = intValue2 >= 0 ? i : 0;
                                            TLdeserialize.totalMessagesCount = queryFinalized2.intValue(9);
                                            TLdeserialize.nopaid_messages_exception = queryFinalized2.intValue(10) != 0 ? i : 0;
                                            TLdeserialize.unread_poll_votes_count = queryFinalized2.intValue(11);
                                        }
                                        byteBufferValue2.reuse();
                                    } catch (Exception e3) {
                                        e = e3;
                                        consumer = consumer2;
                                        arrayList = arrayList2;
                                        sQLiteCursor = queryFinalized2;
                                        z = i;
                                        vi7Var.p(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        arrayList2 = arrayList;
                                        consumer.x(arrayList2);
                                        return;
                                    }
                                } else {
                                    i = i3;
                                }
                                sparseArray3 = sparseArray2;
                                hashSet2 = hashSet;
                                i3 = i;
                                i2 = 2;
                                r9 = 0;
                            } catch (Exception e4) {
                                e = e4;
                                i = i3;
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
                    int i7 = i3;
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    gl6 gl6Var = new gl6();
                    gl6 gl6Var2 = new gl6();
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        consumer = consumer2;
                        sQLiteCursor2 = queryFinalized2;
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = vi7Var.b;
                        StringBuilder sb = new StringBuilder();
                        sb.append("SELECT mid, data, replydata FROM messages_v2 WHERE uid = ");
                        sb.append(j6);
                        sb.append(" AND mid IN (");
                        sQLiteCursor2 = queryFinalized2;
                        HashSet hashSet3 = hashSet2;
                        try {
                            try {
                                sb.append(TextUtils.join(",", hashSet3));
                                sb.append(")");
                                String sb2 = sb.toString();
                                consumer = consumer2;
                                int i8 = 0;
                                try {
                                    queryFinalized = sQLiteDatabase2.queryFinalized(sb2, new Object[0]);
                                    while (queryFinalized.next()) {
                                        try {
                                            int intValue3 = queryFinalized.intValue(i8);
                                            NativeByteBuffer byteBufferValue4 = queryFinalized.byteBufferValue(i7);
                                            if (byteBufferValue4 != null) {
                                                arrayList = arrayList2;
                                                try {
                                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                                    if (TLdeserialize2 != null) {
                                                        str3 = str7;
                                                        str4 = str8;
                                                        TLdeserialize2.readAttachPath(byteBufferValue4, bgc.h(vi7Var.currentAccount).n);
                                                    } else {
                                                        str3 = str7;
                                                        str4 = str8;
                                                    }
                                                    byteBufferValue4.reuse();
                                                    hashSet3.remove(Integer.valueOf(intValue3));
                                                    SparseArray sparseArray4 = sparseArray3;
                                                    ArrayList arrayList8 = (ArrayList) sparseArray4.get(intValue3);
                                                    if (arrayList8 != null) {
                                                        for (int i9 = 0; i9 < arrayList8.size(); i9++) {
                                                            ((TLRPC.TL_forumTopic) arrayList8.get(i9)).topMessage = TLdeserialize2;
                                                        }
                                                    }
                                                    vi7.d(TLdeserialize2, arrayList6, arrayList7, null);
                                                    try {
                                                        TLRPC.MessageReplyHeader messageReplyHeader = TLdeserialize2.reply_to;
                                                        if (messageReplyHeader == null || messageReplyHeader.reply_to_msg_id == 0 || !vi7.v0(TLdeserialize2.action)) {
                                                            sQLiteCursor3 = queryFinalized;
                                                            sparseArray3 = sparseArray4;
                                                        } else {
                                                            if (queryFinalized.isNull(2) || (byteBufferValue = queryFinalized.byteBufferValue(2)) == null) {
                                                                sQLiteCursor3 = queryFinalized;
                                                                sparseArray3 = sparseArray4;
                                                            } else {
                                                                TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                                TLdeserialize2.replyMessage = TLdeserialize3;
                                                                sQLiteCursor3 = queryFinalized;
                                                                sparseArray3 = sparseArray4;
                                                                try {
                                                                    TLdeserialize3.readAttachPath(byteBufferValue, vi7Var.getUserConfig().n);
                                                                    byteBufferValue.reuse();
                                                                    TLRPC.Message message = TLdeserialize2.replyMessage;
                                                                    if (message != null) {
                                                                        vi7.d(message, arrayList6, arrayList7, null);
                                                                    }
                                                                } catch (Exception e6) {
                                                                    e = e6;
                                                                    vi7Var.p(e, true);
                                                                    queryFinalized = sQLiteCursor3;
                                                                    arrayList2 = arrayList;
                                                                    str7 = str3;
                                                                    str8 = str4;
                                                                    i8 = 0;
                                                                    i7 = 1;
                                                                }
                                                            }
                                                            if (TLdeserialize2.replyMessage == null) {
                                                                vi7.c(TLdeserialize2, gl6Var, gl6Var2);
                                                            }
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        sQLiteCursor3 = queryFinalized;
                                                        sparseArray3 = sparseArray4;
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    sQLiteCursor = sQLiteCursor2;
                                                    z = 1;
                                                    vi7Var.p(e, z);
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
                                                sQLiteCursor3 = queryFinalized;
                                            }
                                            queryFinalized = sQLiteCursor3;
                                            arrayList2 = arrayList;
                                            str7 = str3;
                                            str8 = str4;
                                            i8 = 0;
                                            i7 = 1;
                                        } catch (Exception e9) {
                                            e = e9;
                                            arrayList = arrayList2;
                                            sQLiteCursor = sQLiteCursor2;
                                            z = 1;
                                            vi7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            arrayList2 = arrayList;
                                            consumer.x(arrayList2);
                                            return;
                                        }
                                    }
                                    arrayList = arrayList2;
                                    str = str7;
                                    str2 = str8;
                                } catch (Exception e10) {
                                    e = e10;
                                    arrayList = arrayList2;
                                    z = 1;
                                    sQLiteCursor = sQLiteCursor2;
                                    vi7Var.p(e, z);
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
                                if (!hashSet3.isEmpty()) {
                                    ?? r8 = 0;
                                    SQLiteCursor queryFinalized3 = vi7Var.b.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = " + j6 + str2 + TextUtils.join(",", hashSet3) + str, new Object[0]);
                                    while (queryFinalized3.next()) {
                                        try {
                                            int intValue4 = queryFinalized3.intValue(r8);
                                            NativeByteBuffer byteBufferValue5 = queryFinalized3.byteBufferValue(1);
                                            if (byteBufferValue5 != 0) {
                                                TLRPC.Message TLdeserialize4 = TLRPC.Message.TLdeserialize(byteBufferValue5, byteBufferValue5.readInt32(r8), r8);
                                                if (TLdeserialize4 != null) {
                                                    TLdeserialize4.readAttachPath(byteBufferValue5, bgc.h(vi7Var.currentAccount).n);
                                                }
                                                byteBufferValue5.reuse();
                                                hashSet3.remove(Integer.valueOf(intValue4));
                                                vi7.d(TLdeserialize4, arrayList6, arrayList7, null);
                                                sparseArray = sparseArray3;
                                                ArrayList arrayList9 = (ArrayList) sparseArray.get(intValue4);
                                                if (arrayList9 != null) {
                                                    for (int i10 = 0; i10 < arrayList9.size(); i10++) {
                                                        ((TLRPC.TL_forumTopic) arrayList9.get(i10)).topMessage = TLdeserialize4;
                                                    }
                                                }
                                            } else {
                                                sparseArray = sparseArray3;
                                            }
                                            sparseArray3 = sparseArray;
                                            r8 = 0;
                                        } catch (Exception e12) {
                                            vi7Var.p(e12, true);
                                        }
                                    }
                                }
                                int size = arrayList.size();
                                int i11 = 0;
                                while (i11 < size) {
                                    ArrayList arrayList10 = arrayList;
                                    Object obj = arrayList10.get(i11);
                                    i11++;
                                    long n = bh3.n(((TLRPC.TL_forumTopic) obj).from_id);
                                    if (n != 0) {
                                        if (n > 0) {
                                            if (!arrayList6.contains(Long.valueOf(n))) {
                                                arrayList6.add(Long.valueOf(n));
                                            }
                                        } else if (!arrayList7.contains(Long.valueOf(n))) {
                                            arrayList7.add(Long.valueOf(n));
                                        }
                                    }
                                    arrayList = arrayList10;
                                }
                                arrayList2 = arrayList;
                                vi7Var.K0(gl6Var, gl6Var2, arrayList6, arrayList7, 0);
                                ArrayList arrayList11 = new ArrayList();
                                ArrayList arrayList12 = new ArrayList();
                                if (!arrayList7.isEmpty()) {
                                    vi7Var.R(TextUtils.join(",", arrayList7), arrayList11);
                                }
                                if (arrayList6.isEmpty()) {
                                    b = 0;
                                } else {
                                    b = 0;
                                    vi7Var.m0(arrayList6, arrayList12, false);
                                }
                                gl.d3(new qh7(vi7Var, arrayList12, arrayList11, b));
                                vi7Var.J0(arrayList2, j6);
                            } catch (Exception e13) {
                                e = e13;
                                z = 1;
                                sQLiteCursor = sQLiteCursor2;
                                vi7Var.p(e, z);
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
                } catch (Exception e14) {
                    e = e14;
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
                ot7 ot7Var = (ot7) this.c;
                long j7 = this.b;
                lu8 lu8Var = (lu8) this.d;
                HashSet hashSet4 = new HashSet();
                Iterator<Map.Entry<String, ?>> it = fg7.s1(ot7Var.currentAccount).X3.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.startsWith("notify2_" + j7)) {
                        Integer z2 = Utilities.z(key.replace("notify2_" + j7, ""));
                        int intValue5 = z2.intValue();
                        if (intValue5 != 0 && ot7Var.getMessagesController().p2(j7, intValue5, null) != ot7Var.getMessagesController().p2(j7, 0L, null)) {
                            hashSet4.add(z2);
                        }
                    }
                }
                gl.d3(new cp7(lu8Var, hashSet4, b2));
                return;
            case 7:
                q2a q2aVar = (q2a) this.c;
                TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.d;
                long j8 = this.b;
                q2aVar.getClass();
                if (tL_dialog.folder_id == 1) {
                    SharedPreferences.Editor edit = fg7.s1(q2aVar.currentAccount).X3.edit();
                    edit.putBoolean("dialog_bar_archived" + j8, true);
                    edit.commit();
                }
                q2aVar.getMessagesController().R.k(tL_dialog.id, tL_dialog);
                q2aVar.getMessagesController().y.add(tL_dialog);
                q2aVar.getMessagesController().h5(null);
                q2aVar.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                dac dacVar = (dac) this.c;
                nr7.f(dacVar.currentAccount).k(nr7.M1, (a87) this.d, Boolean.FALSE, Boolean.valueOf(dacVar.A(this.b)));
                return;
            case 9:
                dac dacVar2 = (dac) this.c;
                long j9 = this.b;
                String str9 = (String) this.d;
                synchronized (dacVar2) {
                    dacVar2.d.put(Long.valueOf(j9), str9);
                    LongSparseArray longSparseArray = dacVar2.a;
                    bool = Boolean.TRUE;
                    longSparseArray.put(j9, bool);
                    dacVar2.H();
                }
                nr7.f(dacVar2.currentAccount).k(nr7.P1, Long.valueOf(j9), bool);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                long j10 = this.b;
                k51[] k51VarArr = (k51[]) this.d;
                zArr[0] = false;
                if (j10 == -1) {
                    k51VarArr[0].setText(ve6.M0(2131743560, null));
                    aub.X(k51VarArr[0], ctb.p7, null);
                    return;
                } else {
                    k51VarArr[0].setText(ve6.a0(null, null, 2131746954, Long.valueOf(j10)));
                    aub.X(k51VarArr[0], ctb.w6, null);
                    return;
                }
            case 11:
                w20 w20Var = (w20) this.c;
                long j11 = this.b;
                Exception exc = (Exception) this.d;
                r30 r30Var = (r30) w20Var.c;
                if (j11 == r30Var.o) {
                    r30Var.n = null;
                    int i12 = r30Var.G;
                    if (i12 != 10 && i12 != 9) {
                        r30Var.g(exc);
                        return;
                    }
                    r30Var.h.a("capture error after session end", exc);
                    r30Var.c();
                    r30Var.t();
                    return;
                }
                return;
            case 12:
                l31 l31Var = (l31) this.c;
                e eVar = (e) this.d;
                long j12 = this.b;
                if (l31Var != null) {
                    l31Var.run();
                }
                if (eVar != null) {
                    eVar.presentFragment(ov1.fa(j12));
                    return;
                }
                return;
            case 13:
                long[] jArr = (long[]) this.c;
                long j13 = this.b;
                va7 va7Var = (va7) this.d;
                jArr[0] = j13;
                va7Var.run();
                return;
            case 14:
                ov1 ov1Var = (ov1) this.c;
                ov1Var.getMessagesController().o0(this.b, ((a87) this.d).e1(), ov1Var.l6);
                return;
            case 15:
                a();
                return;
            case 16:
                b();
                return;
            case 17:
                c();
                return;
            case 18:
                d();
                return;
            case 19:
                e();
                return;
            case 20:
                f();
                return;
            case 21:
                g();
                return;
            case 22:
                dy4 dy4Var = (dy4) this.c;
                ay4 ay4Var = (ay4) this.d;
                long j14 = this.b;
                ay4Var.d = null;
                dy4Var.m(j14);
                return;
            case 23:
                h();
                return;
            case 24:
                i();
                return;
            case 25:
                j();
                return;
            case 26:
                k();
                return;
            case 27:
                l();
                return;
            case 28:
                m();
                return;
            default:
                ov6 ov6Var = (ov6) this.c;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.d;
                long j15 = this.b;
                ov6Var.getClass();
                try {
                    SQLitePreparedStatement executeFast = ov6Var.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(botInfo.getObjectSize());
                    botInfo.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, botInfo.user_id);
                    executeFast.bindLong(2, j15);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    return;
                } catch (Exception e15) {
                    ae4.g(e15, true);
                    return;
                }
        }
    }

    public /* synthetic */ xf2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
