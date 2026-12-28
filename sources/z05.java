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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ z05(tte tteVar, long j, ArrayList arrayList, long j2, p50 p50Var) {
        this.a = (byte) 8;
        this.d = tteVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = p50Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [t8c] */
    /* JADX WARN: Type inference failed for: r10v4, types: [m8c] */
    /* JADX WARN: Type inference failed for: r10v5, types: [q8c] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? t8cVar;
        byte b = 2;
        switch (this.a) {
            case 0:
                g15 g15Var = (g15) this.d;
                j00 j00Var = (j00) this.e;
                long j = this.b;
                s00 s00Var = (s00) this.f;
                long j2 = this.c;
                if (o5b.v(g15Var.currentAccount, false).e) {
                    g15Var.k(j, s00Var, j2, j00Var);
                    return;
                } else {
                    j00Var.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                }
            case 1:
                tte tteVar = (tte) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    pcd pcdVar = (pcd) tLObject;
                    tL_forumTopic.totalMessagesCount = pcdVar.count;
                    tteVar.getMessagesStorage().m2(j3, tL_forumTopic, 16);
                    if (pcdVar.count == 0 && tteVar.getMessagesController().F2(j3)) {
                        xl7 messagesStorage = tteVar.getMessagesStorage();
                        messagesStorage.a.b(new xj7(messagesStorage, j3, j4, (byte) 2));
                        tteVar.t(-j3, j4);
                    }
                    yv7.f(tteVar.currentAccount).k(yv7.z5, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                yp0 yp0Var = (yp0) this.d;
                gkc gkcVar = (gkc) this.e;
                ikc ikcVar = (ikc) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = mp0.n(yp0Var.g2);
                int i = yp0Var.d2;
                int i2 = f78.w;
                boolean z = i == 1;
                yp0Var.k2.b(true);
                ArrayList arrayList = yp0Var.W1;
                ArrayList arrayList2 = yp0Var.Y1;
                tub tubVar = yp0Var.V1;
                boolean z2 = yp0Var.r2;
                boolean z3 = yp0Var.q2;
                int i3 = gkcVar.quantity;
                String str = yp0Var.p2;
                up0 up0Var = new up0(yp0Var, ikcVar, j5, j6, gkcVar);
                rp0 rp0Var = new rp0(yp0Var, (byte) 6);
                gj7 w1 = gj7.w1(b6f.w0);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
                if (gkcVar instanceof hkc) {
                    t8cVar = new q8c();
                    t8cVar.only_new_subscribers = z;
                    t8cVar.winners_are_visible = z2;
                    t8cVar.prize_description = str;
                    t8cVar.until_date = n;
                    int i4 = t8cVar.flags;
                    t8cVar.flags = i4 | 6;
                    if (z3) {
                        t8cVar.flags = i4 | 22;
                    }
                    t8cVar.random_id = System.currentTimeMillis();
                    t8cVar.additional_peers = new ArrayList<>();
                    t8cVar.boost_peer = w1.n1(-tubVar.id);
                    t8cVar.currency = "";
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        t8cVar.countries_iso2.add(((t8d) ((TLObject) obj)).iso2);
                    }
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList.get(i6);
                        i6++;
                        TLObject tLObject2 = (TLObject) obj2;
                        if (tLObject2 instanceof tub) {
                            t8cVar.additional_peers.add(w1.n1(-((tub) tLObject2).id));
                        }
                    }
                } else {
                    if (!(gkcVar instanceof ikc)) {
                        return;
                    }
                    t8cVar = new t8c();
                    t8cVar.only_new_subscribers = z;
                    t8cVar.winners_are_visible = z2;
                    t8cVar.prize_description = str;
                    t8cVar.until_date = n;
                    int i7 = t8cVar.flags;
                    t8cVar.flags = i7 | 6;
                    if (z3) {
                        t8cVar.flags = i7 | 22;
                    }
                    t8cVar.random_id = System.currentTimeMillis();
                    t8cVar.additional_peers = new ArrayList<>();
                    t8cVar.boost_peer = w1.n1(-tubVar.id);
                    t8cVar.currency = "";
                    t8cVar.stars = ((ikc) gkcVar).stars;
                    t8cVar.users = gkcVar.quantity;
                    int size3 = arrayList2.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        Object obj3 = arrayList2.get(i8);
                        i8++;
                        t8cVar.countries_iso2.add(((t8d) ((TLObject) obj3)).iso2);
                    }
                    int size4 = arrayList.size();
                    int i9 = 0;
                    while (i9 < size4) {
                        Object obj4 = arrayList.get(i9);
                        i9++;
                        TLObject tLObject3 = (TLObject) obj4;
                        if (tLObject3 instanceof tub) {
                            t8cVar.additional_peers.add(w1.n1(-((tub) tLObject3).id));
                        }
                    }
                }
                s6e s6eVar = new s6e();
                s6eVar.giveaway_id = gkcVar.id;
                s6eVar.peer = w1.n1(-tubVar.id);
                s6eVar.purpose = t8cVar;
                connectionsManager.sendRequest(s6eVar, new dp0((d8f) rp0Var, w1, (d8f) up0Var, b));
                return;
            case 3:
                g16 g16Var = (g16) this.d;
                long j7 = this.b;
                long j8 = this.c;
                yv1 yv1Var = (yv1) this.e;
                wie wieVar = (wie) this.f;
                g16Var.v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                yv1Var.presentFragment(new r39(bundle, wieVar));
                return;
            case 4:
                zf4 zf4Var = (zf4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = zf4Var.h(j9, j10, zf4Var.M);
                } catch (Throwable th) {
                    tg4.g(th, true);
                    jArr[0] = 0;
                }
                if (zf4Var.X == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                ((sy6) this.d).getNotificationCenter().k(76, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 6:
                xl7 xl7Var = (xl7) this.d;
                long j11 = this.b;
                long j12 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                xl7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = xl7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j11 + " AND mid = " + j12 + " LIMIT 1", new Object[0]);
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
                    xl7Var.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
                countDownLatch2.countDown();
                return;
            case 7:
                ((xl7) this.d).Y1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                tte tteVar2 = (tte) this.d;
                long j13 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j14 = this.c;
                p50 p50Var = (p50) this.f;
                tteVar2.getClass();
                if (y21.a) {
                    h50.q(arrayList3 != null ? arrayList3.size() : 0, vs8.o(j13, "loaded from cache ", " topics_count="));
                }
                tteVar2.v(j13, arrayList3, null, true, 0, -1);
                tteVar2.z(j13, true);
                if (tteVar2.g(j13, j14) != null) {
                    p50Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new TLRPC.TL_forumTopic().id = (int) j14;
                tteVar2.w(j13, arrayList4, p50Var);
                return;
        }
    }

    public /* synthetic */ z05(g15 g15Var, j00 j00Var, long j, s00 s00Var, long j2) {
        this.a = (byte) 0;
        this.d = g15Var;
        this.e = j00Var;
        this.b = j;
        this.f = s00Var;
        this.c = j2;
    }

    public /* synthetic */ z05(sy6 sy6Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 5;
        this.d = sy6Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public /* synthetic */ z05(zf4 zf4Var, long[] jArr, long j, long j2, CountDownLatch countDownLatch) {
        this.a = (byte) 4;
        this.d = zf4Var;
        this.e = jArr;
        this.b = j;
        this.c = j2;
        this.f = countDownLatch;
    }

    public /* synthetic */ z05(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ z05(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
