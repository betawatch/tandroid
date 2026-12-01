// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
    /* JADX WARN: Removed duplicated region for block: B:233:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0785  */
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
        boolean z4;
        SQLiteCursor sQLiteCursor;
        int i;
        SQLiteCursor queryFinalized;
        boolean z5;
        int i2;
        int i3;
        SparseArray sparseArray;
        ArrayList arrayList;
        TLRPC.TL_messageService c;
        rcb rcbVar;
        vn3 vn3Var;
        int i4;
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
                String str2 = jhc.a;
                kb3 kb3Var = ((u74) y30Var).a.s;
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
                w4c w4cVar = (w4c) this.e;
                if (yk3Var.E2 == null) {
                    yk3Var.finishFragment();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(ui7.a(j4, j5));
                yk3Var.E2.q(yk3Var, arrayList2, null, false, yk3Var.L2, yk3Var.M2, yk3Var.N2, w4cVar);
                if (yk3Var.k2) {
                    yk3Var.E2 = null;
                    return;
                }
                return;
            case 3:
                lf4 lf4Var = (lf4) this.d;
                Float f = (Float) this.e;
                long j6 = this.b;
                long j7 = this.c;
                boolean[] zArr = lf4Var.R;
                if (f != null && lf4Var.G != 0 && j6 == 0) {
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
                                lf4Var.G = (long) (j7 / f.floatValue());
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
                if (lf4Var.G == 0 || j6 == 0) {
                    j = 0;
                } else {
                    lf4Var.G = 0L;
                    lf4Var.t = j6;
                    lf4Var.a();
                    if (!lf4Var.P && lf4Var.J) {
                        lf4Var.f();
                    }
                    j = 0;
                }
                if (j6 <= j) {
                    j6 = j7;
                }
                lf4Var.O = j6;
                if (lf4Var.K < lf4Var.e) {
                    lf4Var.d();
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
                StringBuilder o = yo8.o(j8, "LaunchActivity openForum after load ", " ");
                o.append(j9);
                o.append(" TL_forumTopic ");
                o.append(f2);
                ae4.b(o.toString());
                if (launchActivity.p0 != null) {
                    rq4.a(ov1Var, ui7.a(-j8, j9));
                    ((ActionBarLayout) launchActivity.N()).S(ov1Var);
                    return;
                }
                return;
            case 6:
                ((vc6) this.d).m(this.b, (TLRPC.TL_textWithEntities) this.e, this.c);
                return;
            case 7:
                ov6 ov6Var = (ov6) this.d;
                long j10 = this.b;
                long j11 = this.c;
                TLRPC.Message message = (TLRPC.Message) this.e;
                gl6 gl6Var = ov6Var.v1;
                gl6 gl6Var2 = (gl6) ov6Var.u1.f(j10);
                TLRPC.DraftMessage draftMessage = gl6Var2 != null ? (TLRPC.DraftMessage) gl6Var2.f(j11) : null;
                if (draftMessage == null || (inputReplyTo = draftMessage.reply_to) == null || inputReplyTo.reply_to_msg_id != message.id) {
                    return;
                }
                gl6 gl6Var3 = (gl6) gl6Var.f(j10);
                gl6 gl6Var4 = gl6Var3;
                if (gl6Var3 == null) {
                    gl6 gl6Var5 = new gl6();
                    gl6Var.k(j10, gl6Var5);
                    gl6Var4 = gl6Var5;
                }
                gl6Var4.k(j11, message);
                SerializedData serializedData = new SerializedData(message.getObjectSize());
                message.serializeToStream(serializedData);
                SharedPreferences.Editor edit = ov6Var.w1.edit();
                if (j11 == 0) {
                    sb = sw6.n(j10, "r_");
                } else {
                    StringBuilder o2 = yo8.o(j10, "rt_", "_");
                    o2.append(j11);
                    sb = o2.toString();
                }
                edit.putString(sb, Utilities.f(serializedData.toByteArray())).commit();
                ov6Var.getNotificationCenter().k(86, Long.valueOf(j10));
                serializedData.cleanup();
                return;
            case 8:
                ((ov6) this.d).S0(this.b, this.c, (ArrayList) this.e, false);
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
                            gl.d3(new zh7((Object) qn1Var, intValue, (byte) 0));
                        } catch (Exception e) {
                            e = e;
                            z4 = true;
                            vi7Var.p(e, z4);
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
                    z4 = true;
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
                du7 du7Var = (du7) this.d;
                long j14 = this.b;
                long j15 = this.c;
                TLRPC.PeerNotifySettings peerNotifySettings = (TLRPC.PeerNotifySettings) this.e;
                String p = ot7.p(j14, j15, true);
                int i9 = du7Var.a;
                fg7 s1 = fg7.s1(i9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i9);
                vi7 a0 = vi7.a0(i9);
                ot7 n = ot7.n(i9);
                int g = sw6.g("notify2_", p, du7Var.b(), -1);
                int g2 = sw6.g("notifyuntil_", p, du7Var.b(), 0);
                SharedPreferences.Editor edit2 = du7Var.b().edit();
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
                        z5 = true;
                    } else {
                        z5 = false;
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
                        a0.G1(j14, (i3 << 32) | 1);
                        n.N(j14);
                    }
                } else {
                    if (g == 0 || g == 1) {
                        z5 = false;
                    } else {
                        if (dialog != null) {
                            TLRPC.PeerNotifySettings peerNotifySettings2 = dialog.notify_settings;
                            i2 = 0;
                            peerNotifySettings2.mute_until = 0;
                        } else {
                            i2 = 0;
                        }
                        edit2.putInt("notify2_" + p, i2);
                        z5 = true;
                    }
                    if (j15 == 0) {
                        a0.G1(j14, 0L);
                    }
                }
                du7Var.a(peerNotifySettings.android_sound, edit2, j14, j15, 0);
                edit2.apply();
                if (z5) {
                    gl.d3(new gg7(du7Var, (byte) 14));
                    return;
                }
                return;
            case 13:
                cu9 cu9Var = (cu9) this.d;
                yt9 yt9Var = (yt9) this.e;
                long j16 = this.b;
                long j17 = this.c;
                synchronized (cu9Var.g) {
                    if (yt9Var.d || yt9Var.e) {
                        return;
                    }
                    ((kpb) cu9Var.e).a(yt9Var.a, yt9Var.b, j16, j17);
                    return;
                }
            case 14:
                Object obj = null;
                q2a q2aVar = (q2a) this.d;
                long j18 = this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.e;
                long j19 = this.c;
                try {
                    if (encryptedChat.admin_id == q2aVar.getUserConfig().e() && (j18 & 1) == 0) {
                        j18++;
                    }
                    if (j18 <= j19) {
                        int i10 = (int) j18;
                        int i11 = (int) j19;
                        SQLiteDatabase sQLiteDatabase2 = q2aVar.getMessagesStorage().b;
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
                        SQLiteDatabase sQLiteDatabase3 = q2aVar.getMessagesStorage().b;
                        Locale locale4 = Locale.US;
                        SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized("SELECT m.data, r.random_id, s.seq_in, s.seq_out, m.ttl, s.mid FROM messages_seq as s LEFT JOIN randoms_v2 as r ON r.mid = s.mid LEFT JOIN messages_v2 as m ON m.mid = s.mid WHERE m.uid = " + E + " AND m.out = 1 AND s.seq_out >= " + i10 + " AND s.seq_out <= " + i11 + " ORDER BY seq_out ASC", new Object[0]);
                        while (queryFinalized3.next()) {
                            long longValue = queryFinalized3.longValue(1);
                            if (longValue == 0) {
                                longValue = Utilities.b.nextLong();
                            }
                            long j20 = longValue;
                            SparseArray sparseArray3 = sparseArray2;
                            int intValue2 = queryFinalized3.intValue(2);
                            int intValue3 = queryFinalized3.intValue(i5);
                            int intValue4 = queryFinalized3.intValue(5);
                            NativeByteBuffer byteBufferValue = queryFinalized3.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                TLdeserialize.readAttachPath(byteBufferValue, q2aVar.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.random_id = j20;
                                TLdeserialize.dialog_id = E;
                                TLdeserialize.seq_in = intValue2;
                                TLdeserialize.seq_out = intValue3;
                                TLdeserialize.ttl = queryFinalized3.intValue(4);
                                c = TLdeserialize;
                                q2aVar = q2aVar;
                                arrayList = arrayList3;
                                sparseArray = sparseArray3;
                            } else {
                                sparseArray = sparseArray3;
                                arrayList = arrayList3;
                                c = q2aVar.c(intValue4, intValue3, intValue2, j20, encryptedChat);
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
                                arrayList4.add(q2aVar.c(q2aVar.getUserConfig().i(), keyAt, keyAt + 1, Utilities.b.nextLong(), encryptedChat));
                            }
                            q2aVar.getUserConfig().u(false);
                        }
                        Collections.sort(arrayList4, new yp7((byte) 21));
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(encryptedChat);
                        gl.d3(new o2a(q2aVar, arrayList4, (byte) 0));
                        nca sendMessagesHelper = q2aVar.getSendMessagesHelper();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sendMessagesHelper.getClass();
                        gl.d3(new jc7((Object) sendMessagesHelper, (Object) arrayList6, (Object) arrayList7, (Object) arrayList5, (Object) arrayList4, (Object) null, (byte) 1));
                        SQLiteDatabase sQLiteDatabase4 = q2aVar.getMessagesStorage().b;
                        Locale locale5 = Locale.US;
                        sQLiteDatabase4.executeFast("REPLACE INTO requested_holes VALUES(" + encryptedChat.id + ", " + i10 + ", " + i11 + ")").stepThis().dispose();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                    return;
                }
            case 15:
                wza wzaVar = (wza) this.d;
                b4b b4bVar = new b4b(wzaVar.getContext(), wzaVar.H0, this.b, 11, null, new p59((Object) wzaVar, (Object) new boolean[]{false}, this.c, this.e, (byte) 5), 0L);
                b4bVar.setOnDismissListener(new rxa(wzaVar, (byte) 1));
                b4bVar.show();
                return;
            case 16:
                rcb rcbVar2 = (rcb) this.d;
                long j21 = this.b;
                long j22 = this.c;
                pcb pcbVar = (pcb) this.e;
                try {
                    long[] jArr = {j21};
                    long[] jArr2 = rcb.y;
                    int i13 = 0;
                    vn3 vn3Var2 = null;
                    while (true) {
                        if (i13 < i6) {
                            try {
                                long j23 = jArr2[i13];
                                int i14 = (j22 <= j21 || j22 > (j21 + j23) + 500) ? i8 : i7;
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                long[] jArr3 = jArr;
                                float[] b = rcb.b(pcbVar, j21, i14 != 0 ? j22 : j21 + j23, jArr3, rcbVar2);
                                pcb pcbVar2 = pcbVar;
                                rcbVar = rcbVar2;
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
                                            vn3Var = vn3Var2;
                                            Log.e("Dictation", "captions: can't hear the video", th);
                                            ae4.g(th, true);
                                            gl.d3(new y1b(rcbVar, vn3Var, (byte) 26));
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
                                sb2.append(j21);
                                sb2.append(" ms, decoded in ");
                                sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                sb2.append(" ms");
                                Log.d("Dictation", sb2.toString());
                                if (b != null && !rcbVar.h) {
                                    tn3[] tn3VarArr = DictationAsr.a;
                                    DictationLid.a(a.b);
                                    vn3 Y = DictationAsr.Y(null);
                                    if (Y == null || b.length == 0 || (vn3Var2 = DictationAsr.r(b, Y)) == Y) {
                                        vn3Var2 = null;
                                    }
                                    if (vn3Var2 == null && i14 == 0 && b.length / 16 >= j23 - 2000) {
                                        i13++;
                                        rcbVar2 = rcbVar;
                                        pcbVar = pcbVar2;
                                        jArr = jArr3;
                                        i8 = i4;
                                        i6 = 2;
                                        i7 = 1;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                rcbVar = rcbVar2;
                            }
                        } else {
                            rcbVar = rcbVar2;
                        }
                    }
                    vn3Var = vn3Var2;
                } catch (Throwable th5) {
                    th = th5;
                    rcbVar = rcbVar2;
                    vn3Var = null;
                }
                try {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("captions: ");
                    sb3.append(vn3Var != null ? "can be made, " + vn3Var : "can't be made (no speech in a language with a model)");
                    Log.d("Dictation", sb3.toString());
                } catch (Throwable th6) {
                    th = th6;
                    Log.e("Dictation", "captions: can't hear the video", th);
                    ae4.g(th, true);
                    gl.d3(new y1b(rcbVar, vn3Var, (byte) 26));
                    return;
                }
                gl.d3(new y1b(rcbVar, vn3Var, (byte) 26));
                return;
            default:
                whb whbVar = (whb) this.d;
                String str4 = (String) this.e;
                long j24 = this.b;
                long j25 = this.c;
                zkc zkcVar = (zkc) whbVar.c;
                String str5 = jhc.a;
                kb3 kb3Var2 = ((u74) zkcVar).a.s;
                tj U2 = kb3Var2.U();
                kb3Var2.V(U2, 1016, new gb3(U2, str4, j25, j24));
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
