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
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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

    /* JADX WARN: Removed duplicated region for block: B:166:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1 A[Catch: all -> 0x0115, TryCatch #2 {all -> 0x0115, blocks: (B:24:0x0084, B:26:0x0087, B:28:0x0094, B:31:0x00c4, B:33:0x00ed, B:35:0x00f1, B:38:0x00fa, B:59:0x00a1), top: B:23:0x0084 }] */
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
        int i;
        SQLiteCursor queryFinalized;
        boolean z4;
        boolean z5;
        int i2;
        boolean z6;
        int i3;
        TLRPC.EncryptedChat encryptedChat;
        int i4;
        TLRPC.Message c;
        shb shbVar;
        lp3 lp3Var;
        String str;
        String str2;
        long j2;
        int i5 = 3;
        int i6 = 2;
        int i7 = 0;
        int i8 = 1;
        switch (this.a) {
            case 0:
                vj2 vj2Var = (vj2) this.d;
                String str3 = (String) this.e;
                long j3 = this.b;
                long j4 = this.c;
                x40 x40Var = (x40) vj2Var.c;
                String str4 = nmc.a;
                zc3 zc3Var = ((l94) x40Var).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1008, new yw2(U, str3, j4, j3));
                return;
            case 1:
                ((se2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                om3 om3Var = (om3) this.d;
                long j5 = this.b;
                long j6 = this.c;
                z9c z9cVar = (z9c) this.e;
                if (om3Var.E2 == null) {
                    om3Var.finishFragment();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(yl7.a(j5, j6));
                om3Var.E2.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, z9cVar);
                if (om3Var.k2) {
                    om3Var.E2 = null;
                    return;
                }
                return;
            case 3:
                nh4 nh4Var = (nh4) this.d;
                Float f = (Float) this.e;
                long j7 = this.b;
                long j8 = this.c;
                boolean[] zArr = nh4Var.R;
                if (f != null && nh4Var.G != 0 && j7 == 0) {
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
                                nh4Var.G = (long) (j8 / f.floatValue());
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
                if (nh4Var.G == 0 || j7 == 0) {
                    j = 0;
                } else {
                    nh4Var.G = 0L;
                    nh4Var.t = j7;
                    nh4Var.a();
                    if (!nh4Var.P && nh4Var.J) {
                        nh4Var.f();
                    }
                    j = 0;
                }
                if (j7 <= j) {
                    j7 = j8;
                }
                nh4Var.O = j7;
                if (nh4Var.K < nh4Var.e) {
                    nh4Var.d();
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
                String str5 = LaunchActivity.D1;
                TLRPC.TL_forumTopic f2 = lj7.s1(launchActivity.P).j4.f(j9, j10);
                StringBuilder o = ct8.o(j9, "LaunchActivity openForum after load ", " ");
                o.append(j10);
                o.append(" TL_forumTopic ");
                o.append(f2);
                bg4.b(o.toString());
                if (launchActivity.p0 != null) {
                    os4.a(gw1Var, yl7.a(-j9, j10));
                    ((ActionBarLayout) launchActivity.N()).R(gw1Var);
                    return;
                }
                return;
            case 6:
                ((hg6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                py6 py6Var = (py6) this.d;
                long j11 = this.b;
                long j12 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                to6 to6Var = py6Var.v1;
                to6 to6Var2 = (to6) py6Var.u1.f(j11);
                TLRPC.DraftMessage draftMessage = to6Var2 != null ? (TLRPC.DraftMessage) to6Var2.f(j12) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                to6 to6Var3 = (to6) to6Var.f(j11);
                to6 to6Var4 = to6Var3;
                if (to6Var3 == null) {
                    to6 to6Var5 = new to6();
                    to6Var.k(j11, to6Var5);
                    to6Var4 = to6Var5;
                }
                to6Var4.k(j12, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = py6Var.w1.edit();
                if (j12 == 0) {
                    sb = d37.n(j11, "r_");
                } else {
                    StringBuilder o2 = ct8.o(j11, "rt_", "_");
                    o2.append(j12);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                py6Var.getNotificationCenter().k(88, Long.valueOf(j11));
                serializedData.cleanup();
                return;
            case 8:
                ((py6) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((zl7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLRPC.TL_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((zl7) this.d).getMessagesController().s3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                zl7 zl7Var = (zl7) this.d;
                long j13 = this.b;
                long j14 = this.c;
                ko1 ko1Var = (ko1) this.e;
                try {
                    SQLiteDatabase sQLiteDatabase = zl7Var.b;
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
                            bm.f3(new ji7((Object) ko1Var, intValue, (byte) 2));
                        } catch (Exception e) {
                            e = e;
                            zl7Var.p(e, true);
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
            case 12:
                dy7 dy7Var = (dy7) this.d;
                long j15 = this.b;
                long j16 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = px7.p(j15, j16, true);
                int i9 = dy7Var.a;
                lj7 s1 = lj7.s1(i9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i9);
                zl7 a0 = zl7.a0(i9);
                px7 n = px7.n(i9);
                int g = d37.g("notify2_", p, dy7Var.b(), -1);
                int g2 = d37.g("notifyuntil_", p, dy7Var.b(), 0);
                SharedPreferences.Editor edit2 = dy7Var.b().edit();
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
                        z4 = true;
                    } else {
                        z4 = false;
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
                            z5 = z6;
                            i3 = peerNotifySettings.mute_until;
                        } else if (g != 2) {
                            edit2.putInt("notify2_" + p, 2);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            i3 = 0;
                            z5 = true;
                        } else {
                            i3 = 0;
                            z5 = false;
                        }
                        if (j16 == 0) {
                            a0.J1(j15, (i3 << 32) | 1);
                            n.N(j15);
                        }
                        dy7Var.a(peerNotifySettings.android_sound, edit2, j15, j16, 0);
                        edit2.apply();
                        if (z5) {
                            return;
                        }
                        bm.f3(new ca7(dy7Var, (byte) 24));
                        return;
                    }
                    if (g == 0 || g == 1) {
                        z4 = false;
                    } else {
                        if (dialog != null) {
                            i2 = 0;
                            dialog.notify_settings.mute_until = 0;
                        } else {
                            i2 = 0;
                        }
                        edit2.putInt("notify2_" + p, i2);
                        z4 = true;
                    }
                    if (j16 == 0) {
                        a0.J1(j15, 0L);
                    }
                }
                z5 = z4;
                dy7Var.a(peerNotifySettings.android_sound, edit2, j15, j16, 0);
                edit2.apply();
                if (z5) {
                }
                break;
            case 13:
                fy9 fy9Var = (fy9) this.d;
                by9 by9Var = (by9) this.e;
                long j17 = this.b;
                long j18 = this.c;
                synchronized (fy9Var.g) {
                    if (by9Var.d || by9Var.e) {
                        return;
                    }
                    ((lub) fy9Var.e).a(by9Var.a, by9Var.b, j17, j18);
                    return;
                }
            case 14:
                s6a s6aVar = (s6a) this.d;
                long j19 = this.b;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.e;
                long j20 = this.c;
                try {
                    if (encryptedChat2.admin_id == s6aVar.getUserConfig().e() && (j19 & 1) == 0) {
                        j19++;
                    }
                    if (j19 <= j20) {
                        int i10 = (int) j19;
                        int i11 = (int) j20;
                        SQLiteDatabase sQLiteDatabase2 = s6aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat2.id + " AND ((seq_out_start >= " + i10 + " AND " + i10 + " <= seq_out_end) OR (seq_out_start >= " + i11 + " AND " + i11 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = si3.E(encryptedChat2.id);
                        SparseArray sparseArray = new SparseArray();
                        ArrayList arrayList2 = new ArrayList();
                        while (j19 <= j20) {
                            sparseArray.put((int) j19, null);
                            j19 += 2;
                        }
                        SQLiteDatabase sQLiteDatabase3 = s6aVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i10 + " AND s.seq_out <= " + i11 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            long j21 = longValue;
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(i5);
                            int intValue4 = queryFinalized3.intValue(5);
                            TLRPC.EncryptedChat encryptedChat3 = encryptedChat2;
                            NativeByteBuffer byteBufferValue = queryFinalized3.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                c = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                i4 = i10;
                                c.readAttachPath(byteBufferValue, s6aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                c.random_id = j21;
                                c.dialog_id = E;
                                c.seq_in = intValue2;
                                c.seq_out = intValue3;
                                c.ttl = queryFinalized3.intValue(4);
                            } else {
                                i4 = i10;
                                c = s6aVar.c(intValue4, intValue3, intValue2, j21, encryptedChat3);
                            }
                            arrayList2.add(c);
                            sparseArray.remove(intValue3);
                            encryptedChat2 = encryptedChat3;
                            i10 = i4;
                            i5 = 3;
                        }
                        TLRPC.EncryptedChat encryptedChat4 = encryptedChat2;
                        int i12 = i10;
                        queryFinalized3.dispose();
                        if (sparseArray.size() != 0) {
                            int i13 = 0;
                            while (i13 < sparseArray.size()) {
                                int keyAt = sparseArray.keyAt(i13);
                                arrayList2.add(s6aVar.c(s6aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat4));
                                i13++;
                                encryptedChat4 = encryptedChat4;
                            }
                            encryptedChat = encryptedChat4;
                            s6aVar.getUserConfig().u(false);
                        } else {
                            encryptedChat = encryptedChat4;
                        }
                        Collections.sort(arrayList2, new ns7((byte) 24));
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(encryptedChat);
                        bm.f3(new q6a(s6aVar, arrayList2, (byte) 0));
                        qga sendMessagesHelper = s6aVar.getSendMessagesHelper();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        sendMessagesHelper.getClass();
                        bm.f3(new zf7((Object) sendMessagesHelper, (Object) arrayList4, (Object) arrayList5, (Object) arrayList3, (Object) arrayList2, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = s6aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i12 + ", " + i11 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
            case 15:
                s4b s4bVar = (s4b) this.d;
                y8b y8bVar = new y8b(s4bVar.getContext(), s4bVar.H0, this.b, 11, null, new ba9((Object) s4bVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                y8bVar.setOnDismissListener(new i2b(s4bVar, (byte) 1));
                y8bVar.show();
                return;
            case 16:
                shb shbVar2 = (shb) this.d;
                long j22 = this.b;
                long j23 = this.c;
                qq4 qq4Var = (qq4) this.e;
                try {
                    long[] jArr = {j22};
                    long[] jArr2 = shb.J;
                    int i14 = 0;
                    lp3 lp3Var2 = null;
                    while (true) {
                        if (i14 < i6) {
                            try {
                                long j24 = jArr2[i14];
                                int i15 = (j23 <= j22 || j23 > (j22 + j24) + 500) ? i7 : i8;
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                long[] jArr3 = jArr;
                                float[] c2 = shb.c(qq4Var, j22, i15 != 0 ? j23 : j22 + j24, jArr3, shbVar2, null);
                                qq4 qq4Var2 = qq4Var;
                                shbVar = shbVar2;
                                float f3 = 0.0f;
                                int i16 = i7;
                                while (c2 != null) {
                                    try {
                                        if (i7 < c2.length) {
                                            f3 = Math.max(f3, Math.abs(c2[i7]));
                                            i7 += 7;
                                        } else {
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append("Dictation: captions: ");
                                            if (c2 != null) {
                                                str2 = "no audio";
                                            } else {
                                                str2 = (c2.length / 16) + " ms of audio (peak " + Math.round(f3 * 100.0f) + "%)";
                                            }
                                            sb2.append(str2);
                                            sb2.append(" from ");
                                            sb2.append(j22);
                                            sb2.append(" ms, decoded in ");
                                            j2 = j23;
                                            sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                            sb2.append(" ms");
                                            bg4.b(sb2.toString());
                                            if (c2 != null && !shbVar.h && (lp3Var2 = DictationAsr.t(c2, null)) == null && i15 == 0 && c2.length / 16 >= j24 - 2000) {
                                                i14++;
                                                shbVar2 = shbVar;
                                                qq4Var = qq4Var2;
                                                i7 = i16;
                                                jArr = jArr3;
                                                j23 = j2;
                                                i6 = 2;
                                                i8 = 1;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        lp3Var = lp3Var2;
                                        bg4.e("Dictation: captions: can't hear the video", th);
                                        bm.f3(new fhb(shbVar, lp3Var, (byte) 1));
                                        return;
                                    }
                                }
                                StringBuilder sb22 = new StringBuilder();
                                sb22.append("Dictation: captions: ");
                                if (c2 != null) {
                                }
                                sb22.append(str2);
                                sb22.append(" from ");
                                sb22.append(j22);
                                sb22.append(" ms, decoded in ");
                                j2 = j23;
                                sb22.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                sb22.append(" ms");
                                bg4.b(sb22.toString());
                                if (c2 != null) {
                                    i14++;
                                    shbVar2 = shbVar;
                                    qq4Var = qq4Var2;
                                    i7 = i16;
                                    jArr = jArr3;
                                    j23 = j2;
                                    i6 = 2;
                                    i8 = 1;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                shbVar = shbVar2;
                            }
                        } else {
                            shbVar = shbVar2;
                        }
                    }
                    lp3Var = lp3Var2;
                    try {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Dictation: captions: ");
                        if (lp3Var != null) {
                            str = "can be made, " + lp3Var;
                        } else {
                            str = "can't be made (no speech in a language with a model)";
                        }
                        sb3.append(str);
                        bg4.b(sb3.toString());
                    } catch (Throwable th5) {
                        th = th5;
                        bg4.e("Dictation: captions: can't hear the video", th);
                        bm.f3(new fhb(shbVar, lp3Var, (byte) 1));
                        return;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    shbVar = shbVar2;
                    lp3Var = null;
                }
                bm.f3(new fhb(shbVar, lp3Var, (byte) 1));
                return;
            default:
                qgc qgcVar = (qgc) this.d;
                String str6 = (String) this.e;
                long j25 = this.b;
                long j26 = this.c;
                fqc fqcVar = (fqc) qgcVar.c;
                String str7 = nmc.a;
                zc3 zc3Var2 = ((l94) fqcVar).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1016, new vc3(U2, str6, j26, j25));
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
