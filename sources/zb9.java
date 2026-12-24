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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zb9(vlb vlbVar, TLRPC.Chat chat, en7 en7Var, long j) {
        this.a = (byte) 15;
        this.d = vlbVar;
        this.e = chat;
        this.b = en7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        final wjb wjbVar = (wjb) this.d;
        final kq kqVar = (kq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!wjbVar.i) {
            try {
                long g = wjbVar.g(j, 0L);
                if (g < 0) {
                    if (kqVar != null) {
                        bm.g3(new Runnable() { // from class: hjb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                kq kqVar2 = kqVar;
                                wjb wjbVar2 = wjbVar;
                                switch (b2) {
                                    case 0:
                                        wjbVar2.k(kqVar2.b, (pjb) kqVar2.c, (ue3) kqVar2.d, null);
                                        break;
                                    default:
                                        wjbVar2.k(kqVar2.b, (pjb) kqVar2.c, (ue3) kqVar2.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        if (g == -2) {
                            bm.g3(new ijb(wjbVar, runnable, b));
                            return;
                        }
                        return;
                    }
                }
                int b2 = wjb.b(g);
                pjb pjbVar = new pjb();
                long j2 = b2 * 30000;
                byte b3 = b;
                kq kqVar2 = kqVar;
                pjbVar.b = Math.max(0L, j2 - 3500);
                pjbVar.c = ((b2 + 1) * 30000) + 3500;
                final byte b4 = 1;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] d = wjbVar.d(wjbVar.c, pjbVar.b, pjbVar.c, jArr, wjbVar.p);
                pjbVar.a = d;
                pjbVar.d = jArr[b3];
                if (d == null || wjbVar.i) {
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String[] strArr = new String[1];
                boolean[] zArr = new boolean[1];
                ue3 C = DictationAsr.C(pjbVar.a, strArr, zArr);
                StringBuilder sb = new StringBuilder();
                sb.append("Dictation: captions: chunk ");
                sb.append(b2);
                sb.append(" heard in ");
                sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                sb.append(" ms (decoded in ");
                sb.append(elapsedRealtime2 - elapsedRealtime);
                sb.append(" ms): ");
                if (C != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(C);
                    sb2.append(zArr[b3] ? "" : ", unsure");
                    str = sb2.toString();
                } else {
                    str = strArr[b3];
                    if (str == null) {
                        str = "no verdict";
                    }
                }
                sb.append(str);
                zf4.b(sb.toString());
                if (C != null) {
                    if (zArr[b3]) {
                        bm.g3(new xeb((Object) wjbVar, b2, (Object) pjbVar, (Object) C, (Object) strArr, (byte) 1));
                        return;
                    }
                    kqVar = kqVar2 == null ? new kq(b2, pjbVar, C) : kqVar2;
                    i++;
                    if (i >= 3) {
                        bm.g3(new Runnable() { // from class: hjb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b4;
                                kq kqVar22 = kqVar;
                                wjb wjbVar2 = wjbVar;
                                switch (b22) {
                                    case 0:
                                        wjbVar2.k(kqVar22.b, (pjb) kqVar22.c, (ue3) kqVar22.d, null);
                                        break;
                                    default:
                                        wjbVar2.k(kqVar22.b, (pjb) kqVar22.c, (ue3) kqVar22.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j = pjbVar.c;
                    b = b3;
                } else if (strArr[b3] != null) {
                    bm.g3(new xeb((Object) wjbVar, b2, (Object) pjbVar, (Object) C, (Object) strArr, (byte) 1));
                    return;
                } else {
                    kqVar = kqVar2;
                    j = pjbVar.c;
                    b = b3;
                }
            } catch (Throwable th) {
                zf4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        sbc sbcVar = (sbc) this.d;
        TLObject tLObject = (TLObject) this.b;
        adc adcVar = (adc) this.e;
        sbcVar.getClass();
        ArrayList arrayList = new ArrayList();
        rbc rbcVar = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            kp6 kp6Var = new kp6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                kp6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            sbcVar.getMessagesController().m4(tL_messages_forumTopics.users, false);
            sbcVar.getMessagesController().f4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            sbcVar.v(j, arrayList2, kp6Var, false, 2, -1);
            sbcVar.getMessagesStorage().G1(sbcVar.getConnectionsManager().getCurrentTime(), -j, (List) sbcVar.a.f(j), true);
            sbcVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic g = sbcVar.g(j, tL_forumTopic2.id);
                if (g != null) {
                    tL_forumTopic2 = g;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) o40.h(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) kp6Var.f(tL_forumTopic3.top_message);
                rbcVar = new rbc();
                if (tL_messages_forumTopics.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                rbcVar.a = i;
                rbcVar.b = tL_forumTopic3.top_message;
                rbcVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        adcVar.a(arrayList, rbcVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x065c, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x065e, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0661, code lost:
    
        bm.g3(new gg7((java.lang.Object) r3, (java.lang.Object) r2, (java.lang.Object) r15, (java.lang.Object) r8, (java.lang.Object) r7, (java.lang.Object) r45, (byte) 29));
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0673, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0631, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0842  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        fc7 fc7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        g4a g4aVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        e4a e4aVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        g4a g4aVar2;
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
        TL_stories.StoryItem storyItem = null;
        long j3 = this.c;
        int i3 = 0;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                bc9 bc9Var = (bc9) obj3;
                en7 en7Var = (en7) obj2;
                ac9 ac9Var = (ac9) obj;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    sQLiteCursor = en7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(ac9Var.a));
                    try {
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                fc7Var = null;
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
                                en7.d(TLdeserialize, arrayList6, arrayList7, null);
                                fc7Var = new fc7(bc9Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            fc7 fc7Var2 = fc7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                en7Var.R(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                en7Var.m0(arrayList6, arrayList8, false);
                            }
                            bm.g3(new ht7((Object) bc9Var, (Object) arrayList8, (Object) arrayList9, (Object) ac9Var, (Object) fc7Var2, (byte) 16));
                        } catch (Exception e) {
                            e = e;
                            zf4.g(e, true);
                            if (sQLiteCursor == null) {
                                return;
                            }
                            sQLiteCursor.dispose();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteCursor = null;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                sQLiteCursor.dispose();
                return;
            case 1:
                h4a h4aVar = (h4a) obj3;
                en7 en7Var2 = (en7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = en7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                kp6 kp6Var = new kp6();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                ArrayList arrayList17 = new ArrayList();
                int i4 = 0;
                SQLiteCursor sQLiteCursor6 = null;
                while (i4 < arrayList10.size()) {
                    try {
                        try {
                            g4aVar = (g4a) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                            try {
                                sQLiteCursor2 = sQLiteCursor6;
                            } catch (Exception e3) {
                                e = e3;
                                arrayList16 = arrayList;
                                zf4.g(e, true);
                                if (sQLiteCursor6 != null) {
                                }
                                bm.g3(new f4a(h4aVar, arrayList15, arrayList16, arrayList17, arrayList11, kp6Var, (byte) 0));
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            try {
                                sQLiteCursor6 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(g4aVar.a));
                                if (sQLiteCursor6.next()) {
                                    sQLiteCursor6.intValue(0);
                                    NativeByteBuffer byteBufferValue2 = sQLiteCursor6.byteBufferValue(1);
                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                    en7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                    kp6Var.k(g4aVar.a, TLdeserialize2);
                                } else {
                                    arrayList11.add(Long.valueOf(g4aVar.a));
                                }
                                sQLiteCursor6.dispose();
                                i4 = i + 1;
                                arrayList10 = arrayList2;
                                arrayList16 = arrayList;
                            } catch (Exception e4) {
                                e = e4;
                                arrayList16 = arrayList;
                                sQLiteCursor6 = sQLiteCursor2;
                                zf4.g(e, true);
                                if (sQLiteCursor6 != null) {
                                }
                                bm.g3(new f4a(h4aVar, arrayList15, arrayList16, arrayList17, arrayList11, kp6Var, (byte) 0));
                                return;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            sQLiteCursor6 = sQLiteCursor2;
                            if (sQLiteCursor6 != null) {
                                sQLiteCursor6.dispose();
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                }
                sQLiteCursor2 = sQLiteCursor6;
                arrayList = arrayList16;
                if (!arrayList12.isEmpty()) {
                    en7Var2.m0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        en7Var2.R(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor6 = sQLiteCursor2;
                        zf4.g(e, true);
                        if (sQLiteCursor6 != null) {
                            sQLiteCursor6.dispose();
                        }
                        bm.g3(new f4a(h4aVar, arrayList15, arrayList16, arrayList17, arrayList11, kp6Var, (byte) 0));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    en7Var2.M(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                bm.g3(new f4a(h4aVar, arrayList15, arrayList16, arrayList17, arrayList11, kp6Var, (byte) 0));
                return;
            case 2:
                h4a h4aVar2 = (h4a) obj3;
                en7 en7Var3 = (en7) obj2;
                e4a e4aVar2 = (e4a) obj;
                SQLiteDatabase sQLiteDatabase2 = en7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        e4aVar = e4aVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        e4aVar = e4aVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        g4aVar2 = new g4a();
                                        j = j3;
                                        g4aVar2.a = queryFinalized2.longValue(0);
                                        g4aVar2.j = queryFinalized2.intValue(1);
                                        g4aVar2.c = queryFinalized2.intValue(2);
                                        g4aVar2.k = queryFinalized2.intValue(3);
                                        g4aVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        g4aVar2.b = g4aVar2.k != 999;
                                        g4aVar2.e = queryFinalized2.intValue(7);
                                        g4aVar2.f = queryFinalized2.longValue(8);
                                        g4aVar2.g = queryFinalized2.longValue(9);
                                        g4aVar2.h = queryFinalized2.longValue(10);
                                        long j4 = g4aVar2.a;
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
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(g4aVar2.c), Long.valueOf(g4aVar2.a));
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
                                    en7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    g4aVar2.d = new fc7(h4aVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(g4aVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                zf4.g(e, z);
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
                                en7Var3.m0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                zf4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            en7Var3.R(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            en7Var3.M(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        zf4.g(e, z);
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
                o6b o6bVar = (o6b) obj3;
                cqc cqcVar = (cqc) obj;
                if (((a9b) obj2).e) {
                    o6bVar.j1(j3, cqcVar);
                    return;
                }
                b41 Q = o6bVar.j().Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                hh2 e15 = hh2.e(((o6b) obj3).a);
                w1c w1cVar = new w1c(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, w1cVar, null, true);
                ((om3) obj).presentFragment(zv1.fa(j5), true);
                return;
            case 5:
                o6b o6bVar2 = (o6b) obj3;
                ((boolean[]) obj2)[0] = true;
                o6bVar2.b2.setLoading(false);
                o6bVar2.j1(j3, (cqc) obj);
                return;
            case 6:
                ((a9b) obj2).c0((fc7) obj, ((d7b) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                j41 b0 = j41.b0((zv1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = wi6.M0(2131744590, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = bm.W2(wi6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((a9b) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                a9b a9bVar = (a9b) obj3;
                TLObject tLObject = (TLObject) obj2;
                cqc cqcVar2 = (cqc) obj;
                if (!(tLObject instanceof TL_stars.starGiftUpgradePreview)) {
                    cqcVar2.a(null);
                    return;
                }
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) tLObject;
                a9bVar.M.put(Long.valueOf(j3), stargiftupgradepreview);
                cqcVar2.a(stargiftupgradepreview);
                return;
            case 10:
                yhb yhbVar = (yhb) obj3;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList25 = yhbVar.h;
                ArrayList arrayList26 = yhbVar.g;
                int i5 = yhbVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                zf4.b(sb.toString());
                yhbVar.q0(j6, Collections.singletonList(tL_updateStory.story), false);
                yhbVar.o0(j6, Collections.singletonList(tL_updateStory.story), true);
                kp6 kp6Var2 = yhbVar.i;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) kp6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = yhbVar.u;
                TL_stories.StoryItem storyItem2 = tL_updateStory.story;
                if (peerStories != null) {
                    if (storyItem2 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        vy7.l0.b(new my7(vy7.n(i5), j6, storyItem2.id, (byte) 0));
                    } else {
                        j2 = j6;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= peerStories.stories.size()) {
                            z3 = false;
                        } else if (peerStories.stories.get(i7).id == storyItem2.id) {
                            boolean z5 = storyItem2 instanceof TL_stories.TL_storyItemDeleted;
                            ArrayList<TL_stories.StoryItem> arrayList28 = peerStories.stories;
                            if (z5) {
                                arrayList28.remove(i7);
                                o40.q(storyItem2.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                TL_stories.StoryItem storyItem3 = arrayList28.get(i7);
                                storyItem2 = yhb.e(storyItem3, storyItem2);
                                arrayList27.add(storyItem2);
                                peerStories.stories.set(i7, storyItem2);
                                if (storyItem2.attachPath == null) {
                                    storyItem2.attachPath = storyItem3.attachPath;
                                }
                                if (storyItem2.firstFramePath == null) {
                                    storyItem2.firstFramePath = storyItem3.firstFramePath;
                                }
                                o40.q(storyItem2.id, new StringBuilder("StoriesController update story id="));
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
                        if (storyItem2 instanceof TL_stories.TL_storyItemDeleted) {
                            zf4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (oib.w(i5, storyItem2)) {
                            zf4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (user == null || (!user.self && !yhbVar.N(user)))) {
                            zf4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem2);
                        peerStories.stories.add(storyItem2);
                        zf4.b("StoriesController add new story id=" + storyItem2.id + " total stories count " + peerStories.stories.size());
                        yhbVar.Y(j2, storyItem2);
                        yhbVar.f(peerStories);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!peerStories.stories.isEmpty() || yhbVar.L(j2)) {
                            Collections.sort(peerStories.stories, yhb.X);
                        } else {
                            arrayList26.remove(peerStories);
                            arrayList25.remove(peerStories);
                            kp6Var2.l(qi3.n(peerStories.peer));
                            yhbVar.u--;
                        }
                    }
                    if (i6 != yhbVar.u) {
                        yhbVar.l.edit().putInt("total_stores", yhbVar.u).apply();
                    }
                    yhbVar.u(arrayList26);
                    yhbVar.u(arrayList25);
                    if (z2) {
                        if (tL_updateStory.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            xw7.f(i5).k(xw7.E5, Long.valueOf(j2), Integer.valueOf(tL_updateStory.story.id));
                        } else {
                            i2 = 0;
                        }
                        xw7.f(i5).k(xw7.D5, new Object[i2]);
                    }
                    pk7.u1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem2 instanceof TL_stories.TL_storyItemDeleted) {
                    zf4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (oib.w(i5, storyItem2)) {
                    zf4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (user == null || (!user.self && !yhbVar.N(user)))) {
                    zf4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                TL_stories.TL_peerStories tL_peerStories = new TL_stories.TL_peerStories();
                tL_peerStories.peer = tL_updateStory.peer;
                tL_peerStories.stories.add(tL_updateStory.story);
                o40.q(tL_updateStory.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = qi3.n(tL_peerStories.peer);
                yhbVar.d0(n, tL_peerStories);
                if (n != znc.h(znc.t0).n) {
                    TLRPC.User Z1 = pk7.u1(i5).Z1(Long.valueOf(n));
                    yhbVar.f(tL_peerStories);
                    if (Z1 != null && !Z1.stories_hidden) {
                        yhbVar.Z(tL_peerStories);
                    }
                }
                zf4.b("StoriesController applyNewStories " + n);
                yhbVar.q0(n, tL_peerStories.stories, false);
                yhbVar.u = yhbVar.u + 1;
                yhbVar.Q(j2);
                z2 = true;
                if (i6 != yhbVar.u) {
                }
                yhbVar.u(arrayList26);
                yhbVar.u(arrayList25);
                if (z2) {
                }
                pk7.u1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                r86 r86Var = (r86) obj;
                yhb yhbVar2 = ((ihb) obj3).c;
                int i8 = yhbVar2.a;
                if (tLObject2 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject2;
                    pk7.u1(i8).m4(tL_stories_peerStories.users, false);
                    pk7.u1(i8).f4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories2 = tL_stories_peerStories.stories;
                    if (peerStories2 != null) {
                        while (true) {
                            if (i3 < peerStories2.stories.size()) {
                                if (!(peerStories2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    kp6 kp6Var3 = yhbVar2.E;
                                    storyItem = peerStories2.stories.get(i3);
                                    kp6Var3.k(j3, storyItem);
                                }
                            }
                        }
                    }
                }
                r86Var.a(storyItem);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                cqc cqcVar3 = (cqc) obj;
                yhb yhbVar3 = ((jhb) obj3).c;
                if (tLObject3 != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject3;
                    pk7.u1(yhbVar3.a).m4(tL_stories_stories.users, false);
                    pk7.u1(yhbVar3.a).f4(tL_stories_stories.chats, false);
                    if (tL_stories_stories.stories.size() > 0) {
                        kp6 kp6Var4 = yhbVar3.E;
                        storyItem = tL_stories_stories.stories.get(0);
                        kp6Var4.k(j3, storyItem);
                    }
                }
                cqcVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                bm.h3(new fhb((nib) obj3, (View) obj2, j7, (byte) 4), 500L);
                ((lib) obj).f(j7);
                return;
            case 14:
                a();
                return;
            case 15:
                vlb vlbVar = (vlb) obj3;
                boolean T = bf2.T((TLRPC.Chat) obj);
                long j8 = this.c;
                TLRPC.ChatFull I0 = ((en7) obj2).I0(j8, T, true, true);
                if (I0 == null || (chatParticipants = I0.participants) == null || ((arrayList5 = chatParticipants.participants) != null && arrayList5.size() < I0.participants_count - 1)) {
                    bm.g3(new mr2((tw7) vlbVar, T, j8, (byte) 3));
                    return;
                } else {
                    bm.g3(new fhb(vlbVar, j8, I0, (byte) 5));
                    return;
                }
            case 16:
                b();
                return;
            case 17:
                kec kecVar = (kec) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                ((g16) obj2).v();
                TLRPC.User Z12 = pk7.u1(kecVar.e).Z1(Long.valueOf(j3));
                if (Z12 != null) {
                    zv1 zv1Var = kecVar.s;
                    dk.q(zv1Var, -1, Z12, chat, true, new f12((Object) kecVar, j3, (byte) 15), zv1Var.getResourceProvider());
                    return;
                }
                return;
            case 18:
                kec kecVar2 = (kec) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                kecVar2.l0.removeAll((HashSet) obj2);
                kecVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        kecVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ zb9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ zb9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ zb9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
