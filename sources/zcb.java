// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class zcb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vdb b;

    public /* synthetic */ zcb(vdb vdbVar, byte b) {
        this.a = b;
        this.b = vdbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final vdb vdbVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() { // from class: bdb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        vdb vdbVar2 = vdbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = vdbVar2.L;
                                int i = vdbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    qh7.s1(i).k4(tL_contacts_blocked.users, false);
                                    qh7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(ai3.n(tL_peerBlocked.peer_id)));
                                    }
                                    vdbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    vdbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    qh7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    qh7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(ai3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    vdbVar2.N = tL_contacts_blockedSlice.count;
                                    vdbVar2.O = hashSet.size() >= vdbVar2.N;
                                }
                                yt7.f(i).k(yt7.d3, new Object[0]);
                                vdbVar2.P = false;
                                vdbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = vdbVar2.a;
                                ArrayList arrayList3 = vdbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    qh7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(qh7.l1(chat));
                                    }
                                }
                                vdbVar2.U = false;
                                vdbVar2.V = true;
                                yt7.f(i4).k(yt7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                ul.e3(new Runnable() { // from class: bdb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        vdb vdbVar2 = vdbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = vdbVar2.L;
                                int i = vdbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    qh7.s1(i).k4(tL_contacts_blocked.users, false);
                                    qh7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(ai3.n(tL_peerBlocked.peer_id)));
                                    }
                                    vdbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    vdbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    qh7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    qh7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(ai3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    vdbVar2.N = tL_contacts_blockedSlice.count;
                                    vdbVar2.O = hashSet.size() >= vdbVar2.N;
                                }
                                yt7.f(i).k(yt7.d3, new Object[0]);
                                vdbVar2.P = false;
                                vdbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = vdbVar2.a;
                                ArrayList arrayList3 = vdbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    qh7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(qh7.l1(chat));
                                    }
                                }
                                vdbVar2.U = false;
                                vdbVar2.V = true;
                                yt7.f(i4).k(yt7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                vdbVar.getClass();
                ul.e3(new ycb(vdbVar, b3));
                break;
            case 3:
                vdbVar.getClass();
                if (tL_error == null) {
                    ul.e3(new ycb(vdbVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    qh7.s1(vdbVar.a).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    ul.e3(new ycb(vdbVar, b2));
                    break;
                }
                break;
            default:
                ul.e3(new vza((Object) vdbVar, (Object) tLObject, (Object) tL_error, (byte) 16));
                break;
        }
    }
}
