// default package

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
import org.telegram.ui.LaunchActivity;
import org.webrtc.CameraEnumerator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x89(zhb zhbVar, TLRPC.Chat chat, zk7 zk7Var, long j) {
        this.a = (byte) 14;
        this.d = zhbVar;
        this.e = chat;
        this.b = zk7Var;
        this.c = j;
    }

    private final void a() {
        z6c z6cVar = (z6c) this.d;
        TLObject tLObject = (TLObject) this.b;
        i8c i8cVar = (i8c) this.e;
        z6cVar.getClass();
        ArrayList arrayList = new ArrayList();
        y6c y6cVar = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            vn6 vn6Var = new vn6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                vn6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            z6cVar.getMessagesController().k4(tL_messages_forumTopics.users, false);
            z6cVar.getMessagesController().d4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            z6cVar.u(j, arrayList2, vn6Var, false, 2, -1);
            z6cVar.getMessagesStorage().E1(z6cVar.getConnectionsManager().getCurrentTime(), -j, (List) z6cVar.a.f(j), true);
            z6cVar.getMessagesStorage().l1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic f = z6cVar.f(j, tL_forumTopic2.id);
                if (f != null) {
                    tL_forumTopic2 = f;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) j10.g(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) vn6Var.f(tL_forumTopic3.top_message);
                y6cVar = new y6c();
                if (tL_messages_forumTopics.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                y6cVar.a = i;
                y6cVar.b = tL_forumTopic3.top_message;
                y6cVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        i8cVar.a(arrayList, y6cVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:222:0x0656, code lost:
    
        if (r17 != null) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0658, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x065b, code lost:
    
        am.f3(new ze7((java.lang.Object) r15, (java.lang.Object) r11, (java.lang.Object) r2, (java.lang.Object) r8, (java.lang.Object) r1, (java.lang.Object) r45, (byte) 28));
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0671, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x062b, code lost:
    
        if (r17 != null) goto L239;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0840  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        ca7 ca7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        a1a a1aVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        z0a z0aVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        a1a a1aVar2;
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
                z89 z89Var = (z89) obj3;
                zk7 zk7Var = (zk7) obj2;
                y89 y89Var = (y89) obj;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    sQLiteCursor = zk7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(y89Var.a));
                    try {
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                ca7Var = null;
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
                                zk7.d(TLdeserialize, arrayList6, arrayList7, null);
                                ca7Var = new ca7(z89Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            ca7 ca7Var2 = ca7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                zk7Var.R(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                zk7Var.m0(arrayList6, arrayList8, false);
                            }
                            am.f3(new w78((Object) z89Var, (Object) arrayList8, (Object) arrayList9, (Object) y89Var, (Object) ca7Var2, (byte) 14));
                        } catch (Exception e) {
                            e = e;
                            lf4.g(e, true);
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
                b1a b1aVar = (b1a) obj3;
                zk7 zk7Var2 = (zk7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = zk7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                vn6 vn6Var = new vn6();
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
                            a1aVar = (a1a) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            sQLiteCursor2 = sQLiteCursor6;
                            try {
                                try {
                                    sQLiteCursor6 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(a1aVar.a));
                                    if (sQLiteCursor6.next()) {
                                        sQLiteCursor6.intValue(0);
                                        NativeByteBuffer byteBufferValue2 = sQLiteCursor6.byteBufferValue(1);
                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                        zk7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                        vn6Var.k(a1aVar.a, TLdeserialize2);
                                    } else {
                                        arrayList11.add(Long.valueOf(a1aVar.a));
                                    }
                                    sQLiteCursor6.dispose();
                                    i4 = i + 1;
                                    arrayList10 = arrayList2;
                                    arrayList16 = arrayList;
                                } catch (Exception e3) {
                                    e = e3;
                                    arrayList16 = arrayList;
                                    sQLiteCursor6 = sQLiteCursor2;
                                    lf4.g(e, true);
                                    if (sQLiteCursor6 != null) {
                                        sQLiteCursor6.dispose();
                                    }
                                    am.f3(new ze7((Object) b1aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) vn6Var, (byte) 29));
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
                        } catch (Exception e4) {
                            e = e4;
                            arrayList16 = arrayList;
                            lf4.g(e, true);
                            if (sQLiteCursor6 != null) {
                            }
                            am.f3(new ze7((Object) b1aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) vn6Var, (byte) 29));
                            return;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                }
                sQLiteCursor2 = sQLiteCursor6;
                arrayList = arrayList16;
                if (!arrayList12.isEmpty()) {
                    zk7Var2.m0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        zk7Var2.R(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor6 = sQLiteCursor2;
                        lf4.g(e, true);
                        if (sQLiteCursor6 != null) {
                        }
                        am.f3(new ze7((Object) b1aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) vn6Var, (byte) 29));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    zk7Var2.M(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                am.f3(new ze7((Object) b1aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) vn6Var, (byte) 29));
                return;
            case 2:
                b1a b1aVar2 = (b1a) obj3;
                zk7 zk7Var3 = (zk7) obj2;
                z0a z0aVar2 = (z0a) obj;
                SQLiteDatabase sQLiteDatabase2 = zk7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        z0aVar = z0aVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList23;
                        z0aVar = z0aVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        a1aVar2 = new a1a();
                                        j = j3;
                                        a1aVar2.a = queryFinalized2.longValue(0);
                                        a1aVar2.j = queryFinalized2.intValue(1);
                                        a1aVar2.c = queryFinalized2.intValue(2);
                                        a1aVar2.k = queryFinalized2.intValue(3);
                                        a1aVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        a1aVar2.b = a1aVar2.k != 999;
                                        a1aVar2.e = queryFinalized2.intValue(7);
                                        a1aVar2.f = queryFinalized2.longValue(8);
                                        a1aVar2.g = queryFinalized2.longValue(9);
                                        a1aVar2.h = queryFinalized2.longValue(10);
                                        long j4 = a1aVar2.a;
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
                                        arrayList4 = arrayList23;
                                        try {
                                            sQLiteCursor5 = queryFinalized2;
                                            try {
                                                try {
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(a1aVar2.c), Long.valueOf(a1aVar2.a));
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
                                        arrayList4 = arrayList23;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    sQLiteCursor5 = queryFinalized2;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                sQLiteCursor5 = queryFinalized2;
                                arrayList3 = arrayList23;
                            }
                            try {
                                if (queryFinalized.next()) {
                                    NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(0);
                                    TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(true), true);
                                    zk7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    a1aVar2.d = new ca7(b1aVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(a1aVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList23 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                lf4.g(e, z);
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
                        arrayList4 = arrayList23;
                        if (!arrayList19.isEmpty()) {
                            zk7Var3.m0(arrayList19, arrayList22, false);
                        }
                        if (!arrayList20.isEmpty()) {
                            arrayList3 = arrayList4;
                            try {
                                zk7Var3.R(TextUtils.join(",", arrayList20), arrayList3);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                lf4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList21.isEmpty()) {
                            zk7Var3.M(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList23;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        lf4.g(e, z);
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
                d3b d3bVar = (d3b) obj3;
                ((boolean[]) obj2)[0] = true;
                d3bVar.b2.setLoading(false);
                d3bVar.g1(j3, (xkc) obj);
                return;
            case 4:
                d3b d3bVar2 = (d3b) obj3;
                xkc xkcVar = (xkc) obj;
                if (((o5b) obj2).e) {
                    d3bVar2.g1(j3, xkcVar);
                    return;
                }
                e41 Q = d3bVar2.j().Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 5:
                yg2 e15 = yg2.e(((d3b) obj3).a);
                mxb mxbVar = new mxb(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, mxbVar, null, true);
                ((am3) obj).presentFragment(hw1.ha(j5), true);
                return;
            case 6:
                ((o5b) obj2).c0((ca7) obj, ((r3b) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                m41 b0 = m41.b0((hw1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = jh6.M0(2131744685, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = am.V2(jh6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((o5b) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                o5b o5bVar = (o5b) obj3;
                TLObject tLObject = (TLObject) obj2;
                xkc xkcVar2 = (xkc) obj;
                if (!(tLObject instanceof TL_stars.starGiftUpgradePreview)) {
                    xkcVar2.a(null);
                    return;
                }
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) tLObject;
                o5bVar.M.put(Long.valueOf(j3), stargiftupgradepreview);
                xkcVar2.a(stargiftupgradepreview);
                return;
            case 10:
                meb mebVar = (meb) obj3;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList25 = mebVar.h;
                ArrayList arrayList26 = mebVar.g;
                int i5 = mebVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                lf4.b(sb.toString());
                mebVar.q0(j6, Collections.singletonList(tL_updateStory.story), false);
                mebVar.o0(j6, Collections.singletonList(tL_updateStory.story), true);
                vn6 vn6Var2 = mebVar.i;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) vn6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = mebVar.u;
                TL_stories.StoryItem storyItem2 = tL_updateStory.story;
                if (peerStories != null) {
                    if (storyItem2 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        pw7.l0.b(new gw7(pw7.n(i5), j6, storyItem2.id, (byte) 0));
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
                                j10.q(storyItem2.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                TL_stories.StoryItem storyItem3 = arrayList28.get(i7);
                                storyItem2 = meb.e(storyItem3, storyItem2);
                                arrayList27.add(storyItem2);
                                peerStories.stories.set(i7, storyItem2);
                                if (storyItem2.attachPath == null) {
                                    storyItem2.attachPath = storyItem3.attachPath;
                                }
                                if (storyItem2.firstFramePath == null) {
                                    storyItem2.firstFramePath = storyItem3.firstFramePath;
                                }
                                j10.q(storyItem2.id, new StringBuilder("StoriesController update story id="));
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
                            lf4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (cfb.w(i5, storyItem2)) {
                            lf4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (user == null || (!user.self && !mebVar.N(user)))) {
                            lf4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem2);
                        peerStories.stories.add(storyItem2);
                        lf4.b("StoriesController add new story id=" + storyItem2.id + " total stories count " + peerStories.stories.size());
                        mebVar.Y(j2, storyItem2);
                        mebVar.f(peerStories);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!peerStories.stories.isEmpty() || mebVar.L(j2)) {
                            Collections.sort(peerStories.stories, meb.X);
                        } else {
                            arrayList26.remove(peerStories);
                            arrayList25.remove(peerStories);
                            vn6Var2.l(fi3.n(peerStories.peer));
                            mebVar.u--;
                        }
                    }
                    if (i6 != mebVar.u) {
                        mebVar.l.edit().putInt("total_stores", mebVar.u).apply();
                    }
                    mebVar.u(arrayList26);
                    mebVar.u(arrayList25);
                    if (z2) {
                        if (tL_updateStory.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            ru7.f(i5).k(ru7.B5, Long.valueOf(j2), Integer.valueOf(tL_updateStory.story.id));
                        } else {
                            i2 = 0;
                        }
                        ru7.f(i5).k(ru7.A5, new Object[i2]);
                    }
                    li7.s1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem2 instanceof TL_stories.TL_storyItemDeleted) {
                    lf4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (cfb.w(i5, storyItem2)) {
                    lf4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (user == null || (!user.self && !mebVar.N(user)))) {
                    lf4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                TL_stories.TL_peerStories tL_peerStories = new TL_stories.TL_peerStories();
                tL_peerStories.peer = tL_updateStory.peer;
                tL_peerStories.stories.add(tL_updateStory.story);
                j10.q(tL_updateStory.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = fi3.n(tL_peerStories.peer);
                mebVar.d0(n, tL_peerStories);
                if (n != djc.h(djc.t0).n) {
                    TLRPC.User X1 = li7.s1(i5).X1(Long.valueOf(n));
                    mebVar.f(tL_peerStories);
                    if (X1 != null && !X1.stories_hidden) {
                        mebVar.Z(tL_peerStories);
                    }
                }
                lf4.b("StoriesController applyNewStories " + n);
                mebVar.q0(n, tL_peerStories.stories, false);
                mebVar.u = mebVar.u + 1;
                mebVar.Q(j2);
                z2 = true;
                if (i6 != mebVar.u) {
                }
                mebVar.u(arrayList26);
                mebVar.u(arrayList25);
                if (z2) {
                }
                li7.s1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                g76 g76Var = (g76) obj;
                meb mebVar2 = ((wdb) obj3).c;
                int i8 = mebVar2.a;
                if (tLObject2 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject2;
                    li7.s1(i8).k4(tL_stories_peerStories.users, false);
                    li7.s1(i8).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories2 = tL_stories_peerStories.stories;
                    if (peerStories2 != null) {
                        while (true) {
                            if (i3 < peerStories2.stories.size()) {
                                if (!(peerStories2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    vn6 vn6Var3 = mebVar2.E;
                                    storyItem = peerStories2.stories.get(i3);
                                    vn6Var3.k(j3, storyItem);
                                }
                            }
                        }
                    }
                }
                g76Var.a(storyItem);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                xkc xkcVar3 = (xkc) obj;
                meb mebVar3 = ((xdb) obj3).c;
                if (tLObject3 != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject3;
                    li7.s1(mebVar3.a).k4(tL_stories_stories.users, false);
                    li7.s1(mebVar3.a).d4(tL_stories_stories.chats, false);
                    if (tL_stories_stories.stories.size() > 0) {
                        vn6 vn6Var4 = mebVar3.E;
                        storyItem = tL_stories_stories.stories.get(0);
                        vn6Var4.k(j3, storyItem);
                    }
                }
                xkcVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                am.g3(new tdb((bfb) obj3, (View) obj2, j7, (byte) 4), 500L);
                ((zeb) obj).f(j7);
                return;
            case 14:
                zhb zhbVar = (zhb) obj3;
                boolean T = ve2.T((TLRPC.Chat) obj);
                long j8 = this.c;
                TLRPC.ChatFull G0 = ((zk7) obj2).G0(j8, T, true, true);
                if (G0 == null || (chatParticipants = G0.participants) == null || ((arrayList5 = chatParticipants.participants) != null && arrayList5.size() < G0.participants_count - 1)) {
                    am.f3(new cr2((nu7) zhbVar, T, j8, (byte) 3));
                    return;
                } else {
                    am.f3(new tdb(zhbVar, j8, G0, (byte) 5));
                    return;
                }
            case 15:
                a();
                return;
            case 16:
                r9c r9cVar = (r9c) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                ((uz5) obj2).v();
                TLRPC.User X12 = li7.s1(r9cVar.e).X1(Long.valueOf(j3));
                if (X12 != null) {
                    hw1 hw1Var = r9cVar.s;
                    ck.q(hw1Var, -1, X12, chat, true, new m12((Object) r9cVar, j3, (byte) 14), hw1Var.getResourceProvider());
                    return;
                }
                return;
            case 17:
                r9c r9cVar2 = (r9c) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                r9cVar2.l0.removeAll((HashSet) obj2);
                r9cVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        r9cVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ x89(Object obj, long j, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = tLObject;
        this.e = obj2;
    }

    public /* synthetic */ x89(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ x89(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
