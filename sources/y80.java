// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.AutoMessageHeardReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class y80 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ y80(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
        this.a = (byte) 2;
        this.e = i;
        this.c = j;
        this.d = j2;
        this.b = c8Var;
        this.f = c8Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01aa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        char c;
        long j;
        long j2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteCursor sQLiteCursor;
        byte b = 0;
        switch (this.a) {
            case 0:
                l5 l5Var = (l5) this.b;
                jlb jlbVar = (jlb) this.f;
                long j3 = this.c;
                long j4 = this.d;
                int i2 = this.e;
                int i3 = AutoMessageHeardReceiver.a;
                rd7.w1(l5Var.a).f4(true, jlbVar);
                AutoMessageHeardReceiver.a(l5Var, j3, j4, i2);
                return;
            case 1:
                l5 l5Var2 = (l5) this.b;
                w8d w8dVar = (w8d) this.f;
                long j5 = this.c;
                long j6 = this.d;
                int i4 = this.e;
                int i5 = AutoMessageHeardReceiver.a;
                rd7.w1(l5Var2.a).n4(w8dVar, true, false);
                AutoMessageHeardReceiver.a(l5Var2, j5, j6, i4);
                return;
            case 2:
                int i6 = this.e;
                long j7 = this.c;
                long j8 = this.d;
                c8 c8Var = (c8) this.b;
                c8 c8Var2 = (c8) this.f;
                if (rd7.w1(i6).t2(j7, j8, null)) {
                    c8Var.k(md6.M0(2131743199, null), R.drawable.msg_unmute, null);
                    i = eve.r6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(md6.M0(2131747907, null), R.drawable.msg_mute, null);
                    int i7 = eve.k7;
                    c8Var2.setVisibility(0);
                    if (rd7.w1(i6).u2(j7, j8)) {
                        c8Var2.k(md6.M0(2131744768, null), R.drawable.msg_tone_off, null);
                    } else {
                        c8Var2.k(md6.M0(2131744766, null), R.drawable.msg_tone_on, null);
                    }
                    i = i7;
                }
                dc2.c(c8Var, i);
                return;
            case 3:
                ut6 ut6Var = (ut6) this.b;
                long j9 = this.c;
                long j10 = this.d;
                q97 q97Var = (q97) this.f;
                int i8 = this.e;
                try {
                    igb L0 = ut6Var.L0(j9, j10);
                    if (L0 != null) {
                        pm.h3(new yb2(ut6Var, j9, j10, L0, q97Var, i8));
                    } else if (q97Var != null) {
                        pm.h3(new ht6(q97Var, b));
                    }
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 4:
                rd7 rd7Var = (rd7) this.b;
                long j11 = this.c;
                uld uldVar = (uld) this.f;
                int i9 = this.e;
                long j12 = this.d;
                LongSparseIntArray longSparseIntArray = rd7Var.C0;
                xj6 xj6Var = rd7Var.h1;
                nlb nlbVar = (nlb) xj6Var.f(j11);
                if (nlbVar != null) {
                    c = 2;
                    j = j12;
                    uldVar.full_chat.inviterId = nlbVar.inviterId;
                } else {
                    c = 2;
                    j = j12;
                }
                xj6Var.k(j11, uldVar.full_chat);
                long j13 = -j11;
                rd7Var.o4.X(j13);
                hmc hmcVar = uldVar.full_chat.notify_settings;
                c50 c50Var = rd7Var.getNotificationsController().k0;
                c50Var.getClass();
                if (hmcVar == null) {
                    j2 = j13;
                } else {
                    kp3 kp3Var = Utilities.e;
                    j50 j50Var = new j50((Object) c50Var, j13, 0L, (Object) hmcVar, (byte) 12);
                    j2 = j13;
                    kp3Var.b(j50Var);
                }
                for (int i10 = 0; i10 < uldVar.full_chat.bot_info.size(); i10++) {
                    rd7Var.getMediaDataController().I1(j2, uldVar.full_chat.bot_info.get(i10));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j2);
                if (uldVar.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j2, 1);
                        rd7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    rd7Var.getNotificationCenter().k(46, new Object[0]);
                }
                rd7Var.r.k(j11, uldVar.full_chat.exported_invite);
                rd7Var.q1.remove(Long.valueOf(j11));
                rd7Var.u1.put(j11, System.currentTimeMillis());
                rd7Var.o4(uldVar.users, false);
                rd7Var.h4(uldVar.chats, false);
                if (uldVar.full_chat.stickerset != null) {
                    rd7Var.getMediaDataController().b0(uldVar.full_chat.stickerset);
                }
                if (uldVar.full_chat.emojiset != null) {
                    rd7Var.getMediaDataController().b0(uldVar.full_chat.emojiset);
                }
                jq7 notificationCenter = rd7Var.getNotificationCenter();
                nlb nlbVar2 = uldVar.full_chat;
                Integer valueOf = Integer.valueOf(i9);
                Object[] objArr = new Object[4];
                objArr[0] = nlbVar2;
                objArr[1] = valueOf;
                objArr[c] = Boolean.FALSE;
                objArr[3] = Boolean.TRUE;
                notificationCenter.k(33, objArr);
                krb krbVar = (krb) rd7Var.W.f(j2);
                if (krbVar != null) {
                    nlb nlbVar3 = uldVar.full_chat;
                    if ((nlbVar3.flags & 2048) != 0) {
                        int i11 = krbVar.folder_id;
                        int i12 = nlbVar3.folder_id;
                        if (i11 != i12) {
                            krbVar.folder_id = i12;
                            rd7Var.m5(null);
                            rd7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i13 = krbVar.ttl_period;
                    int i14 = uldVar.full_chat.ttl_period;
                    if (i13 != i14) {
                        krbVar.ttl_period = i14;
                        rd7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = krbVar.view_forum_as_messages;
                    boolean z2 = uldVar.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        krbVar.view_forum_as_messages = z2;
                        hg7 messagesStorage = rd7Var.getMessagesStorage();
                        messagesStorage.a.b(new df7(messagesStorage, j, uldVar.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            case 5:
                hg7 hg7Var = (hg7) this.b;
                long j14 = this.c;
                int i15 = this.e;
                c5b c5bVar = (c5b) this.f;
                long j15 = this.d;
                try {
                    SQLitePreparedStatement executeFast = hg7Var.b.executeFast("REPLACE INTO video_captions VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    try {
                        executeFast.requery();
                        executeFast.bindLong(1, j14);
                        executeFast.bindInteger(2, i15);
                        executeFast.bindInteger(3, c5bVar.a);
                        executeFast.bindInteger(4, c5bVar.h ? 1 : 0);
                        String str = c5bVar.i;
                        executeFast.bindString(5, str != null ? str : "");
                        executeFast.bindLong(6, j15);
                        executeFast.bindString(7, c5bVar.b);
                        executeFast.bindLong(8, c5bVar.c);
                        executeFast.bindLong(9, c5bVar.d);
                        executeFast.bindLong(10, c5bVar.e);
                        String str2 = c5bVar.f;
                        if (str2 != null) {
                            executeFast.bindString(11, str2);
                        } else {
                            executeFast.bindNull(11);
                        }
                        int[] iArr = c5bVar.g;
                        if (iArr == null || iArr.length <= 0) {
                            executeFast.bindNull(12);
                        } else {
                            ByteBuffer order = ByteBuffer.allocateDirect(iArr.length << 2).order(ByteOrder.LITTLE_ENDIAN);
                            order.asIntBuffer().put(c5bVar.g);
                            executeFast.bindByteBuffer(12, order);
                        }
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        sQLitePreparedStatement = executeFast;
                        try {
                            hg7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = executeFast;
                        if (sQLitePreparedStatement != null) {
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    sQLitePreparedStatement = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                }
                break;
            case 6:
                hg7 hg7Var2 = (hg7) this.b;
                long j16 = this.c;
                int i16 = this.e;
                long j17 = this.d;
                rbf rbfVar = (rbf) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = hg7Var2.b.queryFinalized("SELECT chunk, route, cut_from, cut_to, audio_end, text, words, original, lang FROM video_captions WHERE uid = ? AND mid = ? AND doc = ?", Long.valueOf(j16), Integer.valueOf(i16), Long.valueOf(j17));
                    while (queryFinalized.next()) {
                        try {
                            c5b c5bVar2 = new c5b();
                            c5bVar2.a = queryFinalized.intValue(0);
                            c5bVar2.b = queryFinalized.stringValue(1);
                            c5bVar2.c = queryFinalized.longValue(2);
                            c5bVar2.d = queryFinalized.longValue(3);
                            c5bVar2.e = queryFinalized.longValue(4);
                            c5bVar2.f = queryFinalized.isNull(5) ? null : queryFinalized.stringValue(5);
                            byte[] byteArrayValue = queryFinalized.isNull(6) ? null : queryFinalized.byteArrayValue(6);
                            if (byteArrayValue != null) {
                                IntBuffer asIntBuffer = ByteBuffer.wrap(byteArrayValue).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
                                int[] iArr2 = new int[asIntBuffer.remaining()];
                                c5bVar2.g = iArr2;
                                asIntBuffer.get(iArr2);
                            }
                            c5bVar2.h = queryFinalized.intValue(7) != 0;
                            c5bVar2.i = queryFinalized.isNull(8) ? "" : queryFinalized.stringValue(8);
                            arrayList.add(c5bVar2);
                        } catch (Exception e4) {
                            e = e4;
                            sQLiteCursor = queryFinalized;
                            try {
                                hg7Var2.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                pm.h3(new kd7(rbfVar, arrayList, (byte) 8));
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            sQLiteCursor = queryFinalized;
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e5) {
                    e = e5;
                    sQLiteCursor = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = null;
                }
                pm.h3(new kd7(rbfVar, arrayList, (byte) 8));
                return;
            default:
                ((hg7) this.b).getMessagesController().Y(null, null, null, this.c, true, 0, false, this.d, (TLMethod) this.f, this.e);
                return;
        }
    }

    public /* synthetic */ y80(l5 l5Var, TLObject tLObject, long j, long j2, int i, byte b) {
        this.a = b;
        this.b = l5Var;
        this.f = tLObject;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    public /* synthetic */ y80(ih0 ih0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.b = ih0Var;
        this.c = j;
        this.d = j2;
        this.f = obj;
        this.e = i;
    }

    public /* synthetic */ y80(rd7 rd7Var, long j, uld uldVar, int i, long j2) {
        this.a = (byte) 4;
        this.b = rd7Var;
        this.c = j;
        this.f = uldVar;
        this.e = i;
        this.d = j2;
    }

    public /* synthetic */ y80(hg7 hg7Var, long j, int i, long j2, rbf rbfVar) {
        this.a = (byte) 6;
        this.b = hg7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = rbfVar;
    }

    public /* synthetic */ y80(hg7 hg7Var, long j, int i, c5b c5bVar, long j2) {
        this.a = (byte) 5;
        this.b = hg7Var;
        this.c = j;
        this.e = i;
        this.f = c5bVar;
        this.d = j2;
    }
}
