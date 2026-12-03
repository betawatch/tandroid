// default package

import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vz(dda ddaVar, u87 u87Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 11;
        this.d = ddaVar;
        this.e = u87Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        pj7 pj7Var = (pj7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        bm6 bm6Var = pj7Var.K;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                pj7Var.b.beginTransaction();
                executeFast = pj7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (arrayList != null) {
                int size = arrayList.size();
                z = false;
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.TL_folderPeer tL_folderPeer = (TLRPC.TL_folderPeer) arrayList.get(i2);
                    long n = vh3.n(tL_folderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_folderPeer.folder_id);
                    if (tL_folderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    bm6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.TL_inputFolderPeer tL_inputFolderPeer = (TLRPC.TL_inputFolderPeer) arrayList2.get(i3);
                    long m = vh3.m(tL_inputFolderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_inputFolderPeer.folder_id);
                    if (tL_inputFolderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    bm6Var.l(m);
                }
            } else {
                executeFast.requery();
                executeFast.bindInteger(1, i);
                boolean z2 = i == 1;
                executeFast.bindInteger(2, 0);
                executeFast.bindLong(3, j);
                executeFast.step();
                z = z2;
            }
            executeFast.dispose();
            pj7Var.b.commitTransaction();
            if (!z) {
                pj7Var.m(1);
            }
            pj7Var.v1(false);
            SQLiteDatabase sQLiteDatabase = pj7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            pj7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = pj7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = pj7Var.b;
            if (sQLiteDatabase3 != null) {
                sQLiteDatabase3.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    private final void b() {
        b61 b61Var = (b61) this.d;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.e;
        ly0[] ly0VarArr = (ly0[]) this.f;
        b61Var.setLoading(true);
        TL_stars.TL_fulfillStarsSubscription tL_fulfillStarsSubscription = new TL_stars.TL_fulfillStarsSubscription();
        tL_fulfillStarsSubscription.subscription_id = starsSubscription.id;
        tL_fulfillStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
        int i = this.c;
        ConnectionsManager.getInstance(i).sendRequest(tL_fulfillStarsSubscription, new og((Object) b61Var, (Object) ly0VarArr, i, this.b, (byte) 6));
    }

    private final void c() {
        TL_stories.StoryItem storyItem;
        xbb xbbVar = (xbb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = xbbVar.a;
        HashSet hashSet = xbbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            ah7.s1(i).k4(tL_stories_stories.users, false);
            ah7.s1(i).d4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        xbbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
            tL_updateStory.peer = ah7.s1(i).y1(j);
            tL_updateStory.story = storyItem;
            xbbVar.b0(tL_updateStory);
            return;
        }
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2.endsWith(":" + j + ":" + i2)) {
                hashSet.remove(str2);
                break;
            }
        }
        hashSet.add(str);
        xbbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void d() {
        bqb bqbVar = (bqb) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        bm6 bm6Var = bqbVar.l;
        bm6 bm6Var2 = bqbVar.k;
        bm6 bm6Var3 = bqbVar.j;
        if (this.c == bqbVar.c) {
            long j = this.b;
            bm6Var3.k(j, arrayList);
            bm6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) bm6Var.f(j);
            bm6Var.l(j);
            if (j == bqbVar.d) {
                p17 p17Var = bqbVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) bm6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) bm6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        p17Var.v0(arrayList5);
                        c17 c17Var = (c17) p17Var.b;
                        if (vh3.D(j)) {
                            TLRPC.User user = (TLRPC.User) bqbVar.h.f(j);
                            c17Var.a.setQueueTitle(user != null ? jx2.m(0, user.first_name, user.last_name) : "DELETED USER");
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) bqbVar.i.f(-j);
                            c17Var.a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                        }
                        u87 u87Var = (u87) arrayList4.get(0);
                        oz3 oz3Var = new oz3((byte) 20);
                        oz3Var.H((long) (u87Var.M0() * 1000.0d));
                        oz3Var.K("android.media.metadata.ARTIST", u87Var.x1(true));
                        oz3Var.K("android.media.metadata.TITLE", u87Var.z1(true));
                        p17Var.s0(new MediaMetadataCompat((Bundle) oz3Var.b));
                    }
                }
            }
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    ((Runnable) arrayList3.get(i)).run();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x042d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        SQLiteCursor sQLiteCursor;
        boolean z;
        int i;
        SQLiteCursor queryFinalized;
        boolean z2;
        switch (this.a) {
            case 0:
                new laa((Context) this.d, this.c, ((uy4) this.e).d, null, this.b, (o05) this.f, false, false).show();
                return;
            case 1:
                uq0 uq0Var = (uq0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i2 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    pj7 messagesStorage = uq0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.J(new ki7(messagesStorage, i2, j, j2, (byte) 4));
                }
                pl.e3(runnable);
                return;
            case 2:
                ju0 ju0Var = (ju0) this.d;
                iu0 iu0Var = (iu0) this.e;
                int i3 = this.c;
                TLObject tLObject = (TLObject) this.f;
                long j3 = this.b;
                int i4 = ju0Var.a;
                boolean[] zArr = iu0Var.d;
                boolean[] zArr2 = iu0Var.b;
                ArrayList[] arrayListArr = iu0Var.a;
                zArr[i3] = false;
                if (tLObject instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                    ah7.s1(i4).k4(starsStatus.users, false);
                    ah7.s1(i4).d4(starsStatus.chats, false);
                    arrayListArr[i3].addAll(starsStatus.history);
                    zArr2[i3] = !arrayListArr[i3].isEmpty() || zArr2[i3];
                    boolean[] zArr3 = iu0Var.e;
                    boolean z3 = (starsStatus.flags & 1) == 0;
                    zArr3[i3] = z3;
                    iu0Var.c[i3] = z3 ? null : starsStatus.next_offset;
                    es7.f(i4).k(es7.E3, Long.valueOf(j3));
                    return;
                }
                return;
            case 3:
                md2 md2Var = (md2) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i5 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                long j4 = this.b;
                pc0[] pc0VarArr = md2Var.o7;
                if (user != null) {
                    pc0VarArr[i5].q(user);
                    md2Var.n7[i5].U(user, md2Var.o7[i5], null);
                    return;
                } else if (chat == null) {
                    pc0VarArr[i5].j(j4, "", "", null);
                    return;
                } else {
                    pc0VarArr[i5].p(chat);
                    md2Var.n7[i5].U(chat, md2Var.o7[i5], null);
                    return;
                }
            case 4:
                nxa nxaVar = (nxa) this.d;
                int i6 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                t46 t46Var = (t46) this.f;
                nxaVar.a(Boolean.TRUE);
                c41.Y().Q(R.raw.contact_check, 36, qf6.M0(2131749271, null)).j();
                k55.a(i6, j5, System.currentTimeMillis() + 180000, 0, new qq2(nxaVar, eVar, i6, t46Var));
                return;
            case 5:
                byte b = 5;
                byte b2 = 4;
                iw6 iw6Var = (iw6) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i7 = this.c;
                qic qicVar = (qic) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.TL_messages_allStickers) {
                    iw6Var.t1(i7, (TLRPC.TL_messages_allStickers) tLObject2, new ho0(qicVar, b2));
                    return;
                } else {
                    iw6Var.B1(i7, null, false, (int) (System.currentTimeMillis() / 1000), j6, new ho0(qicVar, b));
                    return;
                }
            case 6:
                pj7 pj7Var = (pj7) this.d;
                int i8 = this.c;
                long j7 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.e;
                String str = (String) this.f;
                try {
                    pj7Var.b.beginTransaction();
                    TLRPC.TL_message e0 = pj7Var.e0(i8, j7);
                    e0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                    e0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                    e0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                    e0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                    e0.voiceTranscriptionId = message.voiceTranscriptionId;
                    e0.voiceTranscription = str;
                    e0.voiceTranscriptionLocal = message.voiceTranscriptionLocal;
                    e0.voiceTranscriptionWords = message.voiceTranscriptionWords;
                    int i9 = 0;
                    while (i9 < 2) {
                        SQLiteDatabase sQLiteDatabase2 = pj7Var.b;
                        SQLitePreparedStatement executeFast = i9 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                        try {
                            executeFast.requery();
                            NativeByteBuffer c = r77.c(e0);
                            if (c != null) {
                                executeFast.bindByteBuffer(1, c);
                            } else {
                                executeFast.bindNull(1);
                            }
                            executeFast.bindInteger(2, i8);
                            executeFast.bindLong(3, j7);
                            executeFast.step();
                            executeFast.dispose();
                            pj7Var.b.commitTransaction();
                            if (c != null) {
                                c.reuse();
                            }
                            i9++;
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            try {
                                pj7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase3 = pj7Var.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteDatabase = pj7Var.b;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLitePreparedStatement = executeFast;
                            sQLiteDatabase = pj7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase4 = pj7Var.b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.commitTransaction();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                }
            case 7:
                pj7 pj7Var2 = (pj7) this.d;
                long j8 = this.b;
                int i10 = this.c;
                TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong = (TLRPC.TL_updates_channelDifferenceTooLong) this.e;
                wb7 wb7Var = (wb7) this.f;
                long j9 = -j8;
                try {
                    try {
                        i = 0;
                        queryFinalized = pj7Var2.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j9, new Object[0]);
                    } catch (Exception e3) {
                        e = e3;
                        z = true;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteCursor = null;
                }
                try {
                    if (queryFinalized.next()) {
                        i = queryFinalized.intValue(0);
                        z2 = false;
                    } else {
                        z2 = i10 != 0;
                    }
                    queryFinalized.dispose();
                    pj7Var2.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM topics WHERE did = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM media_topics WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j9).stepThis().dispose();
                    pj7Var2.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    iw6 mediaDataController = pj7Var2.getMediaDataController();
                    mediaDataController.getClass();
                    pl.e3(new ju6(mediaDataController, j9, (byte) 0));
                    TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                    tL_messages_dialogs.chats.addAll(tL_updates_channelDifferenceTooLong.chats);
                    tL_messages_dialogs.users.addAll(tL_updates_channelDifferenceTooLong.users);
                    tL_messages_dialogs.messages.addAll(tL_updates_channelDifferenceTooLong.messages);
                    TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
                    dialog.id = j9;
                    z = true;
                    try {
                        dialog.flags = 1;
                        dialog.notify_settings = null;
                        dialog.pinned = i != 0;
                        dialog.pinnedNum = i;
                        tL_messages_dialogs.dialogs.add(dialog);
                        pj7Var2.g1(tL_messages_dialogs, 0);
                        try {
                            pj7Var2.U1(j9, j8, new ArrayList(), null);
                        } catch (Exception e4) {
                            e = e4;
                            z = true;
                            pj7Var2 = pj7Var2;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                    try {
                        pl.e3(new au6((Object) pj7Var2, j9, (Object) tL_updates_channelDifferenceTooLong, (byte) 18));
                        if (z2) {
                            if (i10 == 1) {
                                pj7Var2.getMessagesController().E(j8, true);
                            } else {
                                pj7Var2.getMessagesController().B0(j8, false);
                            }
                        }
                        if (i10 != 1) {
                            q4c q4cVar = pj7Var2.getMessagesController().j4;
                            q4cVar.getClass();
                            z = true;
                            pl.e3(new uq2((Object) q4cVar, j8, z, (byte) 4));
                        }
                    } catch (Exception e6) {
                        e = e6;
                        z = true;
                        sQLiteCursor = null;
                        try {
                            pj7Var2.p(e, z);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            wb7Var.run();
                            return;
                        } catch (Throwable th5) {
                            th = th5;
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th;
                        }
                    }
                } catch (Exception e7) {
                    e = e7;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    pj7Var2.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    wb7Var.run();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                wb7Var.run();
                return;
            case 8:
                a();
                return;
            case 9:
                oxa oxaVar = (oxa) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j10 = this.b;
                String str2 = (String) this.f;
                int i11 = this.c;
                oxaVar.run();
                gy7.w(tL_starGiftUnique, j10 != 0 ? qf6.a0(null, null, 2131749610, str2, vh3.r(i11, j10)) : qf6.a0(null, null, 2131749611, str2));
                return;
            case 10:
                bxa bxaVar = (bxa) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.e;
                String str3 = (String) this.f;
                int i12 = this.c;
                long j11 = this.b;
                bxaVar.run();
                gy7.w(tL_starGiftUnique2, qf6.a0(null, null, 2131749605, str3));
                String str4 = tL_starGiftUnique2.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                pl.f3(new ww1(i12, 0, j11, str4, true), gy7.b[0]);
                return;
            case 11:
                dda ddaVar = (dda) this.d;
                u87 u87Var = (u87) this.e;
                TLRPC.Message message2 = (TLRPC.Message) this.f;
                long j12 = this.b;
                int i13 = this.c;
                int f1 = u87Var.f1();
                u87Var.k = message2;
                u87Var.M1 = true;
                es7 notificationCenter = ddaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(f1);
                Integer valueOf2 = Integer.valueOf(message2.id);
                Long valueOf3 = Long.valueOf(j12);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message2, valueOf3, 0L, 0, bool);
                ddaVar.getNotificationCenter().k(22, Integer.valueOf(f1), Integer.valueOf(message2.id), message2, Long.valueOf(j12), 0L, 0, bool);
                ddaVar.c0(i13);
                ddaVar.h0(i13, false);
                return;
            case 12:
                b();
                return;
            case 13:
                c();
                return;
            case 14:
                d();
                return;
            default:
                z zVar = (z) this.d;
                long j13 = this.b;
                int i14 = this.c;
                String str5 = (String) this.e;
                String str6 = (String) this.f;
                if (zVar.A) {
                    p7d.a.execute(new hwa(zVar, j13, (byte) 9));
                    return;
                }
                zVar.v = j13;
                int i15 = zVar.M;
                if (i15 != i14 && i15 > 0) {
                    zVar.c.m(j13, i15 / zVar.l);
                }
                if (!zVar.H.equals(str5)) {
                    zVar.c.i(j13, zVar.H.getBytes(StandardCharsets.UTF_8));
                }
                if (zVar.k != null && !zVar.k.equals(str6)) {
                    zVar.c.h(j13, zVar.k.getBytes(StandardCharsets.UTF_8));
                }
                zVar.I = true;
                zVar.c.l(j13, zVar.L);
                zVar.e();
                return;
        }
    }

    public /* synthetic */ vz(uq0 uq0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = uq0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public /* synthetic */ vz(oxa oxaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, String str, int i) {
        this.a = (byte) 9;
        this.d = oxaVar;
        this.e = tL_starGiftUnique;
        this.b = j;
        this.f = str;
        this.c = i;
    }

    public /* synthetic */ vz(Context context, int i, uy4 uy4Var, long j, o05 o05Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = uy4Var;
        this.b = j;
        this.f = o05Var;
    }

    public /* synthetic */ vz(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ vz(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ vz(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public /* synthetic */ vz(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
