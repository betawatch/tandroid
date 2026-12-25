// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ynb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uob b;

    public /* synthetic */ ynb(uob uobVar, byte b) {
        this.a = b;
        this.b = uobVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final uob uobVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() { // from class: aob
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        uob uobVar2 = uobVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = uobVar2.L;
                                int i = uobVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    cq7.w1(i).p4(tL_contacts_blocked.users, false);
                                    cq7.w1(i).i4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(im3.n(tL_peerBlocked.peer_id)));
                                    }
                                    uobVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    uobVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    cq7.w1(i).p4(tL_contacts_blockedSlice.users, false);
                                    cq7.w1(i).i4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(im3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    uobVar2.N = tL_contacts_blockedSlice.count;
                                    uobVar2.O = hashSet.size() >= uobVar2.N;
                                }
                                v28.f(i).k(v28.d3, new Object[0]);
                                uobVar2.P = false;
                                uobVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = uobVar2.a;
                                ArrayList arrayList3 = uobVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    cq7.w1(i4).i4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(cq7.p1(chat));
                                    }
                                }
                                uobVar2.U = false;
                                uobVar2.V = true;
                                v28.f(i4).k(v28.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                cn.g3(new Runnable() { // from class: aob
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        uob uobVar2 = uobVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = uobVar2.L;
                                int i = uobVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    cq7.w1(i).p4(tL_contacts_blocked.users, false);
                                    cq7.w1(i).i4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(im3.n(tL_peerBlocked.peer_id)));
                                    }
                                    uobVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    uobVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    cq7.w1(i).p4(tL_contacts_blockedSlice.users, false);
                                    cq7.w1(i).i4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(im3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    uobVar2.N = tL_contacts_blockedSlice.count;
                                    uobVar2.O = hashSet.size() >= uobVar2.N;
                                }
                                v28.f(i).k(v28.d3, new Object[0]);
                                uobVar2.P = false;
                                uobVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = uobVar2.a;
                                ArrayList arrayList3 = uobVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    cq7.w1(i4).i4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(cq7.p1(chat));
                                    }
                                }
                                uobVar2.U = false;
                                uobVar2.V = true;
                                v28.f(i4).k(v28.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                uobVar.getClass();
                cn.g3(new xnb(uobVar, b3));
                break;
            case 3:
                uobVar.getClass();
                if (tL_error == null) {
                    cn.g3(new xnb(uobVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    cq7.w1(uobVar.a).d4(updates.updates, updates.users, updates.chats, false, updates.date);
                    cn.g3(new xnb(uobVar, b2));
                    break;
                }
                break;
            default:
                cn.g3(new pxa((Object) uobVar, (Object) tLObject, (Object) tL_error, (byte) 28));
                break;
        }
    }
}
