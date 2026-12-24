// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class wn7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ wn7(g76 g76Var, int i, long j, long j2, g76 g76Var2, yx1 yx1Var, h8c h8cVar) {
        this.e = g76Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = g76Var2;
        this.h = yx1Var;
        this.n = h8cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0430  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        long j2;
        pq7 pq7Var;
        boolean z;
        int i;
        int i2;
        boolean z2;
        fi7 fi7Var;
        TLRPC.Message message;
        ArrayList arrayList;
        boolean z3;
        boolean z4;
        long[] jArr;
        String sb;
        byte b = this.a;
        int i3 = this.b;
        long j3 = this.c;
        long j4 = this.d;
        Object obj = this.n;
        Object obj2 = this.f;
        Object obj3 = this.h;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                byte b2 = 16;
                pq7 pq7Var2 = (pq7) obj4;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                mv6 mv6Var = (mv6) obj;
                ConcurrentHashMap concurrentHashMap = pq7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = pq7Var2.U;
                boolean z5 = updates_channeldifference instanceof TLRPC.TL_updates_channelDifference;
                long j5 = this.c;
                if (z5 || (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceEmpty)) {
                    j = 0;
                    j2 = j5;
                    if (!updates_channeldifference.new_messages.isEmpty()) {
                        mv6 mv6Var2 = new mv6();
                        wz5.T(updates_channeldifference.new_messages);
                        ArrayList arrayList2 = new ArrayList();
                        long j6 = -j2;
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j6));
                        if (num == null) {
                            i = 0;
                            num = Integer.valueOf(pq7Var2.getMessagesStorage().U(j6, false));
                            concurrentHashMap2.put(Long.valueOf(j6), num);
                        } else {
                            i = 0;
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j6));
                        if (num2 == null) {
                            num2 = Integer.valueOf(pq7Var2.getMessagesStorage().U(j6, true));
                            concurrentHashMap.put(Long.valueOf(j6), num2);
                        }
                        int i4 = i;
                        while (i4 < updates_channeldifference.new_messages.size()) {
                            TLRPC.Message message2 = updates_channeldifference.new_messages.get(i4);
                            if (message2 instanceof TLRPC.TL_messageEmpty) {
                                i2 = i4;
                            } else {
                                if (chat == null || !chat.left) {
                                    i2 = i4;
                                    if ((message2.out ? num2 : num).intValue() < message2.id && !(message2.action instanceof TLRPC.TL_messageActionChannelCreate)) {
                                        z2 = true;
                                        message2.unread = z2;
                                        boolean contains = pq7Var2.q0.contains(Long.valueOf(j6));
                                        fi7Var = new fi7(pq7Var2.currentAccount, message2, mv6Var, (mv6) null, contains, contains);
                                        message = fi7Var.k;
                                        if ((message.out || message.from_scheduled) && fi7Var.R4()) {
                                            arrayList2.add(fi7Var);
                                        }
                                        arrayList = (ArrayList) mv6Var2.f(j6);
                                        if (arrayList == null) {
                                            arrayList = yz6.q(mv6Var2, j6);
                                        }
                                        arrayList.add(fi7Var);
                                    }
                                } else {
                                    i2 = i4;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = pq7Var2.q0.contains(Long.valueOf(j6));
                                fi7Var = new fi7(pq7Var2.currentAccount, message2, mv6Var, (mv6) null, contains2, contains2);
                                message = fi7Var.k;
                                if (message.out) {
                                }
                                arrayList2.add(fi7Var);
                                arrayList = (ArrayList) mv6Var2.f(j6);
                                if (arrayList == null) {
                                }
                                arrayList.add(fi7Var);
                            }
                            i4 = i2 + 1;
                        }
                        cn.g3(new mm7(pq7Var2, mv6Var2, (byte) 2));
                        pq7Var2.getMessagesStorage().a.b(new vn7(pq7Var2, arrayList2, updates_channeldifference, (byte) 1));
                    }
                    if (updates_channeldifference.other_updates.isEmpty()) {
                        pq7Var = pq7Var2;
                    } else {
                        pq7Var = pq7Var2;
                        pq7Var.c4(updates_channeldifference.other_updates, updates_channeldifference.users, updates_channeldifference.chats, true, 0);
                    }
                    z = true;
                    pq7Var.U3(1, j2);
                    et7 messagesStorage = pq7Var.getMessagesStorage();
                    messagesStorage.a.b(new hr7(messagesStorage, updates_channeldifference.pts, j2, (byte) 5));
                } else {
                    j = 0;
                    if (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceTooLong) {
                        long j7 = -j5;
                        Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(j7));
                        if (num3 == null) {
                            num3 = Integer.valueOf(pq7Var2.getMessagesStorage().U(j7, false));
                            concurrentHashMap2.put(Long.valueOf(j7), num3);
                        }
                        Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(j7));
                        if (num4 == null) {
                            num4 = Integer.valueOf(pq7Var2.getMessagesStorage().U(j7, true));
                            concurrentHashMap.put(Long.valueOf(j7), num4);
                        }
                        for (int i5 = 0; i5 < updates_channeldifference.messages.size(); i5++) {
                            TLRPC.Message message3 = updates_channeldifference.messages.get(i5);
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
                        et7 messagesStorage2 = pq7Var2.getMessagesStorage();
                        j2 = j5;
                        messagesStorage2.a.b(new m10((Object) messagesStorage2, j5, this.b, updates_channeldifference, (Object) new nl7(pq7Var2, j5, b2), (byte) 7));
                        pq7Var = pq7Var2;
                        z3 = false;
                        pq7Var.V0.e(j2);
                        pq7Var.U0.put(j2, updates_channeldifference.pts);
                        if ((updates_channeldifference.flags & 2) != 0) {
                            pq7Var.v0.put(j2, ((int) (System.currentTimeMillis() / 1000)) + updates_channeldifference.timeout);
                        }
                        if (!updates_channeldifference.isFinal) {
                            pq7Var.J0(j2);
                        }
                        if (g41.a) {
                            tk4.b("received channel difference with pts = " + updates_channeldifference.pts + " channelId = " + j2);
                            tk4.b("new_messages = " + updates_channeldifference.new_messages.size() + " messages = " + updates_channeldifference.messages.size() + " users = " + updates_channeldifference.users.size() + " chats = " + updates_channeldifference.chats.size() + " other updates = " + updates_channeldifference.other_updates.size());
                        }
                        if (j4 != j) {
                            pq7Var.getMessagesStorage().u1(j4);
                        }
                        if (!z3) {
                            cn.g3(new nl7(pq7Var, j2, (byte) 4));
                            break;
                        }
                    } else {
                        j2 = j5;
                        pq7Var = pq7Var2;
                        z = true;
                    }
                }
                z3 = z;
                pq7Var.V0.e(j2);
                pq7Var.U0.put(j2, updates_channeldifference.pts);
                if ((updates_channeldifference.flags & 2) != 0) {
                }
                if (!updates_channeldifference.isFinal) {
                }
                if (g41.a) {
                }
                if (j4 != j) {
                }
                if (!z3) {
                }
                break;
            case 1:
                yx1 yx1Var = (yx1) obj3;
                h8c h8cVar = (h8c) obj;
                ((g76) obj4).v();
                SharedPreferences sharedPreferences = pq7.v1(i3).c4;
                boolean z6 = sharedPreferences.getBoolean("sound_enabled_" + h58.p(j3, j4, false), true);
                boolean z7 = !z6;
                sharedPreferences.edit().putBoolean("sound_enabled_" + h58.p(j3, j4, false), z7).apply();
                ((g76) obj2).v();
                if (d61.a(yx1Var)) {
                    d61.S(z6 ? 1 : 0, h8cVar, yx1Var).j();
                    break;
                }
                break;
            case 2:
                eqa eqaVar = (eqa) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                fi7 fi7Var2 = (fi7) obj;
                et7 messagesStorage3 = eqaVar.getMessagesStorage();
                int i6 = this.b;
                Integer valueOf = Integer.valueOf(i6);
                int i7 = message4.id;
                int i8 = message4.date;
                long j8 = this.c;
                long j9 = this.d;
                messagesStorage3.f2(j8, j9, valueOf, i7, i8, 0, 0);
                eqaVar.getMessagesStorage().n1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                cn.g3(new m10(eqaVar, fi7Var2, message4, j9, i6));
                break;
            case 3:
                qrb qrbVar = (qrb) obj4;
                jrb jrbVar = (jrb) obj2;
                dy2 dy2Var = (dy2) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (jrbVar != null) {
                    dy2Var.a(jrbVar, false);
                    break;
                } else {
                    jrb jrbVar2 = new jrb();
                    jrbVar2.b = Math.max(0L, j3 - 3500);
                    jrbVar2.c = j4 + 3500;
                    long[] jArr2 = {j3};
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        jArr = jArr2;
                        try {
                            jrbVar2.a = qrbVar.d(qrbVar.c, jrbVar2.b, jrbVar2.c, jArr, atomicBoolean);
                        } catch (Throwable th) {
                            th = th;
                            tk4.e("Dictation: captions: can't hear the video", th);
                            jrbVar2.d = jArr[0];
                            StringBuilder sb2 = new StringBuilder("Dictation: captions: chunk ");
                            sb2.append(i3);
                            if (atomicBoolean.get()) {
                            }
                            sb2.append(sb);
                            tk4.b(sb2.toString());
                            dy2Var.a(jrbVar2, atomicBoolean.get());
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        jArr = jArr2;
                    }
                    jrbVar2.d = jArr[0];
                    StringBuilder sb22 = new StringBuilder("Dictation: captions: chunk ");
                    sb22.append(i3);
                    if (atomicBoolean.get()) {
                        StringBuilder sb3 = new StringBuilder(", ");
                        float[] fArr = jrbVar2.a;
                        sb3.append(fArr != null ? fArr.length / 16 : 0);
                        sb3.append(" ms of audio decoded in ");
                        sb3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb3.append(" ms");
                        sb = sb3.toString();
                    } else {
                        sb = " dropped while decoding";
                    }
                    sb22.append(sb);
                    tk4.b(sb22.toString());
                    dy2Var.a(jrbVar2, atomicBoolean.get());
                }
            case 4:
                k5 k5Var = (k5) obj4;
                int i9 = WearReplyReceiver.a;
                pq7.v1(k5Var.a).n4((TLRPC.User) obj2, true, false);
                WearReplyReceiver.a(k5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                k5 k5Var2 = (k5) obj4;
                int i10 = WearReplyReceiver.a;
                pq7.v1(k5Var2.a).f4((TLRPC.Chat) obj3, true);
                WearReplyReceiver.a(k5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ wn7(pq7 pq7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, mv6 mv6Var, int i, long j2) {
        this.e = pq7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = mv6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ wn7(eqa eqaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, fi7 fi7Var) {
        this.e = eqaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = fi7Var;
    }

    public /* synthetic */ wn7(qrb qrbVar, jrb jrbVar, dy2 dy2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = qrbVar;
        this.f = jrbVar;
        this.h = dy2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public /* synthetic */ wn7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ wn7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
