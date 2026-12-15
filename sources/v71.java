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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class v71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v71(py6 py6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = py6Var;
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
                p95 p95Var = (p95) this.d;
                long j = this.b;
                boolean z = this.c;
                bi3 bi3Var = (bi3) this.e;
                p95Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        p95Var.f = null;
                    } catch (Exception e) {
                        p95Var.m(e);
                        r1 = e instanceof n95 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((y85) it.next()).close();
                        }
                    }
                    try {
                        synchronized (p95.g) {
                            try {
                                p95Var.c(j);
                                o95 s = p95Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !p95.i(p95Var.a)) {
                                        throw new n95("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        p95Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, p95Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), p95Var.j(s, (String) entry.getKey(), (y85) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (p95.g) {
                                        p95Var.c(j);
                                        p95Var.w(s, linkedHashMap);
                                        p95Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((y85) it2.next()).close();
                                }
                                p95Var.e(arrayList);
                                bm.f3(new rg7((Object) p95Var, (Object) bi3Var, j, (Object) r1, (byte) 9));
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
                        ((y85) it3.next()).close();
                    }
                    p95Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                jf6 jf6Var = (jf6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (jf6Var.x.d) {
                    zd5 zd5Var = jf6Var.x.a;
                    int i = jf6Var.a;
                    uf5 uf5Var = zd5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = uf5Var.q2;
                        if (peer != null) {
                            uf5Var.g3.a(uf5Var.j1.a, ab7.C1(peer), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    ze2 ze2Var = uf5Var.P2;
                    r1 = ze2Var != null ? (TLRPC.GroupCallParticipant) ze2Var.p.get(i) : null;
                    if (r1 != null) {
                        uf5Var.g3.a(uf5Var.j1.a, ab7.C1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                py6 py6Var = (py6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    py6Var.q0[z3 ? 1 : 0] = j3;
                }
                py6Var.x0[z3 ? 1 : 0] = false;
                py6Var.N0(z3, false);
                return;
            case 4:
                py6 py6Var2 = (py6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    py6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else {
                    if (!(tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified)) {
                        py6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    bm.f3(new ew6(py6Var2, z4, currentTimeMillis, b));
                    py6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                lj7 lj7Var = (lj7) this.d;
                long j5 = this.b;
                to6 to6Var = (to6) this.e;
                boolean z5 = this.c;
                lj7Var.s1.k(j5, to6Var);
                if (z5) {
                    lj7Var.t1.delete(j5);
                    lj7Var.b3(j5, false);
                    lj7Var.getNotificationCenter().k(rv7.w1, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                lj7 lj7Var2 = (lj7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    lj7Var2.d4(arrayList3, false);
                    li7 li7Var = new li7();
                    li7Var.a = z6;
                    li7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        li7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!lj7Var2.getUserConfig().p()) {
                        boolean z7 = o21.a;
                    }
                    lj7Var2.S4.put(Long.valueOf(j6), li7Var);
                    lj7Var2.getNotificationCenter().k(rv7.i3, Long.valueOf(j6));
                    return;
                }
                if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    lj7Var2.k4(arrayList4, false);
                    li7 li7Var2 = new li7();
                    li7Var2.a = z6;
                    li7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        li7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!lj7Var2.getUserConfig().p()) {
                        boolean z8 = o21.a;
                    }
                    lj7Var2.S4.put(Long.valueOf(j6), li7Var2);
                    lj7Var2.getNotificationCenter().k(rv7.i3, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                lj7 lj7Var3 = (lj7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    lj7Var3.getNotificationCenter().k(2, 64);
                }
                lj7Var3.A5(0, j7, arrayList5);
                lj7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((zl7) this.d).getMessagesController().M4(null, (xxb) this.e, this.c, this.b);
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

    public /* synthetic */ v71(byte b, long j, nv7 nv7Var, Object obj, boolean z) {
        this.a = b;
        this.d = nv7Var;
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
