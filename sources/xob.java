// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xob implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ upb b;

    public /* synthetic */ xob(upb upbVar, byte b) {
        this.a = b;
        this.b = upbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final upb upbVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() { // from class: zob
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        upb upbVar2 = upbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = upbVar2.L;
                                int i = upbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    pq7.v1(i).o4(tL_contacts_blocked.users, false);
                                    pq7.v1(i).h4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(km3.n(tL_peerBlocked.peer_id)));
                                    }
                                    upbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    upbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    pq7.v1(i).o4(tL_contacts_blockedSlice.users, false);
                                    pq7.v1(i).h4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(km3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    upbVar2.N = tL_contacts_blockedSlice.count;
                                    upbVar2.O = hashSet.size() >= upbVar2.N;
                                }
                                j38.f(i).k(j38.d3, new Object[0]);
                                upbVar2.P = false;
                                upbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = upbVar2.a;
                                ArrayList arrayList3 = upbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    pq7.v1(i4).h4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(pq7.o1(chat));
                                    }
                                }
                                upbVar2.U = false;
                                upbVar2.V = true;
                                j38.f(i4).k(j38.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                cn.g3(new Runnable() { // from class: zob
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        upb upbVar2 = upbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = upbVar2.L;
                                int i = upbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    pq7.v1(i).o4(tL_contacts_blocked.users, false);
                                    pq7.v1(i).h4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(km3.n(tL_peerBlocked.peer_id)));
                                    }
                                    upbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    upbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    pq7.v1(i).o4(tL_contacts_blockedSlice.users, false);
                                    pq7.v1(i).h4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(km3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    upbVar2.N = tL_contacts_blockedSlice.count;
                                    upbVar2.O = hashSet.size() >= upbVar2.N;
                                }
                                j38.f(i).k(j38.d3, new Object[0]);
                                upbVar2.P = false;
                                upbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = upbVar2.a;
                                ArrayList arrayList3 = upbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    pq7.v1(i4).h4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(pq7.o1(chat));
                                    }
                                }
                                upbVar2.U = false;
                                upbVar2.V = true;
                                j38.f(i4).k(j38.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                upbVar.getClass();
                cn.g3(new wob(upbVar, b3));
                break;
            case 3:
                upbVar.getClass();
                if (tL_error == null) {
                    cn.g3(new wob(upbVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    pq7.v1(upbVar.a).c4(updates.updates, updates.users, updates.chats, false, updates.date);
                    cn.g3(new wob(upbVar, b2));
                    break;
                }
                break;
            default:
                cn.g3(new sta((Object) upbVar, (Object) tLObject, (Object) tL_error, (byte) 29));
                break;
        }
    }
}
