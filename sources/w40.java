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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        xhb xhbVar = (xhb) w40Var.d;
        long j5 = w40Var.b;
        rq4 rq4Var2 = (rq4) w40Var.e;
        long[] jArr2 = xhb.K;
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
                    float[] c = xhb.c(rq4Var2, j5, i8 != 0 ? j6 : j5 + j7, jArr3, xhbVar, null);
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
                    if (c == null || xhbVar.h) {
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
                            bm.f3(new ihb(xhbVar, lp3Var, (byte) 1));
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
                if (xhbVar.h) {
                    break;
                }
                long j9 = j2;
                long h = xhbVar.h(j8, j9);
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
                float[] c2 = xhb.c(rq4Var3, j3, j10, jArr4, xhbVar, xhbVar.o);
                if (c2 == null || xhbVar.h) {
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
                        bm.f3(new ihb(xhbVar, lp3Var, (byte) 1));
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
                bm.f3(new ihb(xhbVar, lp3Var, (byte) 1));
            }
        } catch (Throwable th5) {
            th = th5;
            lp3Var = null;
        }
        bm.f3(new ihb(xhbVar, lp3Var, (byte) 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0646  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r1v62, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r4v20, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v56, types: [org.telegram.tgnet.TLRPC$TL_messageService] */
    /* JADX WARN: Type inference failed for: r5v57, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v59, types: [org.telegram.tgnet.TLRPC$Message] */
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
        boolean z6;
        int i2;
        int i3;
        TLRPC.EncryptedChat encryptedChat;
        long j2;
        TLRPC.EncryptedChat encryptedChat2;
        int i4;
        ?? c;
        byte b = 1;
        ?? r11 = 0;
        switch (this.a) {
            case 0:
                vj2 vj2Var = (vj2) this.d;
                String str = (String) this.e;
                long j3 = this.b;
                long j4 = this.c;
                x40 x40Var = (x40) vj2Var.c;
                String str2 = smc.a;
                zc3 zc3Var = ((m94) x40Var).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1008, new yw2(U, str, j4, j3));
                return;
            case 1:
                ((se2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                om3 om3Var = (om3) this.d;
                long j5 = this.b;
                long j6 = this.c;
                dac dacVar = (dac) this.e;
                if (om3Var.E2 == null) {
                    om3Var.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(bm7.a(j5, j6));
                om3Var.E2.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, dacVar);
                if (om3Var.k2) {
                    om3Var.E2 = null;
                    return;
                }
                return;
            case 3:
                oh4 oh4Var = (oh4) this.d;
                Float f = (Float) this.e;
                long j7 = this.b;
                long j8 = this.c;
                boolean[] zArr = oh4Var.R;
                if (f != null && oh4Var.G != 0 && j7 == 0) {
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
                                oh4Var.G = (long) (j8 / f.floatValue());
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
                if (oh4Var.G == 0 || j7 == 0) {
                    j = 0;
                } else {
                    oh4Var.G = 0L;
                    oh4Var.t = j7;
                    oh4Var.a();
                    if (!oh4Var.P && oh4Var.J) {
                        oh4Var.f();
                    }
                    j = 0;
                }
                if (j7 <= j) {
                    j7 = j8;
                }
                oh4Var.O = j7;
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
                long j9 = this.b;
                long j10 = this.c;
                gw1 gw1Var = (gw1) this.e;
                String str3 = LaunchActivity.D1;
                TLRPC.TL_forumTopic f2 = oj7.s1(launchActivity.P).j4.f(j9, j10);
                StringBuilder o = ft8.o(j9, "LaunchActivity openForum after load ", " ");
                o.append(j10);
                o.append(" TL_forumTopic ");
                o.append(f2);
                cg4.b(o.toString());
                if (launchActivity.p0 != null) {
                    ps4.a(gw1Var, bm7.a(-j9, j10));
                    ((ActionBarLayout) launchActivity.N()).R(gw1Var);
                    return;
                }
                return;
            case 6:
                ((kg6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                sy6 sy6Var = (sy6) this.d;
                long j11 = this.b;
                long j12 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                wo6 wo6Var = sy6Var.v1;
                wo6 wo6Var2 = (wo6) sy6Var.u1.f(j11);
                TLRPC.DraftMessage draftMessage = wo6Var2 != null ? (TLRPC.DraftMessage) wo6Var2.f(j12) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                wo6 wo6Var3 = (wo6) wo6Var.f(j11);
                wo6 wo6Var4 = wo6Var3;
                if (wo6Var3 == null) {
                    wo6 wo6Var5 = new wo6();
                    wo6Var.k(j11, wo6Var5);
                    wo6Var4 = wo6Var5;
                }
                wo6Var4.k(j12, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = sy6Var.w1.edit();
                if (j12 == 0) {
                    sb = g37.n(j11, "r_");
                } else {
                    StringBuilder o2 = ft8.o(j11, "rt_", "_");
                    o2.append(j12);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                sy6Var.getNotificationCenter().k(88, Long.valueOf(j11));
                serializedData.cleanup();
                return;
            case 8:
                ((sy6) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((cm7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLRPC.TL_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((cm7) this.d).getMessagesController().s3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                cm7 cm7Var = (cm7) this.d;
                long j13 = this.b;
                long j14 = this.c;
                ko1 ko1Var = (ko1) this.e;
                try {
                    SQLiteDatabase sQLiteDatabase = cm7Var.b;
                    if (j13 != 0) {
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT MIN(+mid) FROM messages_topics WHERE uid = " + j14 + " AND topic_id = " + j13 + " AND mention = 1 AND read_state IN(0, 1)", new Object[0]);
                        i = 0;
                    } else {
                        Locale locale2 = Locale.US;
                        i = 0;
                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT MIN(+mid) FROM messages_v2 WHERE uid = " + j14 + " AND mention = 1 AND read_state IN(0, 1)", new Object[0]);
                    }
                    sQLiteCursor = queryFinalized;
                    try {
                        try {
                            int intValue = sQLiteCursor.next() ? sQLiteCursor.intValue(i) : 0;
                            sQLiteCursor.dispose();
                            bm.f3(new mi7((Object) ko1Var, intValue, (byte) 2));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            cm7Var.p(e, z4);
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
                gy7 gy7Var = (gy7) this.d;
                long j15 = this.b;
                long j16 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = sx7.p(j15, j16, true);
                int i5 = gy7Var.a;
                oj7 s1 = oj7.s1(i5);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                cm7 a0 = cm7.a0(i5);
                sx7 n = sx7.n(i5);
                int g = g37.g("notify2_", p, gy7Var.b(), -1);
                int g2 = g37.g("notifyuntil_", p, gy7Var.b(), 0);
                SharedPreferences.Editor edit2 = gy7Var.b().edit();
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
                TLRPC.Dialog dialog = j16 == 0 ? (TLRPC.Dialog) s1.T.f(j15) : null;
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
                    if (j16 == 0) {
                        a0.J1(j15, 0L);
                    }
                } else {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                        if (peerNotifySettings.mute_until <= connectionsManager.getCurrentTime() + 31536000) {
                            if (g == 3 && g2 == peerNotifySettings.mute_until) {
                                z6 = false;
                            } else {
                                edit2.putInt("notify2_" + p, 3);
                                edit2.putInt("notifyuntil_" + p, peerNotifySettings.mute_until);
                                if (dialog != null) {
                                    dialog.notify_settings.mute_until = 0;
                                }
                                z6 = true;
                            }
                            i3 = peerNotifySettings.mute_until;
                        } else if (g != 2) {
                            edit2.putInt("notify2_" + p, 2);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            i3 = 0;
                            z6 = true;
                        } else {
                            i3 = 0;
                            z6 = false;
                        }
                        if (j16 == 0) {
                            a0.J1(j15, (i3 << 32) | 1);
                            n.N(j15);
                        }
                        gy7Var.a(peerNotifySettings.android_sound, edit2, j15, j16, 0);
                        edit2.apply();
                        if (z6) {
                            return;
                        }
                        bm.f3(new da7(gy7Var, (byte) 25));
                        return;
                    }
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
                    if (j16 == 0) {
                        a0.J1(j15, 0L);
                    }
                }
                z6 = z5;
                gy7Var.a(peerNotifySettings.android_sound, edit2, j15, j16, 0);
                edit2.apply();
                if (z6) {
                }
                break;
            case 13:
                iy9 iy9Var = (iy9) this.d;
                ey9 ey9Var = (ey9) this.e;
                long j17 = this.b;
                long j18 = this.c;
                synchronized (iy9Var.g) {
                    if (ey9Var.d || ey9Var.e) {
                        return;
                    }
                    ((pub) iy9Var.e).a(ey9Var.a, ey9Var.b, j17, j18);
                    return;
                }
            case 14:
                v6a v6aVar = (v6a) this.d;
                long j19 = this.b;
                TLRPC.EncryptedChat encryptedChat3 = (TLRPC.EncryptedChat) this.e;
                long j20 = this.c;
                try {
                    if (encryptedChat3.admin_id == v6aVar.getUserConfig().e() && (j19 & 1) == 0) {
                        j19++;
                    }
                    if (j19 <= j20) {
                        int i6 = (int) j19;
                        int i7 = (int) j20;
                        SQLiteDatabase sQLiteDatabase2 = v6aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat3.id + " AND ((seq_out_start >= " + i6 + " AND " + i6 + " <= seq_out_end) OR (seq_out_start >= " + i7 + " AND " + i7 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = si3.E(encryptedChat3.id);
                        SparseArray sparseArray = new SparseArray();
                        ArrayList arrayList2 = new ArrayList();
                        while (j19 <= j20) {
                            sparseArray.put((int) j19, null);
                            j19 += 2;
                        }
                        SQLiteDatabase sQLiteDatabase3 = v6aVar.getMessagesStorage().b;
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
                            TLRPC.EncryptedChat encryptedChat4 = encryptedChat3;
                            ?? byteBufferValue = queryFinalized3.byteBufferValue(r11);
                            if (byteBufferValue != 0) {
                                c = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r11), r11);
                                c.readAttachPath(byteBufferValue, v6aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                c.random_id = longValue;
                                c.dialog_id = E;
                                c.seq_in = intValue2;
                                c.seq_out = intValue3;
                                j2 = E;
                                c.ttl = queryFinalized3.intValue(4);
                                i4 = intValue3;
                                encryptedChat2 = encryptedChat4;
                                v6aVar = v6aVar;
                            } else {
                                j2 = E;
                                encryptedChat2 = encryptedChat4;
                                i4 = intValue3;
                                c = v6aVar.c(intValue4, i4, intValue2, longValue, encryptedChat2);
                            }
                            arrayList2.add(c);
                            sparseArray.remove(i4);
                            encryptedChat3 = encryptedChat2;
                            E = j2;
                            r11 = 0;
                        }
                        TLRPC.EncryptedChat encryptedChat5 = encryptedChat3;
                        queryFinalized3.dispose();
                        if (sparseArray.size() != 0) {
                            int i8 = 0;
                            while (i8 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i8);
                                arrayList2.add(v6aVar.c(v6aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat5));
                                i8++;
                                encryptedChat5 = encryptedChat5;
                            }
                            encryptedChat = encryptedChat5;
                            v6aVar.getUserConfig().u(false);
                        } else {
                            encryptedChat = encryptedChat5;
                        }
                        Collections.sort(arrayList2, new qs7((byte) 24));
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(encryptedChat);
                        bm.f3(new t6a(v6aVar, arrayList2, (byte) 0));
                        tga sendMessagesHelper = v6aVar.getSendMessagesHelper();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        sendMessagesHelper.getClass();
                        bm.f3(new cg7((Object) sendMessagesHelper, (Object) arrayList4, (Object) arrayList5, (Object) arrayList3, (Object) arrayList2, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = v6aVar.getMessagesStorage().b;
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
                v4b v4bVar = (v4b) this.d;
                b9b b9bVar = new b9b(v4bVar.getContext(), v4bVar.H0, this.b, 11, null, new ea9((Object) v4bVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                b9bVar.setOnDismissListener(new l2b(v4bVar, b));
                b9bVar.show();
                return;
            case 16:
                a();
                return;
            default:
                ugc ugcVar = (ugc) this.d;
                String str4 = (String) this.e;
                long j21 = this.b;
                long j22 = this.c;
                jqc jqcVar = (jqc) ugcVar.c;
                String str5 = smc.a;
                zc3 zc3Var2 = ((m94) jqcVar).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1016, new vc3(U2, str4, j22, j21));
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
