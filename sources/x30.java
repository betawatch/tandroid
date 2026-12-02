// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class x30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x30(Object obj, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:247:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x07a5  */
    /* JADX WARN: Type inference failed for: r9v7, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8 */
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
        int i2;
        int i3;
        SparseArray sparseArray;
        ArrayList arrayList;
        TLRPC.TL_messageService c;
        scb scbVar;
        un3 un3Var;
        int i4;
        boolean z5;
        int i5 = 3;
        int i6 = 2;
        int i7 = 1;
        int i8 = 0;
        switch (this.a) {
            case 0:
                ni2 ni2Var = (ni2) this.d;
                String str = (String) this.e;
                long j2 = this.b;
                long j3 = this.c;
                y30 y30Var = (y30) ni2Var.c;
                String str2 = mhc.a;
                kb3 kb3Var = ((t74) y30Var).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1008, new kv2(U, str, j3, j2));
                return;
            case 1:
                ((rd2) this.d).e(this.b, this.c, (HashSet) this.e);
                return;
            case 2:
                yk3 yk3Var = (yk3) this.d;
                long j4 = this.b;
                long j5 = this.c;
                y4c y4cVar = (y4c) this.e;
                if (yk3Var.E2 == null) {
                    yk3Var.finishFragment();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(ui7.a(j4, j5));
                yk3Var.E2.q(yk3Var, arrayList2, null, false, yk3Var.L2, yk3Var.M2, yk3Var.N2, y4cVar);
                if (yk3Var.k2) {
                    yk3Var.E2 = null;
                    return;
                }
                return;
            case 3:
                kf4 kf4Var = (kf4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = kf4Var.R;
                if (f != null && kf4Var.G != 0 && j6 == 0) {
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
                                kf4Var.G = (long) (j7 / f.floatValue());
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
                if (kf4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    kf4Var.G = 0L;
                    kf4Var.t = j6;
                    kf4Var.a();
                    if (!kf4Var.P && kf4Var.J) {
                        kf4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                kf4Var.O = j6;
                if (kf4Var.K < kf4Var.e) {
                    kf4Var.d();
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
                ov1 ov1Var = (ov1) this.e;
                String str3 = LaunchActivity.C1;
                TLRPC.TL_forumTopic f2 = fg7.s1(launchActivity.P).h4.f(j8, j9);
                StringBuilder o = zo8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(f2);
                zd4.b(o.toString());
                if (launchActivity.p0 != null) {
                    qq4.a(ov1Var, ui7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.N()).S(ov1Var);
                    return;
                }
                return;
            case 6:
                ((uc6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                nv6 nv6Var = (nv6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                fl6 fl6Var = nv6Var.v1;
                fl6 fl6Var2 = (fl6) nv6Var.u1.f(j10);
                TLRPC.DraftMessage draftMessage = fl6Var2 != null ? (TLRPC.DraftMessage) fl6Var2.f(j11) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                fl6 fl6Var3 = (fl6) fl6Var.f(j10);
                fl6 fl6Var4 = fl6Var3;
                if (fl6Var3 == null) {
                    fl6 fl6Var5 = new fl6();
                    fl6Var.k(j10, fl6Var5);
                    fl6Var4 = fl6Var5;
                }
                fl6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = nv6Var.w1.edit();
                if (j11 == 0) {
                    sb = rw6.n(j10, "r_");
                } else {
                    StringBuilder o2 = zo8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                nv6Var.getNotificationCenter().k(86, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((nv6) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
                return;
            case 9:
                ((vi7) this.d).getMessagesController().Y(null, null, null, this.b, true, 1, false, this.c, (TLRPC.TL_messages_deleteScheduledMessages) this.e, 0);
                return;
            case 10:
                ((vi7) this.d).getMessagesController().s3(this.b, (TLRPC.InputPeer) this.e, this.c);
                return;
            case 11:
                vi7 vi7Var = (vi7) this.d;
                long j12 = this.b;
                long j13 = this.c;
                qn1 qn1Var = (qn1) this.e;
                SQLiteCursor sQLiteCursor2 = (j12 > 0L ? 1 : (j12 == 0L ? 0 : -1));
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = vi7Var.b;
                        if (sQLiteCursor2 != 0) {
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
                            int intValue = sQLiteCursor.next() ? sQLiteCursor.intValue(i) : 0;
                            sQLiteCursor.dispose();
                            gl.d3(new xh7((Object) qn1Var, intValue, (byte) 0));
                        } catch (Exception e) {
                            e = e;
                            vi7Var.p(e, true);
                            if (sQLiteCursor == null) {
                                return;
                            }
                            sQLiteCursor.dispose();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (sQLiteCursor2 != 0) {
                            sQLiteCursor2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteCursor2 = 0;
                    if (sQLiteCursor2 != 0) {
                    }
                    throw th;
                }
                sQLiteCursor.dispose();
                return;
            case 12:
                eu7 eu7Var = (eu7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = pt7.p(j14, j15, true);
                int i9 = eu7Var.a;
                fg7 s1 = fg7.s1(i9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i9);
                vi7 a0 = vi7.a0(i9);
                pt7 n = pt7.n(i9);
                int g = rw6.g("notify2_", p, eu7Var.b(), -1);
                int g2 = rw6.g("notifyuntil_", p, eu7Var.b(), 0);
                SharedPreferences.Editor edit2 = eu7Var.b().edit();
                if ((peerNotifySettings.flags & 2) != 0) {
                    edit2.putBoolean(m00.i("silent_", p), peerNotifySettings.silent);
                } else {
                    edit2.remove("silent_" + p);
                }
                if ((peerNotifySettings.flags & 64) != 0) {
                    edit2.putBoolean(m00.i("stories_", p), !peerNotifySettings.stories_muted);
                } else {
                    edit2.remove("stories_" + p);
                }
                TLRPC.Dialog dialog = j15 == 0 ? (TLRPC.Dialog) s1.R.f(j14) : null;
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
                    if (j15 == 0) {
                        a0.G1(j14, 0L);
                    }
                } else if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime()) {
                    if (peerNotifySettings.mute_until > connectionsManager.getCurrentTime() + 31536000) {
                        if (g != 2) {
                            edit2.putInt("notify2_" + p, 2);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i3 = 0;
                    } else {
                        if (g == 3 && g2 == peerNotifySettings.mute_until) {
                            z4 = false;
                        } else {
                            edit2.putInt("notify2_" + p, 3);
                            edit2.putInt("notifyuntil_" + p, peerNotifySettings.mute_until);
                            if (dialog != null) {
                                dialog.notify_settings.mute_until = 0;
                            }
                            z4 = true;
                        }
                        i3 = peerNotifySettings.mute_until;
                    }
                    if (j15 == 0) {
                        a0.G1(j14, (i3 << 32) | 1);
                        n.N(j14);
                    }
                } else {
                    if (g == 0 || g == 1) {
                        z4 = false;
                    } else {
                        if (dialog != null) {
                            TLRPC.PeerNotifySettings peerNotifySettings2 = dialog.notify_settings;
                            i2 = 0;
                            peerNotifySettings2.mute_until = 0;
                        } else {
                            i2 = 0;
                        }
                        edit2.putInt("notify2_" + p, i2);
                        z4 = true;
                    }
                    if (j15 == 0) {
                        a0.G1(j14, 0L);
                    }
                }
                eu7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z4) {
                    gl.d3(new ja7(eu7Var, (byte) 17));
                    return;
                }
                return;
            case 13:
                du9 du9Var = (du9) this.d;
                zt9 zt9Var = (zt9) this.e;
                long j16 = this.b;
                long j17 = this.c;
                synchronized (du9Var.g) {
                    if (zt9Var.d || zt9Var.e) {
                        return;
                    }
                    ((mpb) du9Var.e).a(zt9Var.a, zt9Var.b, j16, j17);
                    return;
                }
            case 14:
                Object obj = null;
                r2a r2aVar = (r2a) this.d;
                long j18 = this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.e;
                long j19 = this.c;
                try {
                    if (encryptedChat.admin_id == r2aVar.getUserConfig().e() && (j18 & 1) == 0) {
                        j18++;
                    }
                    if (j18 <= j19) {
                        int i10 = (int) j18;
                        int i11 = (int) j19;
                        SQLiteDatabase sQLiteDatabase2 = r2aVar.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid FROM requested_holes WHERE uid = " + encryptedChat.id + " AND ((seq_out_start >= " + i10 + " AND " + i10 + " <= seq_out_end) OR (seq_out_start >= " + i11 + " AND " + i11 + " <= seq_out_end))", new Object[0]);
                        boolean next = queryFinalized2.next();
                        queryFinalized2.dispose();
                        if (next) {
                            return;
                        }
                        long E = bh3.E(encryptedChat.id);
                        SparseArray sparseArray2 = new SparseArray();
                        ArrayList arrayList3 = new ArrayList();
                        while (j18 <= j19) {
                            sparseArray2.put((int) j18, obj);
                            j18 += 2;
                            obj = null;
                        }
                        SQLiteDatabase sQLiteDatabase3 = r2aVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i10 + " AND s.seq_out <= " + i11 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            SparseArray sparseArray3 = sparseArray2;
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(i5);
                            int intValue4 = queryFinalized3.intValue(5);
                            NativeByteBuffer byteBufferValue = queryFinalized3.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                TLdeserialize.readAttachPath(byteBufferValue, r2aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.random_id = longValue;
                                TLdeserialize.dialog_id = E;
                                TLdeserialize.seq_in = intValue2;
                                TLdeserialize.seq_out = intValue3;
                                TLdeserialize.ttl = queryFinalized3.intValue(4);
                                c = TLdeserialize;
                                r2aVar = r2aVar;
                                arrayList = arrayList3;
                                sparseArray = sparseArray3;
                            } else {
                                sparseArray = sparseArray3;
                                arrayList = arrayList3;
                                c = r2aVar.c(intValue4, intValue3, intValue2, longValue, encryptedChat);
                            }
                            arrayList.add(c);
                            sparseArray.remove(intValue3);
                            sparseArray2 = sparseArray;
                            arrayList3 = arrayList;
                            i5 = 3;
                        }
                        SparseArray sparseArray4 = sparseArray2;
                        ArrayList arrayList4 = arrayList3;
                        queryFinalized3.dispose();
                        if (sparseArray4.size() != 0) {
                            for (int i12 = 0; i12 < sparseArray4.size(); i12++) {
                                int keyAt = sparseArray4.keyAt(i12);
                                arrayList4.add(r2aVar.c(r2aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat));
                            }
                            r2aVar.getUserConfig().u(false);
                        }
                        Collections.sort(arrayList4, new zp7((byte) 21));
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(encryptedChat);
                        gl.d3(new p2a(r2aVar, arrayList4, (byte) 0));
                        oca sendMessagesHelper = r2aVar.getSendMessagesHelper();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sendMessagesHelper.getClass();
                        gl.d3(new jc7((Object) sendMessagesHelper, (Object) arrayList6, (Object) arrayList7, (Object) arrayList5, (Object) arrayList4, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = r2aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i10 + ", " + i11 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            case 15:
                xza xzaVar = (xza) this.d;
                c4b c4bVar = new c4b(xzaVar.getContext(), xzaVar.H0, this.b, 11, null, new r59((Object) xzaVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                c4bVar.setOnDismissListener(new sxa(xzaVar, (byte) 1));
                c4bVar.show();
                return;
            case 16:
                scb scbVar2 = (scb) this.d;
                long j20 = this.b;
                long j21 = this.c;
                qcb qcbVar = (qcb) this.e;
                try {
                    long[] jArr = {j20};
                    long[] jArr2 = scb.y;
                    int i13 = 0;
                    un3 un3Var2 = null;
                    while (true) {
                        if (i13 < i6) {
                            try {
                                long j22 = jArr2[i13];
                                int i14 = (j21 <= j20 || j21 > (j20 + j22) + 500) ? i8 : i7;
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                long[] jArr3 = jArr;
                                float[] b = scb.b(qcbVar, j20, i14 != 0 ? j21 : j20 + j22, jArr3, scbVar2);
                                qcb qcbVar2 = qcbVar;
                                scbVar = scbVar2;
                                int i15 = i8;
                                float f3 = 0.0f;
                                while (true) {
                                    if (b != null) {
                                        i4 = i8;
                                        try {
                                            if (i15 < b.length) {
                                                f3 = Math.max(f3, Math.abs(b[i15]));
                                                i15 += 7;
                                                i8 = i4;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            un3Var = un3Var2;
                                            Log.e("Dictation", "captions: can't hear the video", th);
                                            zd4.g(th, true);
                                            gl.d3(new w1b((Object) scbVar, (Object) un3Var, (byte) 27));
                                            return;
                                        }
                                    } else {
                                        i4 = i8;
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("captions: ");
                                sb2.append(b == null ? "no audio" : (b.length / 16) + " ms of audio (peak " + Math.round(f3 * 100.0f) + "%)");
                                sb2.append(" from ");
                                sb2.append(j20);
                                sb2.append(" ms, decoded in ");
                                sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                sb2.append(" ms");
                                Log.d("Dictation", sb2.toString());
                                if (b != null && !scbVar.h) {
                                    sn3[] sn3VarArr = DictationAsr.a;
                                    Context context = a.b;
                                    ExecutorService executorService = DictationLid.a;
                                    sn3[] O = DictationAsr.O();
                                    int length = O.length;
                                    int i16 = i4;
                                    while (true) {
                                        if (i16 < length) {
                                            sn3 sn3Var = O[i16];
                                            if (DictationAsr.z(sn3Var) && DictationAsr.D(sn3Var)) {
                                                z5 = 1;
                                            } else {
                                                i16++;
                                            }
                                        } else {
                                            z5 = i4;
                                        }
                                    }
                                    DictationLid.a(context, z5, true);
                                    un3 Y = DictationAsr.Y(null);
                                    if (Y == null || b.length == 0 || (un3Var2 = DictationAsr.r(b, Y)) == Y) {
                                        un3Var2 = null;
                                    }
                                    if (un3Var2 == null && i14 == 0 && b.length / 16 >= j22 - 2000) {
                                        i13++;
                                        scbVar2 = scbVar;
                                        qcbVar = qcbVar2;
                                        jArr = jArr3;
                                        i8 = i4;
                                        i6 = 2;
                                        i7 = 1;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                scbVar = scbVar2;
                            }
                        } else {
                            scbVar = scbVar2;
                        }
                    }
                    un3Var = un3Var2;
                    try {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("captions: ");
                        sb3.append(un3Var != null ? "can be made, " + un3Var : "can't be made (no speech in a language with a model)");
                        Log.d("Dictation", sb3.toString());
                    } catch (Throwable th5) {
                        th = th5;
                        Log.e("Dictation", "captions: can't hear the video", th);
                        zd4.g(th, true);
                        gl.d3(new w1b((Object) scbVar, (Object) un3Var, (byte) 27));
                        return;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    scbVar = scbVar2;
                    un3Var = null;
                }
                gl.d3(new w1b((Object) scbVar, (Object) un3Var, (byte) 27));
                return;
            default:
                xhb xhbVar = (xhb) this.d;
                String str4 = (String) this.e;
                long j23 = this.b;
                long j24 = this.c;
                clc clcVar = (clc) xhbVar.c;
                String str5 = mhc.a;
                kb3 kb3Var2 = ((t74) clcVar).a.s;
                tj U2 = kb3Var2.U();
                kb3Var2.V(U2, 1016, new gb3(U2, str4, j24, j23));
                return;
        }
    }

    public /* synthetic */ x30(Object obj, long j, TLObject tLObject, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = tLObject;
        this.c = j2;
    }

    public /* synthetic */ x30(Object obj, Object obj2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = j2;
    }
}
