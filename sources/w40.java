// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class w40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ w40(Object obj, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0188, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        lp3 lp3Var;
        int i;
        rq4 rq4Var;
        long j;
        long j2;
        int i2;
        long[] jArr;
        String str;
        long j3;
        long j4;
        w40 w40Var = this;
        vhb vhbVar = (vhb) w40Var.d;
        long j5 = w40Var.b;
        rq4 rq4Var2 = (rq4) w40Var.e;
        long[] jArr2 = vhb.K;
        int i3 = 1;
        try {
            int i4 = 0;
            long[] jArr3 = {j5};
            boolean[] zArr = new boolean[1];
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            lp3 lp3Var2 = null;
            lp3 lp3Var3 = null;
            while (true) {
                long j6 = w40Var.c;
                i = i4;
                if (i5 >= 2) {
                    rq4Var = rq4Var2;
                    j = j5;
                    j2 = j6;
                    i2 = i3;
                    jArr = jArr2;
                    str = "Dictation: captions: ";
                    break;
                }
                try {
                    long j7 = jArr2[i5];
                    int i8 = (j6 <= j5 || j6 > (j5 + j7) + 500) ? i : i3;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    j2 = j6;
                    i2 = i3;
                    str = "Dictation: captions: ";
                    float[] c = vhb.c(rq4Var2, j5, i8 != 0 ? j6 : j5 + j7, jArr3, vhbVar, null);
                    rq4Var = rq4Var2;
                    j = j5;
                    float f = 0.0f;
                    for (int i9 = i; c != null && i9 < c.length; i9 += 7) {
                        f = Math.max(f, Math.abs(c[i9]));
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(c == null ? "no audio" : (c.length / 16) + " ms of audio (peak " + Math.round(f * 100.0f) + "%)");
                    sb.append(" from ");
                    sb.append(j);
                    sb.append(" ms, decoded in ");
                    jArr = jArr2;
                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                    sb.append(" ms");
                    cg4.b(sb.toString());
                    if (c == null || vhbVar.h) {
                        break;
                    }
                    lp3 t = DictationAsr.t(c, null, zArr);
                    if (t != null) {
                        try {
                            if (!zArr[i]) {
                                if (lp3Var2 == null) {
                                    lp3Var2 = t;
                                }
                                i6++;
                                lp3Var3 = null;
                                if (lp3Var3 == null || i8 != 0 || c.length / 16 < j7 - 2000) {
                                    break;
                                    break;
                                }
                                i7 = j7 != jArr[i2] ? i2 : i;
                                i5++;
                                rq4Var2 = rq4Var;
                                j5 = j;
                                w40Var = this;
                                jArr2 = jArr;
                                i4 = i;
                                i3 = i2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            lp3Var = t;
                            cg4.e("Dictation: captions: can't hear the video", th);
                            bm.f3(new ghb(vhbVar, lp3Var, (byte) 1));
                        }
                    }
                    lp3Var3 = t;
                    if (lp3Var3 == null) {
                        break;
                    }
                    if (j7 != jArr[i2]) {
                    }
                    i5++;
                    rq4Var2 = rq4Var;
                    j5 = j;
                    w40Var = this;
                    jArr2 = jArr;
                    i4 = i;
                    i3 = i2;
                } catch (Throwable th2) {
                    th = th2;
                    lp3Var = lp3Var3;
                }
            }
            long j8 = jArr[i2] + j;
            int i10 = i6;
            while (i7 != 0 && lp3Var3 == null && i10 < 3) {
                if (vhbVar.h) {
                    break;
                }
                long j9 = j2;
                long h = vhbVar.h(j8, j9);
                if (h < 0) {
                    break;
                }
                if (j9 > j) {
                    j3 = h;
                    j4 = Math.min(j9, j3 + 30000);
                } else {
                    j3 = h;
                    j4 = j3 + 30000;
                }
                long[] jArr4 = new long[i2];
                jArr4[i] = j3;
                j2 = j9;
                long j10 = j4;
                long j11 = j;
                rq4 rq4Var3 = rq4Var;
                float[] c2 = vhb.c(rq4Var3, j3, j10, jArr4, vhbVar, vhbVar.o);
                if (c2 == null || vhbVar.h) {
                    break;
                }
                lp3 t2 = DictationAsr.t(c2, null, zArr);
                if (t2 != null) {
                    try {
                        if (!zArr[i]) {
                            if (lp3Var2 == null) {
                                lp3Var2 = t2;
                            }
                            i10++;
                            lp3Var3 = null;
                            rq4Var = rq4Var3;
                            i2 = 1;
                            j = j11;
                            j8 = j10;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        lp3Var = t2;
                        cg4.e("Dictation: captions: can't hear the video", th);
                        bm.f3(new ghb(vhbVar, lp3Var, (byte) 1));
                    }
                }
                lp3Var3 = t2;
                rq4Var = rq4Var3;
                i2 = 1;
                j = j11;
                j8 = j10;
            }
            lp3Var = lp3Var3;
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(lp3Var != null ? "can be made, " + lp3Var : "can't be made (no speech in a language with a model)");
                cg4.b(sb2.toString());
            } catch (Throwable th4) {
                th = th4;
                cg4.e("Dictation: captions: can't hear the video", th);
                bm.f3(new ghb(vhbVar, lp3Var, (byte) 1));
            }
        } catch (Throwable th5) {
            th = th5;
            lp3Var = null;
        }
        bm.f3(new ghb(vhbVar, lp3Var, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0637  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r1v62, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r5v37, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r6v40, types: [org.telegram.tgnet.TLRPC$TL_messageService] */
    /* JADX WARN: Type inference failed for: r6v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v43, types: [org.telegram.tgnet.TLRPC$Message] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        TLRPC.InputReplyTo inputReplyTo;
        String sb;
        SQLiteCursor sQLiteCursor;
        boolean z4;
        int i;
        SQLiteCursor queryFinalized;
        boolean z5;
        int i2;
        int i3;
        TLRPC.EncryptedChat encryptedChat;
        int i4;
        ?? c;
        byte b = 1;
        ?? r12 = 0;
        switch (this.a) {
            case 0:
                vj2 vj2Var = (vj2) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                x40 x40Var = (x40) vj2Var.c;
                String str2 = pmc.a;
                zc3 zc3Var = ((m94) x40Var).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1008, new yw2(U, str, j3, j2));
                return;
            case 1:
                ((se2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                om3 om3Var = (om3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                bac bacVar = (bac) this.e;
                if (om3Var.E2 == null) {
                    om3Var.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(zl7.a(j4, j5));
                om3Var.E2.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, bacVar);
                if (om3Var.k2) {
                    om3Var.E2 = null;
                    return;
                }
                return;
            case 3:
                oh4 oh4Var = (oh4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = oh4Var.R;
                if (f != null && oh4Var.G != 0 && j6 == 0) {
                    if (f.floatValue() > 0.75f) {
                        z = true;
                        z = true;
                        if (!zArr[0]) {
                            zArr[0] = true;
                            z2 = true;
                            if (f.floatValue() > 0.95f || zArr[z ? 1 : 0]) {
                                z3 = z2;
                            } else {
                                zArr[z ? 1 : 0] = z;
                                z3 = z ? 1 : 0;
                            }
                            if (z3) {
                                oh4Var.G = (long) (j7 / f.floatValue());
                            }
                        }
                    } else {
                        z = true;
                    }
                    z2 = false;
                    if (f.floatValue() > 0.95f) {
                    }
                    z3 = z2;
                    if (z3) {
                    }
                }
                if (oh4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    oh4Var.G = 0L;
                    oh4Var.t = j6;
                    oh4Var.a();
                    if (!oh4Var.P && oh4Var.J) {
                        oh4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                oh4Var.O = j6;
                if (oh4Var.K < oh4Var.e) {
                    oh4Var.d();
                    return;
                }
                return;
            case 4:
                ((GroupCallMessagesController) this.d).lambda$processUpdate$3(this.b, this.c, (byte[]) this.e);
                return;
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) this.d;
                long j8 = this.b;
                long j9 = this.c;
                gw1 gw1Var = (gw1) this.e;
                String str3 = LaunchActivity.D1;
                TLRPC.TL_forumTopic f2 = mj7.s1(launchActivity.P).j4.f(j8, j9);
                StringBuilder o = dt8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(f2);
                cg4.b(o.toString());
                if (launchActivity.p0 != null) {
                    ps4.a(gw1Var, zl7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.N()).R(gw1Var);
                    return;
                }
                return;
            case 6:
                ((ig6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                qy6 qy6Var = (qy6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                uo6 uo6Var = qy6Var.v1;
                uo6 uo6Var2 = (uo6) qy6Var.u1.f(j10);
                TLRPC.DraftMessage draftMessage = uo6Var2 != null ? (TLRPC.DraftMessage) uo6Var2.f(j11) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                uo6 uo6Var3 = (uo6) uo6Var.f(j10);
                uo6 uo6Var4 = uo6Var3;
                if (uo6Var3 == null) {
                    uo6 uo6Var5 = new uo6();
                    uo6Var.k(j10, uo6Var5);
                    uo6Var4 = uo6Var5;
                }
                uo6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = qy6Var.w1.edit();
                if (j11 == 0) {
                    sb = e37.n(j10, "r_");
                } else {
                    StringBuilder o2 = dt8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                qy6Var.getNotificationCenter().k(88, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((qy6) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((am7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLRPC.TL_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((am7) this.d).getMessagesController().s3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                am7 am7Var = (am7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                ko1 ko1Var = (ko1) this.e;
                try {
                    SQLiteDatabase sQLiteDatabase = am7Var.b;
                    if (j12 != 0) {
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT MIN(+mid) FROM messages_topics WHERE uid = " + j13 + " AND topic_id = " + j12 + " AND mention = 1 AND read_state IN(0, 1)", new Object[0]);
                        i = 0;
                    } else {
                        Locale locale2 = Locale.US;
                        i = 0;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT MIN(+mid) FROM messages_v2 WHERE uid = " + j13 + " AND mention = 1 AND read_state IN(0, 1)", new Object[0]);
                    }
                    sQLiteCursor = queryFinalized;
                    try {
                        try {
                            int intValue = sQLiteCursor.next() ? sQLiteCursor.intValue(i) : 0;
                            sQLiteCursor.dispose();
                            bm.f3(new ki7((Object) ko1Var, intValue, (byte) 2));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            am7Var.p(e, z4);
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
                    z4 = true;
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
            case 12:
                ey7 ey7Var = (ey7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = qx7.p(j14, j15, true);
                int i5 = ey7Var.a;
                mj7 s1 = mj7.s1(i5);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                am7 a0 = am7.a0(i5);
                qx7 n = qx7.n(i5);
                int g = e37.g("notify2_", p, ey7Var.b(), -1);
                int g2 = e37.g("notifyuntil_", p, ey7Var.b(), 0);
                SharedPreferences.Editor edit2 = ey7Var.b().edit();
                if ((peerNotifySettings.flags & 2) != 0) {
                    edit2.putBoolean(o40.j("silent_", p), peerNotifySettings.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((peerNotifySettings.flags & 64) != 0) {
                    edit2.putBoolean(o40.j("stories_", p), !peerNotifySettings.stories_muted);
                } else {
                    edit2.remove("stories_" + p);
                }
                TLRPC.Dialog dialog = j15 == 0 ? (TLRPC.Dialog) s1.T.f(j14) : null;
                if (dialog != null) {
                    dialog.notify_settings = peerNotifySettings;
                }
                if ((peerNotifySettings.flags & 4) == 0) {
                    if (g != -1) {
                        if (dialog != null) {
                            dialog.notify_settings.mute_until = 0;
                        }
                        edit2.remove("notify2_" + p);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j15 == 0) {
                        a0.J1(j14, 0L);
                    }
                } else if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                        if (g != 2) {
                            edit2.putInt("notify2_" + p, 2);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        i3 = 0;
                    } else {
                        if (g == 3 && g2 == peerNotifySettings.mute_until) {
                            z5 = false;
                        } else {
                            edit2.putInt("notify2_" + p, 3);
                            edit2.putInt("notifyuntil_" + p, peerNotifySettings.mute_until);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = 0;
                            }
                            z5 = true;
                        }
                        i3 = peerNotifySettings.mute_until;
                    }
                    if (j15 == 0) {
                        a0.J1(j14, (i3 << 32) | 1);
                        n.N(j14);
                    }
                } else {
                    if (g == 0 || g == 1) {
                        z5 = false;
                    } else {
                        if (dialog != null) {
                            i2 = 0;
                            dialog.notify_settings.mute_until = 0;
                        } else {
                            i2 = 0;
                        }
                        edit2.putInt("notify2_" + p, i2);
                        z5 = true;
                    }
                    if (j15 == 0) {
                        a0.J1(j14, 0L);
                    }
                }
                ey7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z5) {
                    bm.f3(new da7(ey7Var, (byte) 24));
                    return;
                }
                return;
            case 13:
                gy9 gy9Var = (gy9) this.d;
                cy9 cy9Var = (cy9) this.e;
                long j16 = this.b;
                long j17 = this.c;
                synchronized (gy9Var.g) {
                    if (cy9Var.d || cy9Var.e) {
                        return;
                    }
                    ((nub) gy9Var.e).a(cy9Var.a, cy9Var.b, j16, j17);
                    return;
                }
            case 14:
                t6a t6aVar = (t6a) this.d;
                long j18 = this.b;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.e;
                long j19 = this.c;
                try {
                    if (encryptedChat2.admin_id == t6aVar.getUserConfig().e() && (j18 & 1) == 0) {
                        j18++;
                    }
                    if (j18 <= j19) {
                        int i6 = (int) j18;
                        int i7 = (int) j19;
                        SQLiteDatabase sQLiteDatabase2 = t6aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat2.id + " AND ((seq_out_start >= " + i6 + " AND " + i6 + " <= seq_out_end) OR (seq_out_start >= " + i7 + " AND " + i7 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = si3.E(encryptedChat2.id);
                        SparseArray sparseArray = new SparseArray();
                        ArrayList arrayList2 = new ArrayList();
                        while (j18 <= j19) {
                            sparseArray.put((int) j18, null);
                            j18 += 2;
                        }
                        SQLiteDatabase sQLiteDatabase3 = t6aVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        ?? queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i6 + " AND s.seq_out <= " + i7 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(3);
                            int intValue4 = queryFinalized3.intValue(5);
                            TLRPC.EncryptedChat encryptedChat3 = encryptedChat2;
                            ?? byteBufferValue = queryFinalized3.byteBufferValue(r12);
                            if (byteBufferValue != 0) {
                                c = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r12), r12);
                                c.readAttachPath(byteBufferValue, t6aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                c.random_id = longValue;
                                c.dialog_id = E;
                                c.seq_in = intValue2;
                                c.seq_out = intValue3;
                                c.ttl = queryFinalized3.intValue(4);
                                i4 = intValue3;
                                t6aVar = t6aVar;
                            } else {
                                i4 = intValue3;
                                c = t6aVar.c(intValue4, i4, intValue2, longValue, encryptedChat3);
                            }
                            arrayList2.add(c);
                            sparseArray.remove(i4);
                            encryptedChat2 = encryptedChat3;
                            r12 = 0;
                        }
                        TLRPC.EncryptedChat encryptedChat4 = encryptedChat2;
                        queryFinalized3.dispose();
                        if (sparseArray.size() != 0) {
                            int i8 = 0;
                            while (i8 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i8);
                                arrayList2.add(t6aVar.c(t6aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat4));
                                i8++;
                                encryptedChat4 = encryptedChat4;
                            }
                            encryptedChat = encryptedChat4;
                            t6aVar.getUserConfig().u(false);
                        } else {
                            encryptedChat = encryptedChat4;
                        }
                        Collections.sort(arrayList2, new os7((byte) 24));
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(encryptedChat);
                        bm.f3(new r6a(t6aVar, arrayList2, (byte) 0));
                        rga sendMessagesHelper = t6aVar.getSendMessagesHelper();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        sendMessagesHelper.getClass();
                        bm.f3(new ag7((Object) sendMessagesHelper, (Object) arrayList4, (Object) arrayList5, (Object) arrayList3, (Object) arrayList2, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = t6aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i6 + ", " + i7 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            case 15:
                t4b t4bVar = (t4b) this.d;
                z8b z8bVar = new z8b(t4bVar.getContext(), t4bVar.H0, this.b, 11, null, new ca9((Object) t4bVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                z8bVar.setOnDismissListener(new j2b(t4bVar, b));
                z8bVar.show();
                return;
            case 16:
                a();
                return;
            default:
                sgc sgcVar = (sgc) this.d;
                String str4 = (String) this.e;
                long j20 = this.b;
                long j21 = this.c;
                hqc hqcVar = (hqc) sgcVar.c;
                String str5 = pmc.a;
                zc3 zc3Var2 = ((m94) hqcVar).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1016, new vc3(U2, str4, j21, j20));
                return;
        }
    }

    public /* synthetic */ w40(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ w40(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
