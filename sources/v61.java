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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class v61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v61(nv6 nv6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = nv6Var;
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
                ((l71) this.d).q0(this.c, this.b, (b71) this.e);
                return;
            case 1:
                i65 i65Var = (i65) this.d;
                long j = this.b;
                boolean z = this.c;
                dl3 dl3Var = (dl3) this.e;
                i65Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        i65Var.f = null;
                    } catch (Exception e) {
                        i65Var.m(e);
                        r1 = e instanceof g65 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((r55) it.next()).close();
                        }
                    }
                    try {
                        synchronized (i65.g) {
                            try {
                                i65Var.c(j);
                                h65 s = i65Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !i65.i(i65Var.a)) {
                                        throw new g65("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        i65Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, i65Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), i65Var.j(s, (String) entry.getKey(), (r55) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (i65.g) {
                                        i65Var.c(j);
                                        i65Var.w(s, linkedHashMap);
                                        i65Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((r55) it2.next()).close();
                                }
                                i65Var.e(arrayList);
                                gl.d3(new md7((Object) i65Var, (Object) dl3Var, j, (Object) r1, (byte) 9));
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
                        ((r55) it3.next()).close();
                    }
                    i65Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                xb6 xb6Var = (xb6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (xb6Var.x.d) {
                    na5 na5Var = xb6Var.x.a;
                    int i = xb6Var.a;
                    jc5 jc5Var = na5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = jc5Var.q2;
                        if (peer != null) {
                            jc5Var.g3.a(jc5Var.j1.a, z77.B1(peer), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    yd2 yd2Var = jc5Var.P2;
                    r1 = yd2Var != null ? (TLRPC.GroupCallParticipant) yd2Var.p.get(i) : null;
                    if (r1 != null) {
                        jc5Var.g3.a(jc5Var.j1.a, z77.B1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                nv6 nv6Var = (nv6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    nv6Var.q0[z3 ? 1 : 0] = j3;
                }
                nv6Var.x0[z3 ? 1 : 0] = false;
                nv6Var.N0(z3, false);
                return;
            case 4:
                nv6 nv6Var2 = (nv6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    nv6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else {
                    if (!(tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified)) {
                        nv6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    gl.d3(new ct6(nv6Var2, z4, currentTimeMillis, b));
                    nv6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                fg7 fg7Var = (fg7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z5 = this.c;
                long j5 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    fg7Var.c4(arrayList3, false);
                    hf7 hf7Var = new hf7();
                    hf7Var.a = z5;
                    hf7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        hf7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!fg7Var.getUserConfig().p()) {
                        boolean z6 = r11.a;
                    }
                    fg7Var.O4.put(Long.valueOf(j5), hf7Var);
                    fg7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                }
                if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    fg7Var.j4(arrayList4, false);
                    hf7 hf7Var2 = new hf7();
                    hf7Var2.a = z5;
                    hf7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        hf7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!fg7Var.getUserConfig().p()) {
                        boolean z7 = r11.a;
                    }
                    fg7Var.O4.put(Long.valueOf(j5), hf7Var2);
                    fg7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                fg7 fg7Var2 = (fg7) this.d;
                long j6 = this.b;
                fl6 fl6Var = (fl6) this.e;
                boolean z8 = this.c;
                fg7Var2.q1.k(j6, fl6Var);
                if (z8) {
                    fg7Var2.r1.delete(j6);
                    fg7Var2.b3(j6, false);
                    fg7Var2.getNotificationCenter().k(or7.u1, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                fg7 fg7Var3 = (fg7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    fg7Var3.getNotificationCenter().k(2, 64);
                }
                fg7Var3.z5(0, j7, arrayList5);
                fg7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((vi7) this.d).getMessagesController().L4(null, (zsb) this.e, this.c, this.b);
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.getMessagesController().O1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public /* synthetic */ v61(bg0 bg0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = bg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ v61(byte b, long j, kr7 kr7Var, Object obj, boolean z) {
        this.a = b;
        this.d = kr7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public /* synthetic */ v61(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ v61(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
