// default package

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yj7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        WeakReference weakReference = (WeakReference) this.b;
        int[] iArr = (int[]) this.c;
        st7 st7Var = (st7) weakReference.get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || st7Var == null) {
            return;
        }
        ot7 ot7Var = st7Var.b[0];
        if (st7Var.h) {
            return;
        }
        boolean z = ot7Var.E;
        ArrayList arrayList = ot7Var.a;
        if (z) {
            boolean z2 = ot7Var.t;
            if (z2 && ot7Var.y) {
                ot7Var.A = true;
                ot7Var.x = true;
                return;
            }
            if (!ot7Var.u) {
                ot7Var.B = z2;
                return;
            }
            st7Var.B1();
            int size = arrayList.size() - 1;
            while (size >= 0 && (!(arrayList.get(size) instanceof xa7) || !ot7Var.g.contains(st7.M1(((xa7) arrayList.get(size)).k)))) {
                size--;
            }
            HashSet hashSet = new HashSet();
            for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                if (arrayList.get(size2) instanceof xa7) {
                    hashSet.add(st7.N1(ot7Var, size2));
                } else {
                    arrayList.remove(size2);
                }
            }
            ut7 o0 = st7Var.o0(0);
            if (o0 != null) {
                ArrayList arrayList2 = o0.d;
                int i2 = 0;
                int i3 = 0;
                while (i2 < arrayList2.size()) {
                    tt7 tt7Var = (tt7) arrayList2.get(i2);
                    if (hashSet.contains(tt7Var.i)) {
                        int i4 = i2 - 1;
                        arrayList2.remove(i2);
                        tt7Var.i = null;
                        if (tt7Var.k || tt7Var.j) {
                            i2 = i4;
                        } else {
                            o0.c.add(i3, tt7Var);
                            i2 = i4;
                            i3++;
                        }
                    }
                    i2++;
                }
            }
            ot7Var.v = false;
            ot7Var.w = false;
            ot7Var.A = false;
            st7Var.z0(0);
            st7Var.h2(true);
            st7Var.Q1(0);
            if (!ot7Var.t) {
                st7Var.y1(0, false);
            } else {
                ot7Var.B = true;
                st7Var.g2(ot7Var);
            }
        }
    }

    private final void b() {
        ((st7) this.b).g1((nt7) this.c);
    }

    private final void c() {
        e eVar = (e) this.b;
        u41.b0(eVar).Q(R.raw.news_thumb_up, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void d() {
        ((gu7) this.b).a.presentFragment(yv1.ra(((qzc) this.c).id));
    }

    private final void e() {
        ((gc5) this.b).a((qzc) this.c);
    }

    private final void f() {
        ((gu7) this.b).a.presentFragment(ProfileActivity.m3(((qzc[]) this.c)[0].id));
    }

    private final void g() {
        e21.r(((gu7) this.b).a.getParentActivity(), Uri.parse(((eqb) this.c).url), true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05bb  */
    /* JADX WARN: Type inference failed for: r20v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [org.telegram.tgnet.TLObject, vub] */
    /* JADX WARN: Type inference failed for: r9v33 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        boolean z;
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        int i2;
        String str;
        int i3;
        String[] strArr;
        int i4;
        NativeByteBuffer c;
        String[] strArr2;
        int i5;
        int i6;
        int i7;
        SQLiteCursor queryFinalized;
        qvb qvbVar;
        NativeByteBuffer byteBufferValue;
        int i8 = 7;
        ?? r7 = 0;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r7 = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r7 = null;
        SQLiteCursor sQLiteCursor2 = null;
        int i9 = 2;
        int i10 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                xl7 xl7Var = (xl7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = xl7Var.j();
                        synchronized (xl7Var.Y) {
                            if (xl7Var.Z != sQLiteDatabase3) {
                                return;
                            }
                            if (!j) {
                                try {
                                    sQLiteDatabase3.interrupt();
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    } catch (InterruptedException unused2) {
                        return;
                    }
                }
            case 1:
                ((mg2) this.b).a((ArrayList) this.c);
                return;
            case 2:
                xl7 xl7Var2 = (xl7) this.b;
                ta taVar = (ta) this.c;
                try {
                    try {
                        xl7Var2.b.beginTransaction();
                        String[] strArr3 = {"messages_v2", "messages_topics"};
                        int i11 = 0;
                        i = 0;
                        while (i11 < i9) {
                            try {
                                str = strArr3[i11];
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                SQLiteCursor queryFinalized2 = xl7Var2.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i10]);
                                i3 = i10;
                                while (queryFinalized2.next()) {
                                    try {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i9);
                                        if (byteBufferValue2 != null) {
                                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                            v97.b(tL_message, byteBufferValue2);
                                            byteBufferValue2.reuse();
                                            boolean z2 = tL_message.voiceTranscriptionLocal;
                                            if (!z2) {
                                                try {
                                                    if (tL_message.videoSpeechLanguage == null) {
                                                    }
                                                } catch (Exception e) {
                                                    e = e;
                                                    sQLitePreparedStatement = r7;
                                                    z = true;
                                                    sQLiteCursor = queryFinalized2;
                                                    try {
                                                        xl7Var2.p(e, z);
                                                        sQLiteDatabase2 = xl7Var2.b;
                                                        if (sQLiteDatabase2 != null) {
                                                        }
                                                        if (sQLiteCursor != null) {
                                                        }
                                                        if (sQLitePreparedStatement != null) {
                                                        }
                                                        nm.h3(new sk7((Object) taVar, i, (byte) 0));
                                                        return;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        sQLiteDatabase = xl7Var2.b;
                                                        if (sQLiteDatabase != null) {
                                                            sQLiteDatabase.commitTransaction();
                                                        }
                                                        if (sQLiteCursor != null) {
                                                            sQLiteCursor.dispose();
                                                        }
                                                        if (sQLitePreparedStatement != null) {
                                                            sQLitePreparedStatement.dispose();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    sQLitePreparedStatement = r7;
                                                    sQLiteCursor = queryFinalized2;
                                                    sQLiteDatabase = xl7Var2.b;
                                                    if (sQLiteDatabase != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                            if (tL_message.videoSpeechLanguage != null) {
                                                tL_message.videoSpeechLanguage = r7;
                                                if (!z2) {
                                                    int i12 = i10;
                                                    long intValue = queryFinalized2.intValue(i10);
                                                    i7 = i12;
                                                    long longValue = queryFinalized2.longValue(1);
                                                    long[] jArr = new long[2];
                                                    jArr[i7] = intValue;
                                                    jArr[1] = longValue;
                                                    arrayList.add(jArr);
                                                    arrayList2.add(tL_message);
                                                    r7 = 0;
                                                    i9 = 2;
                                                    i10 = i7;
                                                }
                                            }
                                            ?? r20 = i10;
                                            i3++;
                                            tL_message.voiceTranscription = null;
                                            tL_message.voiceTranscriptionWords = null;
                                            tL_message.voiceTranscriptionLocal = r20;
                                            tL_message.voiceTranscriptionOpen = r20;
                                            tL_message.voiceTranscriptionFinal = r20;
                                            tL_message.voiceTranscriptionId = 0L;
                                            long intValue2 = queryFinalized2.intValue(r20 == true ? 1 : 0);
                                            long longValue2 = queryFinalized2.longValue(1);
                                            long[] jArr2 = new long[2];
                                            jArr2[r20 == true ? 1 : 0] = intValue2;
                                            jArr2[1] = longValue2;
                                            arrayList.add(jArr2);
                                            arrayList2.add(tL_message);
                                            r7 = 0;
                                            i9 = 2;
                                            i10 = 0;
                                        }
                                        i7 = i10;
                                        r7 = 0;
                                        i9 = 2;
                                        i10 = i7;
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor = queryFinalized2;
                                        z = true;
                                        sQLitePreparedStatement = null;
                                        xl7Var2.p(e, z);
                                        sQLiteDatabase2 = xl7Var2.b;
                                        if (sQLiteDatabase2 != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        nm.h3(new sk7((Object) taVar, i, (byte) 0));
                                        return;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        sQLiteCursor = queryFinalized2;
                                        sQLitePreparedStatement = null;
                                        sQLiteDatabase = xl7Var2.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                queryFinalized2.dispose();
                                SQLitePreparedStatement executeFast = xl7Var2.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                int i13 = 0;
                                while (i13 < arrayList.size()) {
                                    try {
                                        try {
                                            executeFast.requery();
                                            c = v97.c((TLRPC.Message) arrayList2.get(i13));
                                            if (c != null) {
                                                try {
                                                    executeFast.bindByteBuffer(1, c);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    sQLitePreparedStatement = executeFast;
                                                    z = true;
                                                    sQLiteCursor = null;
                                                    xl7Var2.p(e, z);
                                                    sQLiteDatabase2 = xl7Var2.b;
                                                    if (sQLiteDatabase2 != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    nm.h3(new sk7((Object) taVar, i, (byte) 0));
                                                    return;
                                                }
                                            } else {
                                                executeFast.bindNull(1);
                                            }
                                            strArr2 = strArr3;
                                            i5 = i11;
                                            executeFast.bindInteger(2, (int) ((long[]) arrayList.get(i13))[0]);
                                            i6 = i;
                                        } catch (Exception e4) {
                                            e = e4;
                                            sQLitePreparedStatement = executeFast;
                                        }
                                        try {
                                            executeFast.bindLong(3, ((long[]) arrayList.get(i13))[1]);
                                            executeFast.step();
                                            if (c != null) {
                                                c.reuse();
                                            }
                                            i13++;
                                            strArr3 = strArr2;
                                            i11 = i5;
                                            i = i6;
                                        } catch (Exception e5) {
                                            e = e5;
                                            sQLitePreparedStatement = executeFast;
                                            i = i6;
                                            z = true;
                                            sQLiteCursor = null;
                                            xl7Var2.p(e, z);
                                            sQLiteDatabase2 = xl7Var2.b;
                                            if (sQLiteDatabase2 != null) {
                                            }
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            nm.h3(new sk7((Object) taVar, i, (byte) 0));
                                            return;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        sQLiteDatabase = xl7Var2.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                strArr = strArr3;
                                i4 = i11;
                                i2 = i;
                                executeFast.dispose();
                            } catch (Exception e6) {
                                e = e6;
                                z = true;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = null;
                                xl7Var2.p(e, z);
                                sQLiteDatabase2 = xl7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                nm.h3(new sk7((Object) taVar, i, (byte) 0));
                                return;
                            }
                            try {
                                i = str.equals("messages_v2") ? i3 : i2;
                                i11 = i4 + 1;
                                r7 = 0;
                                i9 = 2;
                                i10 = 0;
                                strArr3 = strArr;
                            } catch (Exception e7) {
                                e = e7;
                                i = i2;
                                z = true;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = null;
                                xl7Var2.p(e, z);
                                sQLiteDatabase2 = xl7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                nm.h3(new sk7((Object) taVar, i, (byte) 0));
                                return;
                            }
                        }
                        i2 = i;
                        xl7Var2.b.executeFast("DELETE FROM video_captions").stepThis().dispose();
                        SQLiteDatabase sQLiteDatabase4 = xl7Var2.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                        i = i2;
                    } catch (Exception e8) {
                        e = e8;
                        z = true;
                        i = 0;
                    }
                    nm.h3(new sk7((Object) taVar, i, (byte) 0));
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteCursor = null;
                }
            case 3:
                xl7 xl7Var3 = (xl7) this.b;
                lwb lwbVar = (lwb) this.c;
                try {
                    try {
                        queryFinalized = xl7Var3.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + lwbVar.chat_id, new Object[0]);
                    } catch (Exception e9) {
                        e = e9;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
                try {
                    if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        qvbVar = 0;
                    } else {
                        vub TLdeserialize = vub.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                        TLdeserialize.online_count = queryFinalized.intValue(2);
                        TLdeserialize.inviterId = queryFinalized.longValue(3);
                        qvbVar = TLdeserialize;
                    }
                    queryFinalized.dispose();
                    if (qvbVar instanceof qvb) {
                        qvbVar.participants = lwbVar;
                        nm.h3(new qk7(xl7Var3, qvbVar, b));
                        SQLitePreparedStatement executeFast2 = xl7Var3.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(qvbVar.getObjectSize());
                        qvbVar.serializeToStream(nativeByteBuffer);
                        executeFast2.bindLong(1, qvbVar.id);
                        executeFast2.bindByteBuffer(2, nativeByteBuffer);
                        executeFast2.bindInteger(3, qvbVar.pinned_msg_id);
                        executeFast2.bindInteger(4, qvbVar.online_count);
                        executeFast2.bindLong(5, qvbVar.inviterId);
                        executeFast2.bindInteger(6, qvbVar.invitesCount);
                        executeFast2.bindInteger(7, qvbVar.participants_count);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    e = e10;
                    sQLiteCursor2 = queryFinalized;
                    xl7Var3.p(e, true);
                    if (sQLiteCursor2 != null) {
                        sQLiteCursor2.dispose();
                        return;
                    }
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor2 = queryFinalized;
                    if (sQLiteCursor2 != null) {
                        sQLiteCursor2.dispose();
                    }
                    throw th;
                }
            case 4:
                ((xl7) this.b).getMessagesController().f4((jzc) this.c, false);
                return;
            case 5:
                ((wze) this.b).a((ArrayList) this.c);
                return;
            case 6:
                vne vneVar = (vne) this.b;
                zk7 zk7Var = (zk7) this.c;
                wne.a(vneVar);
                zk7Var.run();
                return;
            case 7:
                ((xl7) this.b).E((ni7) this.c);
                return;
            case 8:
                xl7 xl7Var4 = (xl7) this.b;
                List<uwb> list = (List) this.c;
                try {
                    try {
                        sQLitePreparedStatement3 = xl7Var4.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
                        for (uwb uwbVar : list) {
                            if (uwbVar instanceof wwb) {
                                wwb wwbVar = (wwb) uwbVar;
                                sQLitePreparedStatement3.requery();
                                sQLitePreparedStatement3.bindString(1, wwbVar.gift.slug);
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(wwbVar.getObjectSize());
                                wwbVar.serializeToStream(nativeByteBuffer2);
                                sQLitePreparedStatement3.bindByteBuffer(2, nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                sQLitePreparedStatement3.step();
                            }
                        }
                        sQLitePreparedStatement3.dispose();
                        return;
                    } catch (Throwable th8) {
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                        }
                        throw th8;
                    }
                } catch (SQLiteException e11) {
                    xl7Var4.p(e11, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                    sQLitePreparedStatement3.dispose();
                    return;
                } catch (Exception e12) {
                    tg4.g(e12, true);
                    if (sQLitePreparedStatement3 != null) {
                        sQLitePreparedStatement3.dispose();
                        return;
                    }
                    return;
                }
            case 9:
                ((zu1) this.b).a(((int[]) this.c)[0]);
                return;
            case 10:
                ((a81) this.b).a((sl7) this.c);
                return;
            case 11:
                xl7 xl7Var5 = (xl7) this.b;
                String str2 = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = xl7Var5.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        sQLitePreparedStatement2.bindString(1, str2);
                        sQLitePreparedStatement2.step();
                    } catch (Exception e13) {
                        xl7Var5.p(e13, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Throwable th9) {
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                    }
                    throw th9;
                }
            case 12:
                xl7 xl7Var6 = (xl7) this.b;
                wx7 wx7Var = (wx7) this.c;
                long j2 = wx7Var.a;
                try {
                    xl7Var6.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j2).stepThis().dispose();
                    SQLitePreparedStatement executeFast3 = xl7Var6.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : wx7Var.c.entrySet()) {
                        int intValue3 = ((Integer) entry.getKey()).intValue();
                        long longValue3 = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue4 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast3.requery();
                        executeFast3.bindLong(1, j2);
                        executeFast3.bindInteger(2, intValue3);
                        executeFast3.bindLong(3, longValue3);
                        String str3 = wx7Var.b;
                        if (str3 == null) {
                            str3 = "";
                            wx7Var.b = "";
                        }
                        executeFast3.bindString(4, str3);
                        executeFast3.bindInteger(5, wx7Var.d ? 1 : 0);
                        executeFast3.bindLong(6, longValue4);
                        executeFast3.step();
                    }
                    executeFast3.dispose();
                    return;
                } catch (Exception e14) {
                    xl7Var6.p(e14, true);
                    return;
                }
            case 13:
                xl7 xl7Var7 = (xl7) this.b;
                HashMap hashMap = (HashMap) this.c;
                for (wl7 wl7Var : hashMap.keySet()) {
                    Integer num = (Integer) hashMap.get(wl7Var);
                    num.getClass();
                    try {
                        SQLiteDatabase sQLiteDatabase5 = xl7Var7.b;
                        Locale locale = Locale.US;
                        long j3 = wl7Var.a;
                        long j4 = wl7Var.b;
                        sQLiteDatabase5.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j3 + " AND topic_id = " + j4 + "), " + num + ") WHERE did = " + j3 + " AND topic_id = " + j4).stepThis().dispose();
                    } catch (SQLiteException e15) {
                        xl7Var7.p(e15, true);
                    }
                }
                return;
            case 14:
                ((xp7) this.b).d.d((laf) this.c);
                return;
            case 15:
                ux2 ux2Var = (ux2) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new gl(ux2Var, (byte) 10), intentFilter);
                return;
            case 16:
                gl glVar = (gl) this.b;
                Context context2 = (Context) this.c;
                ux2 ux2Var2 = (ux2) glVar.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            if (type != 9) {
                                                i8 = 8;
                                            }
                                        }
                                        i8 = 5;
                                    }
                                }
                                i8 = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i8 = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    i8 = 4;
                                    break;
                                case 13:
                                    i8 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i8 = 6;
                                    break;
                                case 18:
                                    i8 = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i8 = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i8 = 1;
                        }
                    } catch (SecurityException unused3) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i8 != 5) {
                        ux2Var2.i(i8);
                        return;
                    } else {
                        vz.i(context2, ux2Var2);
                        return;
                    }
                }
                i8 = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                ux2Var2.i(i8);
                return;
            case 17:
                ((aa5) this.b).a((qzc) this.c);
                return;
            case 18:
                ls7 ls7Var = (ls7) this.b;
                String str4 = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str4));
                intent.putExtra("sms_body", ki6.a0(null, null, 2131748758, "https://telegram.org/dl"));
                ls7Var.getContext().startActivity(intent);
                return;
            case 19:
                ls7 ls7Var2 = (ls7) this.b;
                qzc qzcVar = (qzc) this.c;
                ls7Var2.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(qzcVar.id));
                    return;
                }
                return;
            case 20:
                st7 st7Var = (st7) this.b;
                ym5 ym5Var = (ym5) this.c;
                st7Var.getClass();
                nm.F2(ym5Var);
                if (st7Var.F0 == ym5Var) {
                    st7Var.F0 = null;
                    return;
                }
                return;
            case 21:
                ((st7) this.b).m1((TLObject) this.c);
                return;
            case 22:
                a();
                return;
            case 23:
                b();
                return;
            case 24:
                c();
                return;
            case 25:
                d();
                return;
            case 26:
                e();
                return;
            case 27:
                g();
                return;
            case 28:
                f();
                return;
            default:
                ((bw0) this.b).a((String) this.c);
                return;
        }
    }
}
