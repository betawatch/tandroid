// default package

import android.content.Context;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class xd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xd7(fy1 fy1Var, int i, MediaMetadataRetriever mediaMetadataRetriever, long j) {
        this.a = (byte) 21;
        this.b = fy1Var;
        this.d = i;
        this.e = mediaMetadataRetriever;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0182  */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        boolean z;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        long j;
        ArrayList<TLRPC.ReactionCount> arrayList;
        ?? r2;
        SQLiteCursor sQLiteCursor2;
        SQLiteCursor sQLiteCursor3;
        NativeByteBuffer byteBufferValue;
        xd7 xd7Var = this;
        xl7 xl7Var = (xl7) xd7Var.b;
        qfc qfcVar = (qfc) xd7Var.e;
        try {
            long e = xl7Var.getUserConfig().e();
            xl7Var.b.beginTransaction();
            long j2 = 0;
            int i = 0;
            qfc qfcVar2 = null;
            while (true) {
                sQLiteDatabase2 = xl7Var.b;
                j = xd7Var.c;
                if (i >= 2) {
                    break;
                }
                int i2 = xd7Var.d;
                if (i == 0) {
                    Locale locale = Locale.US;
                    r2 = 0;
                    sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_v2 WHERE mid = " + i2 + " AND uid = " + j, new Object[0]);
                } else {
                    Locale locale2 = Locale.US;
                    r2 = 0;
                    sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE mid = " + i2 + " AND uid = " + j, new Object[0]);
                }
                try {
                    if (!sQLiteCursor2.next() || (byteBufferValue = sQLiteCursor2.byteBufferValue(r2)) == 0) {
                        sQLiteCursor3 = sQLiteCursor2;
                    } else {
                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r2), r2);
                        if (TLdeserialize != null) {
                            sQLiteCursor3 = sQLiteCursor2;
                            try {
                                TLdeserialize.readAttachPath(byteBufferValue, xl7Var.getUserConfig().n);
                                byteBufferValue.reuse();
                                if (qfcVar2 == null) {
                                    qfc qfcVar3 = TLdeserialize.reactions;
                                    j2 = xa7.Y1(e, TLdeserialize);
                                    qfcVar2 = qfcVar3;
                                }
                                xa7.u6(TLdeserialize, qfcVar);
                                SQLiteDatabase sQLiteDatabase3 = xl7Var.b;
                                SQLitePreparedStatement executeFast = i == 0 ? sQLiteDatabase3.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase3.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                xa7.F5(TLdeserialize);
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                TLdeserialize.serializeToStream(nativeByteBuffer);
                                executeFast.requery();
                                executeFast.bindByteBuffer(1, nativeByteBuffer);
                                executeFast.bindInteger(2, i2);
                                executeFast.bindLong(3, j);
                                executeFast.step();
                                nativeByteBuffer.reuse();
                                executeFast.dispose();
                                if (e == j) {
                                    xl7Var.b.executeFast("DELETE FROM tag_message_id WHERE mid = " + TLdeserialize.id).stepThis().dispose();
                                    SQLitePreparedStatement executeFast2 = xl7Var.b.executeFast("REPLACE INTO tag_message_id VALUES(?, ?, ?, ?)");
                                    xl7Var.f(executeFast2, TLdeserialize);
                                    executeFast2.dispose();
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = sQLiteCursor3;
                                z = true;
                                try {
                                    xl7Var.p(e, z);
                                    SQLiteDatabase sQLiteDatabase4 = xl7Var.b;
                                    if (sQLiteDatabase4 != null) {
                                        sQLiteDatabase4.commitTransaction();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    sQLiteDatabase = xl7Var.b;
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.commitTransaction();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteCursor = sQLiteCursor3;
                                sQLiteDatabase = xl7Var.b;
                                if (sQLiteDatabase != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                throw th;
                            }
                        } else {
                            sQLiteCursor3 = sQLiteCursor2;
                            byteBufferValue.reuse();
                        }
                    }
                    sQLiteCursor3.dispose();
                    i++;
                    xd7Var = this;
                } catch (Exception e3) {
                    e = e3;
                    sQLiteCursor3 = sQLiteCursor2;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor3 = sQLiteCursor2;
                }
            }
            sQLiteDatabase2.commitTransaction();
            if (j == e && qfcVar2 != null && (arrayList = qfcVar2.results) != null && (!arrayList.isEmpty() || qfcVar == null || !qfcVar.results.isEmpty())) {
                nm.h3(new kg7((Object) xl7Var, (Object) qfcVar2, (Object) qfcVar, j2, (byte) 19));
            }
            SQLiteDatabase sQLiteDatabase5 = xl7Var.b;
            if (sQLiteDatabase5 != null) {
                sQLiteDatabase5.commitTransaction();
            }
        } catch (Exception e4) {
            e = e4;
            z = true;
            sQLiteCursor = null;
        } catch (Throwable th4) {
            th = th4;
            sQLiteCursor = null;
        }
    }

    private final void b() {
        tub R;
        qzc k0;
        vfa vfaVar = (vfa) this.b;
        byte[] bArr = (byte[]) this.e;
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        sb.append(j);
        sb.append("_");
        int i = this.d;
        sb.append(i);
        sb.append("_");
        sb.append(Utilities.f(bArr));
        sb.append("_0");
        String sb2 = sb.toString();
        vfaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = vfaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (!fj3.D(j)) {
            long j2 = -j;
            if (vfaVar.getMessagesController().O0(Long.valueOf(j2)) == null && (R = vfaVar.getMessagesStorage().R(j2)) != null) {
                vfaVar.getMessagesController().h4(R, true);
            }
        } else if (vfaVar.getMessagesController().b2(Long.valueOf(j)) == null && (k0 = vfaVar.getMessagesStorage().k0(j)) != null) {
            vfaVar.getMessagesController().p4(k0, true, false);
        }
        qxd qxdVar = new qxd();
        qxdVar.peer = vfaVar.getMessagesController().n1(j);
        qxdVar.msg_id = i;
        qxdVar.game = false;
        if (bArr != null) {
            qxdVar.data = bArr;
        }
        vfaVar.getConnectionsManager().sendRequest(qxdVar, new zv8(vfaVar, sb2, list, (byte) 11), 2);
        vfaVar.getMessagesController().w3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        dfe dfeVar = (dfe) this.b;
        xl7 xl7Var = (xl7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = xl7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, b6f.h(i).n);
                    byteBufferValue.reuse();
                    if (xa7.X3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        xa7 xa7Var = new xa7(i, TLdeserialize, false, true);
                        arrayList.add(xa7Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), xa7Var.D1(true), xa7Var.B1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
        nm.h3(new v00((Object) dfeVar, i, j, (Object) arrayList, (Object) arrayList2, (byte) 13));
    }

    private final void d() {
        i0f i0fVar = (i0f) this.b;
        xa7 xa7Var = (xa7) this.e;
        xa7Var.k.originalLanguage = "und";
        i0fVar.getMessagesStorage().d2(this.c, xa7Var.k);
        i0fVar.y.remove(Integer.valueOf(this.d));
    }

    private final void e() {
        fy1 fy1Var = (fy1) this.b;
        int i = this.d;
        MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.e;
        long j = this.c;
        if (i != fy1Var.k0) {
            try {
                mediaMetadataRetriever.release();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        synchronized (odf.m0) {
            fy1Var.r = mediaMetadataRetriever;
        }
        if (j > 0) {
            fy1Var.a = j;
        }
        fy1Var.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0183  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        long[] jArr;
        final long j;
        final long j2;
        long j3;
        nr0 nr0Var;
        int i2;
        long[] jArr2;
        long j4;
        long j5;
        long j6;
        nr0 nr0Var2;
        int i3;
        sr0 sr0Var;
        boolean isEmpty;
        SQLiteDatabase sQLiteDatabase;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteCursor queryFinalized;
        tub tubVar;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 2;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r9 = null;
        r9 = null;
        r9 = null;
        SQLiteCursor sQLiteCursor = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        long j7 = this.c;
        int i4 = this.d;
        int i5 = 0;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hoc hocVar = (hoc) obj;
                final sr0 b3 = sr0.b(((gj7) obj2).currentAccount);
                i75 i75Var = b3.a;
                long j8 = hocVar.random_id;
                TLRPC.TL_textWithEntities tL_textWithEntities = hocVar.text;
                boolean z = hocVar.can_stop;
                boolean z2 = hocVar.keep_on_stop;
                StringBuilder sb = new StringBuilder("[BotForum] onDraftNewDraft ");
                long j9 = this.c;
                sb.append(j9);
                sb.append(" ");
                int i6 = this.d;
                sb.append(i6);
                sb.append(" ");
                sb.append(j8);
                tg4.b(sb.toString());
                long j10 = i6;
                LongSparseArray z3 = b3.b.z(j9, j10);
                if ((z3 == null ? null : z3.get(j8)) != null) {
                    tg4.b("[BotForum] onDraftNewDraft ignore " + j9 + " " + i6 + " " + j8);
                    return;
                }
                LongSparseArray z4 = i75Var.z(j9, j10);
                if (z4 == null || z4.size() <= 0) {
                    i = i6;
                    jArr = null;
                } else {
                    long[] jArr3 = new long[z4.size()];
                    int size = z4.size();
                    i = i6;
                    for (int i7 = 0; i7 < size; i7++) {
                        jArr3[i7] = z4.keyAt(i7);
                    }
                    jArr = jArr3;
                }
                LongSparseArray z5 = i75Var.z(j9, j10);
                nr0 nr0Var3 = (nr0) (z5 == null ? null : z5.get(j8));
                if (nr0Var3 == null) {
                    nr0 nr0Var4 = new nr0(j8, b3.getUserConfig().i());
                    j = j8;
                    i75Var.J(j9, j10, j, nr0Var4);
                    j3 = j10;
                    j2 = j9;
                    nr0Var = nr0Var4;
                } else {
                    j = j8;
                    j2 = j9;
                    j3 = j10;
                    nr0Var = nr0Var3;
                }
                nr0Var.d = z2;
                nr0Var.c = z;
                if (jArr != null) {
                    int length = jArr.length;
                    int i8 = 0;
                    while (i8 < length) {
                        long j11 = jArr[i8];
                        if (j11 == j) {
                            i2 = i;
                        } else {
                            Runnable runnable = ((nr0) z4.get(j11)).f;
                            if (runnable != null) {
                                nm.r(runnable);
                            }
                            int i9 = i;
                            long j12 = j2;
                            b3.f(j12, i9, j11);
                            j2 = j12;
                            i2 = i9;
                        }
                        i8++;
                        i = i2;
                    }
                }
                final int i10 = i;
                Runnable runnable2 = nr0Var.f;
                if (runnable2 != null) {
                    nm.r(runnable2);
                }
                final byte b4 = 1;
                long j13 = j2;
                nr0Var.f = new Runnable() { // from class: jr0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b4) {
                            case 0:
                                b3.f(j2, i10, j);
                                break;
                            default:
                                b3.f(j2, i10, j);
                                break;
                        }
                    }
                };
                nr0Var.g = tL_textWithEntities;
                int i11 = nr0Var.b;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.dialog_id = j13;
                tL_message.peer_id = b3.getMessagesController().C1(j13);
                tL_message.from_id = b3.getMessagesController().C1(j13);
                tL_message.local_id = i11;
                tL_message.id = i11;
                tL_message.random_id = j;
                tL_message.message = tL_textWithEntities.text;
                tL_message.entities = tL_textWithEntities.entities;
                tL_message.flags |= 128;
                tL_message.date = b3.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                tL_message.flags |= 16;
                tL_messageReplyHeader.forum_topic = true;
                tL_messageReplyHeader.reply_to_top_id = i10;
                tL_messageReplyHeader.flags |= 2;
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.flags |= 512;
                xa7 xa7Var = new xa7(b3.currentAccount, tL_message, false, true);
                xa7Var.Z1 = true;
                xa7Var.S1 = false;
                nr0Var.h = xa7Var;
                nm.i3(nr0Var.f, b3.getAppGlobalConfig().H.g(timeUnit));
                b3.getNotificationCenter().k(yv7.T5, new pr0(j13, j3, nr0Var.h));
                return;
            case 1:
                foc focVar = (foc) obj;
                sr0 b5 = sr0.b(((gj7) obj2).currentAccount);
                i75 i75Var2 = b5.a;
                long j14 = focVar.random_id;
                ylc ylcVar = focVar.rich_message;
                boolean z6 = focVar.can_stop;
                boolean z7 = focVar.keep_on_stop;
                StringBuilder sb2 = new StringBuilder("[BotForum] onDraftNewDraft (rich_message) ");
                long j15 = this.c;
                sb2.append(j15);
                sb2.append(" ");
                int i12 = this.d;
                sb2.append(i12);
                sb2.append(" ");
                sb2.append(j14);
                tg4.b(sb2.toString());
                long j16 = i12;
                LongSparseArray z8 = b5.b.z(j15, j16);
                if ((z8 == null ? null : z8.get(j14)) != null) {
                    tg4.b("[BotForum] onDraftNewDraft (rich_message) ignore " + j15 + " " + i12 + " " + j14);
                    return;
                }
                LongSparseArray z9 = i75Var2.z(j15, j16);
                if (z9 == null || z9.size() <= 0) {
                    jArr2 = null;
                } else {
                    jArr2 = new long[z9.size()];
                    int size2 = z9.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        jArr2[i13] = z9.keyAt(i13);
                    }
                }
                LongSparseArray z10 = i75Var2.z(j15, j16);
                nr0 nr0Var5 = (nr0) (z10 == null ? null : z10.get(j14));
                if (nr0Var5 == null) {
                    nr0 nr0Var6 = new nr0(j14, b5.getUserConfig().i());
                    j4 = j15;
                    i75Var2.J(j4, j16, j14, nr0Var6);
                    j6 = j16;
                    j5 = j14;
                    nr0Var2 = nr0Var6;
                } else {
                    j4 = j15;
                    j5 = j14;
                    j6 = j16;
                    nr0Var2 = nr0Var5;
                }
                nr0Var2.d = z7;
                nr0Var2.c = z6;
                if (jArr2 != null) {
                    int length2 = jArr2.length;
                    int i14 = 0;
                    while (i14 < length2) {
                        long j17 = jArr2[i14];
                        if (j17 == j5) {
                            i3 = i12;
                            sr0Var = b5;
                        } else {
                            Runnable runnable3 = ((nr0) z9.get(j17)).f;
                            if (runnable3 != null) {
                                nm.r(runnable3);
                            }
                            i3 = i12;
                            sr0Var = b5;
                            sr0Var.f(j4, i3, j17);
                        }
                        i14++;
                        b5 = sr0Var;
                        i12 = i3;
                    }
                }
                final int i15 = i12;
                final sr0 sr0Var2 = b5;
                Runnable runnable4 = nr0Var2.f;
                if (runnable4 != null) {
                    nm.r(runnable4);
                }
                final long j18 = j4;
                final byte b6 = 0;
                final long j19 = j5;
                nr0Var2.f = new Runnable() { // from class: jr0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b6) {
                            case 0:
                                sr0Var2.f(j18, i15, j19);
                                break;
                            default:
                                sr0Var2.f(j18, i15, j19);
                                break;
                        }
                    }
                };
                int i16 = nr0Var2.b;
                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                tL_message2.dialog_id = j18;
                tL_message2.peer_id = sr0Var2.getMessagesController().C1(j18);
                tL_message2.from_id = sr0Var2.getMessagesController().C1(j18);
                tL_message2.local_id = i16;
                tL_message2.id = i16;
                tL_message2.random_id = j5;
                tL_message2.message = "";
                tL_message2.flags |= TLObject.FLAG_13;
                tL_message2.rich_message = ylcVar;
                tL_message2.date = sr0Var2.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                tL_message2.reply_to = tL_messageReplyHeader2;
                tL_message2.flags |= 16;
                tL_messageReplyHeader2.forum_topic = true;
                tL_messageReplyHeader2.reply_to_top_id = i15;
                tL_messageReplyHeader2.flags |= 2;
                tL_message2.media = new TLRPC.TL_messageMediaEmpty();
                tL_message2.flags |= 512;
                xa7 xa7Var2 = new xa7(sr0Var2.currentAccount, tL_message2, false, true);
                xa7Var2.Z1 = true;
                xa7Var2.S1 = false;
                nr0Var2.h = xa7Var2;
                nm.i3(nr0Var2.f, sr0Var2.getAppGlobalConfig().H.g(timeUnit));
                sr0Var2.getNotificationCenter().k(yv7.T5, new pr0(j18, j6, nr0Var2.h));
                return;
            case 2:
                l lVar = (l) obj2;
                TLObject tLObject = (TLObject) obj;
                if (lVar.L0 != 0) {
                    lVar.L0 = 0;
                    lVar.Z(false);
                    if (tLObject != null) {
                        l7d l7dVar = (l7d) tLObject;
                        gj7.w1(i4).q4(l7dVar.users, false);
                        xl7.b0(i4).r1(l7dVar.users, l7dVar.chats, false, true);
                        if (l7dVar.users.isEmpty()) {
                            return;
                        }
                        lVar.N(j7, l7dVar.users.get(0));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                u11 u11Var = (u11) obj2;
                byte[] bArr = (byte[]) obj;
                if (u11Var.u) {
                    return;
                }
                u11Var.f.put(Long.valueOf(j7), new r11(i4, bArr));
                if (j7 == u11Var.m) {
                    u11Var.m = -1L;
                }
                if (u11Var.t || u11Var.u) {
                    return;
                }
                u11Var.t = true;
                u11Var.c.postDelayed(new s11(u11Var, b2), 16L);
                return;
            case 4:
                ((p) obj2).a(Float.valueOf(((int[]) obj)[0] / i4), Boolean.valueOf(System.currentTimeMillis() - j7 > 250));
                return;
            case 5:
                jwf jwfVar = (jwf) obj;
                nb5 nb5Var = ((mb5) obj2).c;
                if (!nb5Var.c(jwfVar, i4)) {
                    nb5Var.d("closing stale connected websocket; attempt=" + i4);
                    jwfVar.c();
                    return;
                }
                nb5Var.d("websocket connected after " + (SystemClock.elapsedRealtime() - j7) + " ms");
                jb5 jb5Var = nb5Var.o;
                try {
                    JSONArray put = new JSONArray().put(nb5Var.b);
                    StringBuilder sb3 = new StringBuilder("wallet-");
                    int i17 = nb5Var.g + 1;
                    nb5Var.g = i17;
                    sb3.append(i17);
                    nb5Var.f = sb3.toString();
                    JSONObject put2 = new JSONObject().put("operation", "subscribe").put("id", nb5Var.f).put("types", new JSONArray().put("transactions").put("account_state_change")).put("include_address_book", true).put("addresses", put).put("min_finality", "pending");
                    nm.r(jb5Var);
                    nm.i3(jb5Var, 30000L);
                    nb5Var.g(put2.toString());
                    return;
                } catch (JSONException unused) {
                    nb5Var.f("could not encode subscription");
                    return;
                }
            case 6:
                sc5 sc5Var = (sc5) obj2;
                sc5Var.getClass();
                lce lceVar = new lce();
                long j20 = this.c;
                lceVar.session_id = Long.valueOf(j20);
                sc5Var.f.sendRequestTyped(lceVar, new lc(r13 ? (byte) 1 : (byte) 0), new hc5(sc5Var, (yb5) obj, j20, this.d, (byte) 0));
                return;
            case 7:
                sy6 sy6Var = (sy6) obj2;
                if (((ArrayList) obj) != null && j7 != 0) {
                    sy6Var.b0[i4] = j7;
                }
                sy6Var.d1(i4, false, false);
                return;
            case 8:
                sy6 sy6Var2 = (sy6) obj2;
                wpb wpbVar = (wpb) obj;
                try {
                    if (wpbVar != null) {
                        sy6Var2.getMessagesStorage().b.executeFast("DELETE FROM attach_menu_bots").stepThis().dispose();
                        SQLitePreparedStatement executeFast = sy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO attach_menu_bots VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(wpbVar.getObjectSize());
                        wpbVar.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindLong(2, j7);
                        executeFast.bindInteger(3, i4);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = sy6Var2.getMessagesStorage().b.executeFast("UPDATE attach_menu_bots SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i4);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 9:
                gj7 gj7Var = (gj7) obj2;
                k9d k9dVar = (k9d) obj;
                gj7Var.J4 = gj7Var.getConnectionsManager().getCurrentTime();
                yxb yxbVar = gj7Var.v2;
                long j21 = this.c;
                if (yxbVar != null && j21 != yxbVar.id) {
                    gj7Var.B4();
                }
                yxb yxbVar2 = (yxb) gj7Var.W.f(j21);
                gj7Var.v2 = yxbVar2;
                if (yxbVar2 != null) {
                    gj7Var.s2 = false;
                    gj7Var.o5(null);
                    gj7Var.getNotificationCenter().k(3, Boolean.TRUE);
                    return;
                }
                xo6 xo6Var = new xo6();
                xo6 xo6Var2 = new xo6();
                for (int i18 = 0; i18 < k9dVar.users.size(); i18++) {
                    qzc qzcVar = k9dVar.users.get(i18);
                    xo6Var.k(qzcVar.id, qzcVar);
                }
                for (int i19 = 0; i19 < k9dVar.chats.size(); i19++) {
                    tub tubVar2 = k9dVar.chats.get(i19);
                    xo6Var2.k(tubVar2.id, tubVar2);
                }
                izd izdVar = new izd();
                e3c e3cVar = new e3c();
                cic cicVar = k9dVar.peer;
                if (cicVar == null) {
                    yxb yxbVar3 = gj7Var.v2;
                    if (yxbVar3 != null) {
                        long j22 = yxbVar3.id;
                        if (j22 < 0) {
                            tub O0 = gj7Var.O0(Long.valueOf(-j22));
                            if (pe2.r0(O0) || O0.restricted) {
                                gj7Var.x4(gj7Var.v2);
                            }
                        } else {
                            gj7Var.x4(yxbVar3);
                        }
                        gj7Var.v2 = null;
                        gj7Var.o5(null);
                        gj7Var.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                    return;
                }
                if (cicVar.user_id != 0) {
                    z5c z5cVar = new z5c();
                    e3cVar.peer = z5cVar;
                    long j23 = k9dVar.peer.user_id;
                    z5cVar.user_id = j23;
                    qzc qzcVar2 = (qzc) xo6Var.f(j23);
                    if (qzcVar2 != null) {
                        e3cVar.peer.access_hash = qzcVar2.access_hash;
                    }
                } else if (cicVar.chat_id != 0) {
                    v5c v5cVar = new v5c();
                    e3cVar.peer = v5cVar;
                    long j24 = k9dVar.peer.chat_id;
                    v5cVar.chat_id = j24;
                    tub tubVar3 = (tub) xo6Var2.f(j24);
                    if (tubVar3 != null) {
                        e3cVar.peer.access_hash = tubVar3.access_hash;
                    }
                } else {
                    r5c r5cVar = new r5c();
                    e3cVar.peer = r5cVar;
                    long j25 = k9dVar.peer.channel_id;
                    r5cVar.channel_id = j25;
                    tub tubVar4 = (tub) xo6Var2.f(j25);
                    if (tubVar4 != null) {
                        e3cVar.peer.access_hash = tubVar4.access_hash;
                    }
                }
                izdVar.peers.add(e3cVar);
                gj7Var.t2 = gj7Var.getConnectionsManager().sendRequest(izdVar, new yh((Object) gj7Var, this.d, (Object) k9dVar, j21, (byte) 5));
                return;
            case 10:
                xl7 xl7Var = (xl7) obj2;
                String str = (String) obj;
                try {
                    try {
                        isEmpty = str.isEmpty();
                        sQLiteDatabase = xl7Var.b;
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    xl7Var.p(e2, true);
                    if (0 == 0) {
                        return;
                    }
                }
                if (isEmpty) {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM widget_state WHERE uid = " + j7 + " AND mid = " + i4).stepThis().dispose();
                    return;
                }
                sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO widget_state VALUES(?, ?, ?)");
                sQLitePreparedStatement2.bindLong(1, j7);
                sQLitePreparedStatement2.bindInteger(2, i4);
                sQLitePreparedStatement2.bindString(3, str);
                sQLitePreparedStatement2.step();
                sQLitePreparedStatement2.dispose();
                return;
            case 11:
                ((xl7) obj2).getMessagesController().m4.E(j7, (TLRPC.TL_forumTopic) obj, i4);
                return;
            case 12:
                xl7 xl7Var2 = (xl7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                try {
                    try {
                        xl7Var2.b.beginTransaction();
                        TLRPC.TL_message f0 = xl7Var2.f0(i4, j7);
                        f0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                        f0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                        f0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                        f0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                        f0.voiceTranscriptionId = message.voiceTranscriptionId;
                        f0.voiceTranscriptionExpanded = message.voiceTranscriptionExpanded;
                        while (true) {
                            SQLiteDatabase sQLiteDatabase2 = xl7Var2.b;
                            if (i5 >= 2) {
                                sQLiteDatabase2.commitTransaction();
                                SQLiteDatabase sQLiteDatabase3 = xl7Var2.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast3 = i5 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast3.requery();
                                NativeByteBuffer c = v97.c(f0);
                                if (c != null) {
                                    executeFast3.bindByteBuffer(1, c);
                                } else {
                                    executeFast3.bindNull(1);
                                }
                                executeFast3.bindInteger(2, i4);
                                executeFast3.bindLong(3, j7);
                                executeFast3.step();
                                executeFast3.dispose();
                                if (c != null) {
                                    c.reuse();
                                }
                                i5++;
                            } catch (Exception e3) {
                                e = e3;
                                sQLitePreparedStatement4 = executeFast3;
                                xl7Var2.p(e, true);
                                SQLiteDatabase sQLiteDatabase4 = xl7Var2.b;
                                if (sQLiteDatabase4 != null) {
                                    sQLiteDatabase4.commitTransaction();
                                }
                                if (sQLitePreparedStatement4 != null) {
                                    sQLitePreparedStatement4.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                sQLitePreparedStatement3 = executeFast3;
                                SQLiteDatabase sQLiteDatabase5 = xl7Var2.b;
                                if (sQLiteDatabase5 != null) {
                                    sQLiteDatabase5.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 != null) {
                                    sQLitePreparedStatement3.dispose();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            case 13:
                xl7 xl7Var3 = (xl7) obj2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj;
                try {
                    SQLiteDatabase sQLiteDatabase6 = xl7Var3.b;
                    Locale locale2 = Locale.US;
                    queryFinalized = sQLiteDatabase6.queryFinalized("SELECT data FROM chats WHERE uid = " + j7, new Object[0]);
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = null;
                }
                try {
                    if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tubVar = null;
                    } else {
                        tubVar = tub.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tubVar != null) {
                        if (tubVar.default_banned_rights == null || i4 >= tubVar.version) {
                            tubVar.default_banned_rights = tL_chatBannedRights;
                            tubVar.flags |= 262144;
                            tubVar.version = i4;
                            sQLitePreparedStatement = xl7Var3.b.executeFast("UPDATE chats SET data = ? WHERE uid = ?");
                            try {
                                try {
                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tubVar.getObjectSize());
                                    tubVar.serializeToStream(nativeByteBuffer2);
                                    sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer2);
                                    sQLitePreparedStatement.bindLong(2, tubVar.id);
                                    sQLitePreparedStatement.step();
                                    nativeByteBuffer2.reuse();
                                    sQLitePreparedStatement.dispose();
                                    return;
                                } catch (Exception e6) {
                                    e = e6;
                                    xl7Var3.p(e, true);
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e7) {
                    e = e7;
                    sQLiteCursor = queryFinalized;
                    sQLitePreparedStatement = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    sQLitePreparedStatement = null;
                    if (sQLiteCursor != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    throw th;
                }
                break;
            case 14:
                a();
                return;
            case 15:
                ((boolean[]) obj2)[0] = true;
                l18.b.add(Long.valueOf(j7));
                l18.j(j7, 60000L);
                l18.d.put(l18.a(i4, j7), Long.valueOf(SystemClock.elapsedRealtime() + 600000));
                l18.c();
                n41 Q = l18.h().Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131749431, (String) obj));
                Q.u = true;
                Q.j();
                return;
            case 16:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj2).getMessagesController().S1().a(i4, j7, (ArrayList) obj);
                return;
            case 17:
                b();
                return;
            case 18:
                ((v61) obj2).setLoading(false);
                dz0 dz0Var = ((dz0[]) obj)[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                }
                o5b.v(i4, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(yv1.ra(j7));
                    return;
                }
                return;
            case 19:
                c();
                return;
            case 20:
                d();
                return;
            case 21:
                e();
                return;
            default:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (wie) obj, (Context) obj2);
                String M0 = ki6.M0(2131742515, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.W2(ki6.V(null, null, 2131742513, c.F(i4).s(j7, true)));
                h50.v(null, 2131742505, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ xd7(xl7 xl7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = xl7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    public /* synthetic */ xd7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public /* synthetic */ xd7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public /* synthetic */ xd7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public /* synthetic */ xd7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
