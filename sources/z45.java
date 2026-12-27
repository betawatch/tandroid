// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ z45(h1e h1eVar, long j, ArrayList arrayList, long j2, e60 e60Var) {
        this.a = (byte) 8;
        this.d = h1eVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = e60Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [org.telegram.tgnet.TLRPC$TL_inputStorePaymentStarsGiveaway] */
    /* JADX WARN: Type inference failed for: r10v4, types: [org.telegram.tgnet.TLRPC$InputStorePaymentPurpose] */
    /* JADX WARN: Type inference failed for: r10v5, types: [org.telegram.tgnet.TLRPC$TL_inputStorePaymentPremiumGiveaway] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? tL_inputStorePaymentStarsGiveaway;
        byte b = 2;
        switch (this.a) {
            case 0:
                g55 g55Var = (g55) this.d;
                y00 y00Var = (y00) this.e;
                long j = this.b;
                h10 h10Var = (h10) this.f;
                long j2 = this.c;
                if (tfb.v(g55Var.currentAccount, false).e) {
                    g55Var.k(j, h10Var, j2, y00Var);
                    return;
                } else {
                    y00Var.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                }
            case 1:
                h1e h1eVar = (h1e) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    tL_forumTopic.totalMessagesCount = messages_messages.count;
                    h1eVar.getMessagesStorage().m2(j3, tL_forumTopic, 16);
                    if (messages_messages.count == 0 && h1eVar.getMessagesController().F2(j3)) {
                        ms7 messagesStorage = h1eVar.getMessagesStorage();
                        messagesStorage.a.b(new pq7(messagesStorage, j3, j4, (byte) 2));
                        h1eVar.t(-j3, j4);
                    }
                    q28.f(h1eVar.currentAccount).k(q28.z5, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                vq0 vq0Var = (vq0) this.d;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) this.e;
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = jq0.n(vq0Var.g2);
                int i = vq0Var.d2;
                int i2 = zd8.w;
                boolean z = i == 1;
                vq0Var.k2.b(true);
                ArrayList arrayList = vq0Var.W1;
                ArrayList arrayList2 = vq0Var.Y1;
                TLRPC.Chat chat = vq0Var.V1;
                boolean z2 = vq0Var.r2;
                boolean z3 = vq0Var.q2;
                int i3 = prepaidGiveaway.quantity;
                String str = vq0Var.p2;
                rq0 rq0Var = new rq0(vq0Var, tL_prepaidStarsGiveaway, j5, j6, prepaidGiveaway);
                oq0 oq0Var = new oq0(vq0Var, (byte) 6);
                wp7 w1 = wp7.w1(aee.w0);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aee.w0);
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                    tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z;
                    tL_inputStorePaymentStarsGiveaway.winners_are_visible = z2;
                    tL_inputStorePaymentStarsGiveaway.prize_description = str;
                    tL_inputStorePaymentStarsGiveaway.until_date = n;
                    int i4 = tL_inputStorePaymentStarsGiveaway.flags;
                    tL_inputStorePaymentStarsGiveaway.flags = i4 | 6;
                    if (z3) {
                        tL_inputStorePaymentStarsGiveaway.flags = i4 | 22;
                    }
                    tL_inputStorePaymentStarsGiveaway.random_id = System.currentTimeMillis();
                    tL_inputStorePaymentStarsGiveaway.additional_peers = new ArrayList<>();
                    tL_inputStorePaymentStarsGiveaway.boost_peer = w1.n1(-chat.id);
                    tL_inputStorePaymentStarsGiveaway.currency = "";
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj)).iso2);
                    }
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList.get(i6);
                        i6++;
                        TLObject tLObject2 = (TLObject) obj2;
                        if (tLObject2 instanceof TLRPC.Chat) {
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(w1.n1(-((TLRPC.Chat) tLObject2).id));
                        }
                    }
                } else {
                    if (!(prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway)) {
                        return;
                    }
                    tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                    tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z;
                    tL_inputStorePaymentStarsGiveaway.winners_are_visible = z2;
                    tL_inputStorePaymentStarsGiveaway.prize_description = str;
                    tL_inputStorePaymentStarsGiveaway.until_date = n;
                    int i7 = tL_inputStorePaymentStarsGiveaway.flags;
                    tL_inputStorePaymentStarsGiveaway.flags = i7 | 6;
                    if (z3) {
                        tL_inputStorePaymentStarsGiveaway.flags = i7 | 22;
                    }
                    tL_inputStorePaymentStarsGiveaway.random_id = System.currentTimeMillis();
                    tL_inputStorePaymentStarsGiveaway.additional_peers = new ArrayList<>();
                    tL_inputStorePaymentStarsGiveaway.boost_peer = w1.n1(-chat.id);
                    tL_inputStorePaymentStarsGiveaway.currency = "";
                    tL_inputStorePaymentStarsGiveaway.stars = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
                    tL_inputStorePaymentStarsGiveaway.users = prepaidGiveaway.quantity;
                    int size3 = arrayList2.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        Object obj3 = arrayList2.get(i8);
                        i8++;
                        tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj3)).iso2);
                    }
                    int size4 = arrayList.size();
                    int i9 = 0;
                    while (i9 < size4) {
                        Object obj4 = arrayList.get(i9);
                        i9++;
                        TLObject tLObject3 = (TLObject) obj4;
                        if (tLObject3 instanceof TLRPC.Chat) {
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(w1.n1(-((TLRPC.Chat) tLObject3).id));
                        }
                    }
                }
                kdd kddVar = new kdd();
                kddVar.giveaway_id = prepaidGiveaway.id;
                kddVar.peer = w1.n1(-chat.id);
                kddVar.purpose = tL_inputStorePaymentStarsGiveaway;
                connectionsManager.sendRequest(kddVar, new aq0((ege) oq0Var, w1, (ege) rq0Var, b));
                return;
            case 3:
                w66 w66Var = (w66) this.d;
                long j7 = this.b;
                long j8 = this.c;
                qx1 qx1Var = (qx1) this.e;
                bqd bqdVar = (bqd) this.f;
                w66Var.v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                qx1Var.presentFragment(new ob9(bundle, bqdVar));
                return;
            case 4:
                qj4 qj4Var = (qj4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = qj4Var.f(j9, j10, qj4Var.N);
                } catch (Throwable th) {
                    lk4.g(th, true);
                    jArr[0] = 0;
                }
                if (qj4Var.Z == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                ((c57) this.d).getNotificationCenter().k(76, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 6:
                ms7 ms7Var = (ms7) this.d;
                long j11 = this.b;
                long j12 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                ms7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = ms7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j11 + " AND mid = " + j12 + " LIMIT 1", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                                atomicReference.set(TLdeserialize);
                            }
                        }
                        sQLiteCursor.dispose();
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        countDownLatch2.countDown();
                        throw th2;
                    }
                } catch (Exception e) {
                    ms7Var.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
                countDownLatch2.countDown();
                return;
            case 7:
                ((ms7) this.d).Y1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                h1e h1eVar2 = (h1e) this.d;
                long j13 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j14 = this.c;
                e60 e60Var = (e60) this.f;
                h1eVar2.getClass();
                if (z31.a) {
                    w50.q(arrayList3 != null ? arrayList3.size() : 0, g09.o(j13, "loaded from cache ", " topics_count="));
                }
                h1eVar2.v(j13, arrayList3, null, true, 0, -1);
                h1eVar2.z(j13, true);
                if (h1eVar2.g(j13, j14) != null) {
                    e60Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new TLRPC.TL_forumTopic().id = (int) j14;
                h1eVar2.w(j13, arrayList4, e60Var);
                return;
        }
    }

    public /* synthetic */ z45(g55 g55Var, y00 y00Var, long j, h10 h10Var, long j2) {
        this.a = (byte) 0;
        this.d = g55Var;
        this.e = y00Var;
        this.b = j;
        this.f = h10Var;
        this.c = j2;
    }

    public /* synthetic */ z45(c57 c57Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 5;
        this.d = c57Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public /* synthetic */ z45(qj4 qj4Var, long[] jArr, long j, long j2, CountDownLatch countDownLatch) {
        this.a = (byte) 4;
        this.d = qj4Var;
        this.e = jArr;
        this.b = j;
        this.c = j2;
        this.f = countDownLatch;
    }

    public /* synthetic */ z45(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ z45(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
