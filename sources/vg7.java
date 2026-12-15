// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vg7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ vg7(t06 t06Var, int i, long j, long j2, t06 t06Var2, gw1 gw1Var, ayb aybVar) {
        this.e = t06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = t06Var2;
        this.h = gw1Var;
        this.n = aybVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0440  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        long j2;
        mj7 mj7Var;
        boolean z;
        int i;
        int i2;
        boolean z2;
        bb7 bb7Var;
        TLRPC.Message message;
        ArrayList arrayList;
        boolean z3;
        boolean z4;
        long[] jArr;
        int i3;
        String sb;
        byte b = this.a;
        int i4 = this.b;
        long j3 = this.c;
        long j4 = this.d;
        Object obj = this.n;
        Object obj2 = this.f;
        Object obj3 = this.h;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                mj7 mj7Var2 = (mj7) obj4;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                uo6 uo6Var = (uo6) obj;
                ConcurrentHashMap concurrentHashMap = mj7Var2.S;
                ConcurrentHashMap concurrentHashMap2 = mj7Var2.R;
                boolean z5 = updates_channeldifference instanceof TLRPC.TL_updates_channelDifference;
                long j5 = this.c;
                if (z5 || (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceEmpty)) {
                    j = 0;
                    j2 = j5;
                    if (!updates_channeldifference.new_messages.isEmpty()) {
                        uo6 uo6Var2 = new uo6();
                        st5.T(updates_channeldifference.new_messages);
                        ArrayList arrayList2 = new ArrayList();
                        long j6 = -j2;
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j6));
                        if (num == null) {
                            i = 0;
                            num = Integer.valueOf(mj7Var2.getMessagesStorage().U(j6, false));
                            concurrentHashMap2.put(Long.valueOf(j6), num);
                        } else {
                            i = 0;
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j6));
                        if (num2 == null) {
                            num2 = Integer.valueOf(mj7Var2.getMessagesStorage().U(j6, true));
                            concurrentHashMap.put(Long.valueOf(j6), num2);
                        }
                        int i5 = i;
                        while (i5 < updates_channeldifference.new_messages.size()) {
                            TLRPC.Message message2 = updates_channeldifference.new_messages.get(i5);
                            if (message2 instanceof TLRPC.TL_messageEmpty) {
                                i2 = i5;
                            } else {
                                if (chat == null || !chat.left) {
                                    i2 = i5;
                                    if ((message2.out ? num2 : num).intValue() < message2.id && !(message2.action instanceof TLRPC.TL_messageActionChannelCreate)) {
                                        z2 = true;
                                        message2.unread = z2;
                                        boolean contains = mj7Var2.n0.contains(Long.valueOf(j6));
                                        bb7Var = new bb7(mj7Var2.currentAccount, message2, uo6Var, (uo6) null, contains, contains);
                                        message = bb7Var.k;
                                        if ((message.out || message.from_scheduled) && bb7Var.H4()) {
                                            arrayList2.add(bb7Var);
                                        }
                                        arrayList = (ArrayList) uo6Var2.f(j6);
                                        if (arrayList == null) {
                                            arrayList = jo4.s(uo6Var2, j6);
                                        }
                                        arrayList.add(bb7Var);
                                    }
                                } else {
                                    i2 = i5;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = mj7Var2.n0.contains(Long.valueOf(j6));
                                bb7Var = new bb7(mj7Var2.currentAccount, message2, uo6Var, (uo6) null, contains2, contains2);
                                message = bb7Var.k;
                                if (message.out) {
                                }
                                arrayList2.add(bb7Var);
                                arrayList = (ArrayList) uo6Var2.f(j6);
                                if (arrayList == null) {
                                }
                                arrayList.add(bb7Var);
                            }
                            i5 = i2 + 1;
                        }
                        bm.f3(new sf7(mj7Var2, uo6Var2, (byte) 2));
                        mj7Var2.getMessagesStorage().a.b(new un6(mj7Var2, arrayList2, updates_channeldifference, (byte) 27));
                    }
                    if (updates_channeldifference.other_updates.isEmpty()) {
                        mj7Var = mj7Var2;
                    } else {
                        mj7Var = mj7Var2;
                        mj7Var.Y3(updates_channeldifference.other_updates, updates_channeldifference.users, updates_channeldifference.chats, true, 0);
                    }
                    z = true;
                    mj7Var.Q3(1, j2);
                    am7 messagesStorage = mj7Var.getMessagesStorage();
                    messagesStorage.a.b(new dk7(messagesStorage, updates_channeldifference.pts, j2, (byte) 5));
                } else {
                    j = 0;
                    if (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceTooLong) {
                        long j7 = -j5;
                        Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(j7));
                        if (num3 == null) {
                            num3 = Integer.valueOf(mj7Var2.getMessagesStorage().U(j7, false));
                            concurrentHashMap2.put(Long.valueOf(j7), num3);
                        }
                        Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(j7));
                        if (num4 == null) {
                            num4 = Integer.valueOf(mj7Var2.getMessagesStorage().U(j7, true));
                            concurrentHashMap.put(Long.valueOf(j7), num4);
                        }
                        for (int i6 = 0; i6 < updates_channeldifference.messages.size(); i6++) {
                            TLRPC.Message message3 = updates_channeldifference.messages.get(i6);
                            message3.dialog_id = j7;
                            if (!(message3.action instanceof TLRPC.TL_messageActionChannelCreate) && (chat == null || !chat.left)) {
                                if ((message3.out ? num4 : num3).intValue() < message3.id) {
                                    z4 = true;
                                    message3.unread = z4;
                                }
                            }
                            z4 = false;
                            message3.unread = z4;
                        }
                        am7 messagesStorage2 = mj7Var2.getMessagesStorage();
                        je7 je7Var = new je7(mj7Var2, j5, (byte) 15);
                        tr3 tr3Var = messagesStorage2.a;
                        g00 g00Var = new g00((Object) messagesStorage2, j5, this.b, updates_channeldifference, (Object) je7Var, (byte) 7);
                        j2 = j5;
                        tr3Var.b(g00Var);
                        mj7Var = mj7Var2;
                        z3 = false;
                        mj7Var.S0.e(j2);
                        mj7Var.R0.put(j2, updates_channeldifference.pts);
                        if ((updates_channeldifference.flags & 2) != 0) {
                            mj7Var.s0.put(j2, ((int) (System.currentTimeMillis() / 1000)) + updates_channeldifference.timeout);
                        }
                        if (!updates_channeldifference.isFinal) {
                            mj7Var.I0(j2);
                        }
                        if (o21.a) {
                            cg4.b("received channel difference with pts = " + updates_channeldifference.pts + " channelId = " + j2);
                            cg4.b("new_messages = " + updates_channeldifference.new_messages.size() + " messages = " + updates_channeldifference.messages.size() + " users = " + updates_channeldifference.users.size() + " chats = " + updates_channeldifference.chats.size() + " other updates = " + updates_channeldifference.other_updates.size());
                        }
                        if (j4 != j) {
                            mj7Var.getMessagesStorage().u1(j4);
                        }
                        if (!z3) {
                            bm.f3(new je7(mj7Var, j2, (byte) 4));
                            break;
                        }
                    } else {
                        j2 = j5;
                        mj7Var = mj7Var2;
                        z = true;
                    }
                }
                z3 = z;
                mj7Var.S0.e(j2);
                mj7Var.R0.put(j2, updates_channeldifference.pts);
                if ((updates_channeldifference.flags & 2) != 0) {
                }
                if (!updates_channeldifference.isFinal) {
                }
                if (o21.a) {
                }
                if (j4 != j) {
                }
                if (!z3) {
                }
                break;
            case 1:
                gw1 gw1Var = (gw1) obj3;
                ayb aybVar = (ayb) obj;
                ((t06) obj4).v();
                SharedPreferences sharedPreferences = mj7.s1(i4).Z3;
                boolean z6 = sharedPreferences.getBoolean("sound_enabled_" + qx7.p(j3, j4, false), true);
                boolean z7 = !z6;
                sharedPreferences.edit().putBoolean("sound_enabled_" + qx7.p(j3, j4, false), z7).apply();
                ((t06) obj2).v();
                if (m41.a(gw1Var)) {
                    m41.S(z6 ? 1 : 0, aybVar, gw1Var).j();
                    break;
                }
                break;
            case 2:
                rga rgaVar = (rga) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                am7 messagesStorage3 = rgaVar.getMessagesStorage();
                int i7 = this.b;
                Integer valueOf = Integer.valueOf(i7);
                int i8 = message4.id;
                int i9 = message4.date;
                long j8 = this.c;
                long j9 = this.d;
                messagesStorage3.f2(j8, j9, valueOf, i8, i9, 0, 0);
                rgaVar.getMessagesStorage().n1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                bm.f3(new g00(rgaVar, (bb7) obj, message4, j9, i7));
                break;
            case 3:
                vhb vhbVar = (vhb) obj4;
                nhb nhbVar = (nhb) obj2;
                ohb ohbVar = (ohb) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (nhbVar != null) {
                    ohbVar.a(nhbVar, false);
                    break;
                } else {
                    nhb nhbVar2 = new nhb();
                    nhbVar2.b = Math.max(0L, j3 - 3500);
                    nhbVar2.c = j4 + 3500;
                    long[] jArr2 = {j3};
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        i3 = 0;
                        try {
                            jArr = jArr2;
                            try {
                                nhbVar2.a = vhbVar.e(vhbVar.c, nhbVar2.b, nhbVar2.c, jArr, atomicBoolean);
                            } catch (Throwable th) {
                                th = th;
                                cg4.e("Dictation: captions: can't hear the video", th);
                                nhbVar2.d = jArr[i3];
                                StringBuilder sb2 = new StringBuilder("Dictation: captions: chunk ");
                                sb2.append(i4);
                                if (atomicBoolean.get()) {
                                }
                                sb2.append(sb);
                                cg4.b(sb2.toString());
                                ohbVar.a(nhbVar2, atomicBoolean.get());
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            jArr = jArr2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        jArr = jArr2;
                        i3 = 0;
                    }
                    nhbVar2.d = jArr[i3];
                    StringBuilder sb22 = new StringBuilder("Dictation: captions: chunk ");
                    sb22.append(i4);
                    if (atomicBoolean.get()) {
                        StringBuilder sb3 = new StringBuilder(", ");
                        float[] fArr = nhbVar2.a;
                        sb3.append(fArr == null ? i3 : fArr.length / 16);
                        sb3.append(" ms of audio decoded in ");
                        sb3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb3.append(" ms");
                        sb = sb3.toString();
                    } else {
                        sb = " dropped while decoding";
                    }
                    sb22.append(sb);
                    cg4.b(sb22.toString());
                    ohbVar.a(nhbVar2, atomicBoolean.get());
                }
            case 4:
                k5 k5Var = (k5) obj4;
                int i10 = WearReplyReceiver.a;
                mj7.s1(k5Var.a).j4((TLRPC.User) obj2, true, false);
                WearReplyReceiver.a(k5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                k5 k5Var2 = (k5) obj4;
                int i11 = WearReplyReceiver.a;
                mj7.s1(k5Var2.a).b4((TLRPC.Chat) obj3, true);
                WearReplyReceiver.a(k5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ vg7(mj7 mj7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, uo6 uo6Var, int i, long j2) {
        this.e = mj7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = uo6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ vg7(rga rgaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, bb7 bb7Var) {
        this.e = rgaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = bb7Var;
    }

    public /* synthetic */ vg7(vhb vhbVar, nhb nhbVar, ohb ohbVar, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = vhbVar;
        this.f = nhbVar;
        this.h = ohbVar;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public /* synthetic */ vg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ vg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
