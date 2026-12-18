// default package

import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.webrtc.CameraEnumerator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zg9(prb prbVar, TLRPC.Chat chat, sr7 sr7Var, long j) {
        this.a = (byte) 15;
        this.d = prbVar;
        this.e = chat;
        this.b = sr7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        final ppb ppbVar = (ppb) this.d;
        final lq lqVar = (lq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!ppbVar.h) {
            try {
                long h = ppbVar.h(j, 0L);
                if (h < 0) {
                    if (lqVar != null) {
                        cm.f3(new Runnable() { // from class: cpb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                lq lqVar2 = lqVar;
                                ppb ppbVar2 = ppbVar;
                                switch (b2) {
                                    case 0:
                                        ppbVar2.j(lqVar2.b, (hpb) lqVar2.c, (re3) lqVar2.d, null);
                                        break;
                                    default:
                                        ppbVar2.j(lqVar2.b, (hpb) lqVar2.c, (re3) lqVar2.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        if (h == -2) {
                            cm.f3(new hob(ppbVar, runnable, (byte) 4));
                            return;
                        }
                        return;
                    }
                }
                int b2 = ppb.b(h);
                hpb hpbVar = new hpb();
                long j2 = b2 * 30000;
                byte b3 = b;
                lq lqVar2 = lqVar;
                hpbVar.b = Math.max(0L, j2 - 3500);
                hpbVar.c = ((b2 + 1) * 30000) + 3500;
                final byte b4 = 1;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] e = ppbVar.e(ppbVar.c, hpbVar.b, hpbVar.c, jArr, ppbVar.o);
                hpbVar.a = e;
                hpbVar.d = jArr[b3];
                if (e == null || ppbVar.h) {
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String[] strArr = new String[1];
                boolean[] zArr = new boolean[1];
                re3 t = DictationAsr.t(hpbVar.a, strArr, zArr);
                StringBuilder sb = new StringBuilder();
                sb.append("Dictation: captions: chunk ");
                sb.append(b2);
                sb.append(" heard in ");
                sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                sb.append(" ms (decoded in ");
                sb.append(elapsedRealtime2 - elapsedRealtime);
                sb.append(" ms): ");
                if (t != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(t);
                    sb2.append(zArr[b3] ? "" : ", unsure");
                    str = sb2.toString();
                } else {
                    str = strArr[b3];
                    if (str == null) {
                        str = "no verdict";
                    }
                }
                sb.append(str);
                pj4.b(sb.toString());
                if (t != null) {
                    if (zArr[b3]) {
                        cm.f3(new dpb(ppbVar, b2, hpbVar, t, strArr, (byte) 0));
                        return;
                    }
                    lqVar = lqVar2 == null ? new lq(b2, hpbVar, t) : lqVar2;
                    i++;
                    if (i >= 3) {
                        cm.f3(new Runnable() { // from class: cpb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b4;
                                lq lqVar22 = lqVar;
                                ppb ppbVar2 = ppbVar;
                                switch (b22) {
                                    case 0:
                                        ppbVar2.j(lqVar22.b, (hpb) lqVar22.c, (re3) lqVar22.d, null);
                                        break;
                                    default:
                                        ppbVar2.j(lqVar22.b, (hpb) lqVar22.c, (re3) lqVar22.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j = hpbVar.c;
                    b = b3;
                } else if (strArr[b3] != null) {
                    cm.f3(new dpb(ppbVar, b2, hpbVar, t, strArr, (byte) 0));
                    return;
                } else {
                    lqVar = lqVar2;
                    j = hpbVar.c;
                    b = b3;
                }
            } catch (Throwable th) {
                pj4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        khc khcVar = (khc) this.d;
        TLObject tLObject = (TLObject) this.b;
        uic uicVar = (uic) this.e;
        khcVar.getClass();
        ArrayList arrayList = new ArrayList();
        jhc jhcVar = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            cu6 cu6Var = new cu6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                cu6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            khcVar.getMessagesController().k4(tL_messages_forumTopics.users, false);
            khcVar.getMessagesController().d4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            khcVar.u(j, arrayList2, cu6Var, false, 2, -1);
            khcVar.getMessagesStorage().G1(khcVar.getConnectionsManager().getCurrentTime(), -j, (List) khcVar.a.f(j), true);
            khcVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic f = khcVar.f(j, tL_forumTopic2.id);
                if (f != null) {
                    tL_forumTopic2 = f;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) y40.g(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) cu6Var.f(tL_forumTopic3.top_message);
                jhcVar = new jhc();
                if (tL_messages_forumTopics.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                jhcVar.a = i;
                jhcVar.b = tL_forumTopic3.top_message;
                jhcVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        uicVar.a(arrayList, jhcVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x065e, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0660, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0663, code lost:
    
        cm.f3(new rl7((java.lang.Object) r3, (java.lang.Object) r2, (java.lang.Object) r15, (java.lang.Object) r8, (java.lang.Object) r7, (java.lang.Object) r45, (byte) 29));
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0675, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0633, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0844  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        ug7 ug7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        baa baaVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        z9a z9aVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        baa baaVar2;
        long j;
        SQLiteCursor queryFinalized;
        long j2;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList5;
        byte b = this.a;
        SQLiteCursor sQLiteCursor6 = null;
        r8 = null;
        TL_stories.StoryItem storyItem = null;
        r8 = null;
        r8 = null;
        TL_stories.StoryItem storyItem2 = null;
        long j3 = this.c;
        int i3 = 0;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                bh9 bh9Var = (bh9) obj3;
                sr7 sr7Var = (sr7) obj2;
                ah9 ah9Var = (ah9) obj;
                try {
                    try {
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sQLiteCursor = sr7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(ah9Var.a));
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                ug7Var = null;
                            } else {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                TLdeserialize.send_state = sQLiteCursor.intValue(1);
                                TLdeserialize.readAttachPath(byteBufferValue, j3);
                                byteBufferValue.reuse();
                                TLdeserialize.id = sQLiteCursor.intValue(2);
                                TLdeserialize.date = sQLiteCursor.intValue(3);
                                TLdeserialize.flags |= TLObject.FLAG_30;
                                TLdeserialize.quick_reply_shortcut_id = sQLiteCursor.intValue(4);
                                TLdeserialize.ttl = sQLiteCursor.intValue(5);
                                sr7.d(TLdeserialize, arrayList6, arrayList7, null);
                                ug7Var = new ug7(bh9Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            ug7 ug7Var2 = ug7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                sr7Var.R(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                sr7Var.m0(arrayList6, arrayList8, false);
                            }
                            cm.f3(new uf8((Object) bh9Var, (Object) arrayList8, (Object) arrayList9, (Object) ah9Var, (Object) ug7Var2, (byte) 14));
                        } catch (Exception e) {
                            e = e;
                            pj4.g(e, true);
                            if (sQLiteCursor == null) {
                                return;
                            }
                            sQLiteCursor.dispose();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (sQLiteCursor6 != null) {
                            sQLiteCursor6.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteCursor6 = null;
                    if (sQLiteCursor6 != null) {
                    }
                    throw th;
                }
                sQLiteCursor.dispose();
                return;
            case 1:
                caa caaVar = (caa) obj3;
                sr7 sr7Var2 = (sr7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = sr7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                cu6 cu6Var = new cu6();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                ArrayList arrayList17 = new ArrayList();
                int i4 = 0;
                SQLiteCursor sQLiteCursor7 = null;
                while (i4 < arrayList10.size()) {
                    try {
                        try {
                            baaVar = (baa) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                        } catch (Exception e3) {
                            e = e3;
                        }
                        try {
                            sQLiteCursor2 = sQLiteCursor7;
                            try {
                                try {
                                    sQLiteCursor7 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(baaVar.a));
                                    if (sQLiteCursor7.next()) {
                                        sQLiteCursor7.intValue(0);
                                        NativeByteBuffer byteBufferValue2 = sQLiteCursor7.byteBufferValue(1);
                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                        sr7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                        cu6Var.k(baaVar.a, TLdeserialize2);
                                    } else {
                                        arrayList11.add(Long.valueOf(baaVar.a));
                                    }
                                    sQLiteCursor7.dispose();
                                    i4 = i + 1;
                                    arrayList10 = arrayList2;
                                    arrayList16 = arrayList;
                                } catch (Exception e4) {
                                    e = e4;
                                    arrayList16 = arrayList;
                                    sQLiteCursor7 = sQLiteCursor2;
                                    pj4.g(e, true);
                                    if (sQLiteCursor7 != null) {
                                    }
                                    cm.f3(new aaa(caaVar, arrayList15, arrayList16, arrayList17, arrayList11, cu6Var, (byte) 0));
                                    return;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                sQLiteCursor7 = sQLiteCursor2;
                                if (sQLiteCursor7 != null) {
                                    sQLiteCursor7.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            arrayList16 = arrayList;
                            pj4.g(e, true);
                            if (sQLiteCursor7 != null) {
                            }
                            cm.f3(new aaa(caaVar, arrayList15, arrayList16, arrayList17, arrayList11, cu6Var, (byte) 0));
                            return;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                sQLiteCursor2 = sQLiteCursor7;
                arrayList = arrayList16;
                if (!arrayList12.isEmpty()) {
                    sr7Var2.m0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        sr7Var2.R(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor7 = sQLiteCursor2;
                        pj4.g(e, true);
                        if (sQLiteCursor7 != null) {
                            sQLiteCursor7.dispose();
                        }
                        cm.f3(new aaa(caaVar, arrayList15, arrayList16, arrayList17, arrayList11, cu6Var, (byte) 0));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    sr7Var2.M(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                cm.f3(new aaa(caaVar, arrayList15, arrayList16, arrayList17, arrayList11, cu6Var, (byte) 0));
                return;
            case 2:
                caa caaVar2 = (caa) obj3;
                sr7 sr7Var3 = (sr7) obj2;
                z9a z9aVar2 = (z9a) obj;
                SQLiteDatabase sQLiteDatabase2 = sr7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        z9aVar = z9aVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        z9aVar = z9aVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        baaVar2 = new baa();
                                        j = j3;
                                        baaVar2.a = queryFinalized2.longValue(0);
                                        baaVar2.j = queryFinalized2.intValue(1);
                                        baaVar2.c = queryFinalized2.intValue(2);
                                        baaVar2.k = queryFinalized2.intValue(3);
                                        baaVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        baaVar2.b = baaVar2.k != 999;
                                        baaVar2.e = queryFinalized2.intValue(7);
                                        baaVar2.f = queryFinalized2.longValue(8);
                                        baaVar2.g = queryFinalized2.longValue(9);
                                        baaVar2.h = queryFinalized2.longValue(10);
                                        long j4 = baaVar2.a;
                                        if (j4 < 0) {
                                            try {
                                                arrayList20.add(Long.valueOf(-j4));
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor3 = queryFinalized2;
                                                if (sQLiteCursor3 != null) {
                                                    sQLiteCursor3.dispose();
                                                }
                                                if (sQLiteCursor4 != null) {
                                                    sQLiteCursor4.dispose();
                                                }
                                                throw th;
                                            }
                                        } else {
                                            arrayList19.add(Long.valueOf(j4));
                                        }
                                        arrayList4 = arrayList22;
                                        try {
                                            sQLiteCursor5 = queryFinalized2;
                                            try {
                                                try {
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(baaVar2.c), Long.valueOf(baaVar2.a));
                                                } catch (Exception e8) {
                                                    e = e8;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                            }
                                        } catch (Exception e9) {
                                            e = e9;
                                            sQLiteCursor5 = queryFinalized2;
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        sQLiteCursor5 = queryFinalized2;
                                        arrayList4 = arrayList22;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    sQLiteCursor5 = queryFinalized2;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                sQLiteCursor5 = queryFinalized2;
                                arrayList3 = arrayList22;
                            }
                            try {
                                if (queryFinalized.next()) {
                                    NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(0);
                                    TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(true), true);
                                    sr7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    baaVar2.d = new ug7(caaVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(baaVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                pj4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                sQLiteCursor4 = queryFinalized;
                                sQLiteCursor3 = sQLiteCursor5;
                                if (sQLiteCursor3 != null) {
                                }
                                if (sQLiteCursor4 != null) {
                                }
                                throw th;
                            }
                        }
                        sQLiteCursor5 = queryFinalized2;
                        arrayList4 = arrayList22;
                        if (!arrayList19.isEmpty()) {
                            arrayList3 = arrayList4;
                            try {
                                sr7Var3.m0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                pj4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            sr7Var3.R(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            sr7Var3.M(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        pj4.g(e, z);
                        if (sQLiteCursor5 != null) {
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    sQLiteCursor3 = null;
                    sQLiteCursor4 = null;
                }
                break;
            case 3:
                pcb pcbVar = (pcb) obj3;
                yvc yvcVar = (yvc) obj;
                if (((afb) obj2).e) {
                    pcbVar.h1(j3, yvcVar);
                    return;
                }
                w41 Q = pcbVar.j().Q(R.raw.error, 36, on6.a0(null, null, 2131743400, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                ki2 e15 = ki2.e(((pcb) obj3).a);
                r7c r7cVar = new r7c(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, r7cVar, null, true);
                ((bp3) obj).presentFragment(zw1.ka(j5), true);
                return;
            case 5:
                pcb pcbVar2 = (pcb) obj3;
                ((boolean[]) obj2)[0] = true;
                pcbVar2.e2.setLoading(false);
                pcbVar2.h1(j3, (yvc) obj);
                return;
            case 6:
                ((afb) obj2).c0((ug7) obj, ((ddb) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                d51 b0 = d51.b0((zw1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = on6.M0(2131744633, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = cm.V2(on6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((afb) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                afb afbVar = (afb) obj3;
                TLObject tLObject = (TLObject) obj2;
                yvc yvcVar2 = (yvc) obj;
                if (!(tLObject instanceof TL_stars.starGiftUpgradePreview)) {
                    yvcVar2.a(null);
                    return;
                }
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) tLObject;
                afbVar.M.put(Long.valueOf(j3), stargiftupgradepreview);
                yvcVar2.a(stargiftupgradepreview);
                return;
            case 10:
                vnb vnbVar = (vnb) obj3;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList25 = vnbVar.h;
                ArrayList arrayList26 = vnbVar.g;
                int i5 = vnbVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                pj4.b(sb.toString());
                vnbVar.q0(j6, Collections.singletonList(tL_updateStory.story), false);
                vnbVar.o0(j6, Collections.singletonList(tL_updateStory.story), true);
                cu6 cu6Var2 = vnbVar.i;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) cu6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = vnbVar.u;
                TL_stories.StoryItem storyItem3 = tL_updateStory.story;
                if (peerStories != null) {
                    if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        t38.o0.b(new k38(t38.n(i5), j6, storyItem3.id, (byte) 0));
                    } else {
                        j2 = j6;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= peerStories.stories.size()) {
                            z3 = false;
                        } else if (peerStories.stories.get(i7).id == storyItem3.id) {
                            boolean z5 = storyItem3 instanceof TL_stories.TL_storyItemDeleted;
                            ArrayList<TL_stories.StoryItem> arrayList28 = peerStories.stories;
                            if (z5) {
                                arrayList28.remove(i7);
                                y40.q(storyItem3.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                TL_stories.StoryItem storyItem4 = arrayList28.get(i7);
                                storyItem3 = vnb.e(storyItem4, storyItem3);
                                arrayList27.add(storyItem3);
                                peerStories.stories.set(i7, storyItem3);
                                if (storyItem3.attachPath == null) {
                                    storyItem3.attachPath = storyItem4.attachPath;
                                }
                                if (storyItem3.firstFramePath == null) {
                                    storyItem3.firstFramePath = storyItem4.firstFramePath;
                                }
                                y40.q(storyItem3.id, new StringBuilder("StoriesController update story id="));
                                z3 = true;
                            }
                        } else {
                            i7++;
                        }
                    }
                    z4 = false;
                    if (z3) {
                        z2 = false;
                    } else {
                        if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                            pj4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (mob.w(i5, storyItem3)) {
                            pj4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (user == null || (!user.self && !vnbVar.N(user)))) {
                            pj4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem3);
                        peerStories.stories.add(storyItem3);
                        pj4.b("StoriesController add new story id=" + storyItem3.id + " total stories count " + peerStories.stories.size());
                        vnbVar.Y(j2, storyItem3);
                        vnbVar.f(peerStories);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!peerStories.stories.isEmpty() || vnbVar.L(j2)) {
                            Collections.sort(peerStories.stories, vnb.X);
                        } else {
                            arrayList26.remove(peerStories);
                            arrayList25.remove(peerStories);
                            cu6Var2.l(gl3.n(peerStories.peer));
                            vnbVar.u--;
                        }
                    }
                    if (i6 != vnbVar.u) {
                        vnbVar.l.edit().putInt("total_stores", vnbVar.u).apply();
                    }
                    vnbVar.u(arrayList26);
                    vnbVar.u(arrayList25);
                    if (z2) {
                        if (tL_updateStory.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            v18.f(i5).k(v18.B5, Long.valueOf(j2), Integer.valueOf(tL_updateStory.story.id));
                        } else {
                            i2 = 0;
                        }
                        v18.f(i5).k(v18.A5, new Object[i2]);
                    }
                    ep7.s1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                    pj4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (mob.w(i5, storyItem3)) {
                    pj4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (user == null || (!user.self && !vnbVar.N(user)))) {
                    pj4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                TL_stories.PeerStories tL_peerStories = new TL_stories.TL_peerStories();
                tL_peerStories.peer = tL_updateStory.peer;
                tL_peerStories.stories.add(tL_updateStory.story);
                y40.q(tL_updateStory.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = gl3.n(tL_peerStories.peer);
                vnbVar.d0(n, tL_peerStories);
                if (n != ztc.h(ztc.w0).n) {
                    TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(n));
                    vnbVar.f(tL_peerStories);
                    if (X1 != null && !X1.stories_hidden) {
                        vnbVar.Z(tL_peerStories);
                    }
                }
                pj4.b("StoriesController applyNewStories " + n);
                vnbVar.q0(n, tL_peerStories.stories, false);
                vnbVar.u = vnbVar.u + 1;
                vnbVar.Q(j2);
                z2 = true;
                if (i6 != vnbVar.u) {
                }
                vnbVar.u(arrayList26);
                vnbVar.u(arrayList25);
                if (z2) {
                }
                ep7.s1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                md6 md6Var = (md6) obj;
                vnb vnbVar2 = ((fnb) obj3).c;
                int i8 = vnbVar2.a;
                if (tLObject2 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject2;
                    ep7.s1(i8).k4(tL_stories_peerStories.users, false);
                    ep7.s1(i8).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories2 = tL_stories_peerStories.stories;
                    if (peerStories2 != null) {
                        while (true) {
                            if (i3 < peerStories2.stories.size()) {
                                if (!(peerStories2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    cu6 cu6Var3 = vnbVar2.E;
                                    storyItem2 = peerStories2.stories.get(i3);
                                    cu6Var3.k(j3, storyItem2);
                                }
                            }
                        }
                    }
                }
                md6Var.a(storyItem2);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                yvc yvcVar3 = (yvc) obj;
                vnb vnbVar3 = ((gnb) obj3).c;
                if (tLObject3 != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject3;
                    ep7.s1(vnbVar3.a).k4(tL_stories_stories.users, false);
                    ep7.s1(vnbVar3.a).d4(tL_stories_stories.chats, false);
                    if (tL_stories_stories.stories.size() > 0) {
                        cu6 cu6Var4 = vnbVar3.E;
                        storyItem = tL_stories_stories.stories.get(0);
                        cu6Var4.k(j3, storyItem);
                    }
                }
                yvcVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                cm.g3(new exa((lob) obj3, (View) obj2, j7, (byte) 9), 500L);
                ((job) obj).f(j7);
                return;
            case 14:
                a();
                return;
            case 15:
                prb prbVar = (prb) obj3;
                boolean T = dg2.T((TLRPC.Chat) obj);
                long j8 = this.c;
                TLRPC.ChatFull I0 = ((sr7) obj2).I0(j8, T, true, true);
                if (I0 == null || (chatParticipants = I0.participants) == null || ((arrayList5 = chatParticipants.participants) != null && arrayList5.size() < I0.participants_count - 1)) {
                    cm.f3(new ts2((r18) prbVar, T, j8, (byte) 5));
                    return;
                } else {
                    cm.f3(new exa(prbVar, j8, I0, (byte) 10));
                    return;
                }
            case 16:
                b();
                return;
            case 17:
                ekc ekcVar = (ekc) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                ((y56) obj2).v();
                TLRPC.User X12 = ep7.s1(ekcVar.e).X1(Long.valueOf(j3));
                if (X12 != null) {
                    zw1 zw1Var = ekcVar.s;
                    ek.q(zw1Var, -1, X12, chat, true, new o22((Object) ekcVar, j3, (byte) 16), zw1Var.getResourceProvider());
                    return;
                }
                return;
            case 18:
                ekc ekcVar2 = (ekc) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                ekcVar2.o0.removeAll((HashSet) obj2);
                ekcVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        ekcVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ zg9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ zg9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ zg9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
