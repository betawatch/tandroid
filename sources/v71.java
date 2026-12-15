// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class v71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v71(qy6 qy6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = qy6Var;
        this.e = arrayList;
        this.b = j;
        this.c = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.String] */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((l81) this.d).r0(this.c, this.b, (b81) this.e);
                return;
            case 1:
                q95 q95Var = (q95) this.d;
                long j = this.b;
                boolean z = this.c;
                bi3 bi3Var = (bi3) this.e;
                q95Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        q95Var.f = null;
                    } catch (Exception e) {
                        q95Var.m(e);
                        r1 = e instanceof o95 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((z85) it.next()).close();
                        }
                    }
                    try {
                        synchronized (q95.g) {
                            try {
                                q95Var.c(j);
                                p95 s = q95Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !q95.i(q95Var.a)) {
                                        throw new o95("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        q95Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, q95Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), q95Var.j(s, (String) entry.getKey(), (z85) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (q95.g) {
                                        q95Var.c(j);
                                        q95Var.w(s, linkedHashMap);
                                        q95Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((z85) it2.next()).close();
                                }
                                q95Var.e(arrayList);
                                bm.f3(new sg7((Object) q95Var, (Object) bi3Var, j, (Object) r1, (byte) 9));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    Iterator it3 = linkedHashMap.values().iterator();
                    while (it3.hasNext()) {
                        ((z85) it3.next()).close();
                    }
                    q95Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                kf6 kf6Var = (kf6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (kf6Var.x.d) {
                    ae5 ae5Var = kf6Var.x.a;
                    int i = kf6Var.a;
                    vf5 vf5Var = ae5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = vf5Var.q2;
                        if (peer != null) {
                            vf5Var.g3.a(vf5Var.j1.a, bb7.C1(peer), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    ze2 ze2Var = vf5Var.P2;
                    r1 = ze2Var != null ? (TLRPC.GroupCallParticipant) ze2Var.p.get(i) : null;
                    if (r1 != null) {
                        vf5Var.g3.a(vf5Var.j1.a, bb7.C1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                qy6 qy6Var = (qy6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    qy6Var.q0[z3 ? 1 : 0] = j3;
                }
                qy6Var.x0[z3 ? 1 : 0] = false;
                qy6Var.N0(z3, false);
                return;
            case 4:
                qy6 qy6Var2 = (qy6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    qy6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else {
                    if (!(tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified)) {
                        qy6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    bm.f3(new fw6(qy6Var2, z4, currentTimeMillis, b));
                    qy6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                mj7 mj7Var = (mj7) this.d;
                long j5 = this.b;
                uo6 uo6Var = (uo6) this.e;
                boolean z5 = this.c;
                mj7Var.s1.k(j5, uo6Var);
                if (z5) {
                    mj7Var.t1.delete(j5);
                    mj7Var.b3(j5, false);
                    mj7Var.getNotificationCenter().k(sv7.w1, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                mj7 mj7Var2 = (mj7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    mj7Var2.d4(arrayList3, false);
                    mi7 mi7Var = new mi7();
                    mi7Var.a = z6;
                    mi7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        mi7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!mj7Var2.getUserConfig().p()) {
                        boolean z7 = o21.a;
                    }
                    mj7Var2.S4.put(Long.valueOf(j6), mi7Var);
                    mj7Var2.getNotificationCenter().k(sv7.i3, Long.valueOf(j6));
                    return;
                }
                if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    mj7Var2.k4(arrayList4, false);
                    mi7 mi7Var2 = new mi7();
                    mi7Var2.a = z6;
                    mi7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        mi7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!mj7Var2.getUserConfig().p()) {
                        boolean z8 = o21.a;
                    }
                    mj7Var2.S4.put(Long.valueOf(j6), mi7Var2);
                    mj7Var2.getNotificationCenter().k(sv7.i3, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                mj7 mj7Var3 = (mj7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    mj7Var3.getNotificationCenter().k(2, 64);
                }
                mj7Var3.A5(0, j7, arrayList5);
                mj7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((am7) this.d).getMessagesController().M4(null, (zxb) this.e, this.c, this.b);
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.s7;
                profileActivity.getMessagesController().O1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public /* synthetic */ v71(zg0 zg0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = zg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ v71(byte b, long j, ov7 ov7Var, Object obj, boolean z) {
        this.a = b;
        this.d = ov7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public /* synthetic */ v71(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ v71(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
