// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class xm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ TLRPC.TL_messages_peerDialogs f;
    public final /* synthetic */ mv6 h;
    public final /* synthetic */ TLRPC.TL_messages_dialogs n;

    public /* synthetic */ xm7(pq7 pq7Var, int i, ArrayList arrayList, boolean z, TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs, mv6 mv6Var, TLRPC.TL_messages_dialogs tL_messages_dialogs, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = tL_messages_peerDialogs;
        this.h = mv6Var;
        this.n = tL_messages_dialogs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0162  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3;
        switch (this.a) {
            case 0:
                cn.g3(new xm7(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1));
                break;
            default:
                pq7 pq7Var = this.b;
                ArrayList arrayList3 = pq7Var.y;
                mv6 mv6Var = pq7Var.W;
                SparseIntArray sparseIntArray = pq7Var.m2;
                int i4 = this.c;
                sparseIntArray.delete(i4);
                ArrayList arrayList4 = this.d;
                pq7Var.n(arrayList4);
                ArrayList X0 = pq7Var.X0(i4);
                int i5 = 0;
                int i6 = 0;
                boolean z2 = false;
                int i7 = this.e;
                while (i5 < X0.size()) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) X0.get(i5);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder)) {
                        if (km3.B(dialog.id)) {
                            if (i7 < arrayList4.size()) {
                                arrayList4.add(i7, dialog);
                            } else {
                                arrayList4.add(dialog);
                            }
                            i7++;
                        } else if (dialog.pinned) {
                            i6 = Math.max(dialog.pinnedNum, i6);
                            dialog.pinned = false;
                            dialog.pinnedNum = 0;
                            i7++;
                            z2 = true;
                        } else if (dialog.id != pq7Var.x2) {
                            ArrayList arrayList5 = new ArrayList();
                            if (arrayList4.isEmpty()) {
                                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = this.f;
                                pq7Var.o4(tL_messages_peerDialogs.users, false);
                                pq7Var.h4(tL_messages_peerDialogs.chats, false);
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                int size = arrayList4.size();
                                int i8 = 0;
                                z = false;
                                ArrayList arrayList8 = arrayList4;
                                while (i8 < size) {
                                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList8.get(i8);
                                    dialog2.pinnedNum = (size - i8) + i6;
                                    ArrayList arrayList9 = arrayList7;
                                    arrayList5.add(Long.valueOf(dialog2.id));
                                    TLRPC.Dialog dialog3 = (TLRPC.Dialog) mv6Var.f(dialog2.id);
                                    if (dialog3 != null) {
                                        dialog3.pinned = true;
                                        dialog3.pinnedNum = dialog2.pinnedNum;
                                        arrayList6.add(Long.valueOf(dialog2.id));
                                        arrayList7 = arrayList9;
                                        arrayList7.add(Integer.valueOf(dialog2.pinnedNum));
                                        arrayList = arrayList8;
                                        i = size;
                                        i2 = i8;
                                    } else {
                                        i = size;
                                        arrayList7 = arrayList9;
                                        i2 = i8;
                                        mv6Var.k(dialog2.id, dialog2);
                                        ArrayList arrayList10 = (ArrayList) this.h.f(dialog2.id);
                                        pq7Var.X.k(dialog2.id, arrayList10);
                                        if (arrayList10 != null) {
                                            int i9 = 0;
                                            arrayList8 = arrayList8;
                                            while (i9 < arrayList10.size()) {
                                                fi7 fi7Var = (fi7) arrayList10.get(i9);
                                                if (fi7Var != null) {
                                                    i3 = i9;
                                                    if (fi7Var.k.peer_id.channel_id == 0) {
                                                        pq7Var.a0.put(fi7Var.i1(), fi7Var);
                                                        pq7Var.R = Math.min(pq7Var.R, fi7Var.k.date);
                                                        long j = fi7Var.k.random_id;
                                                        if (j != 0) {
                                                            arrayList2 = arrayList8;
                                                            pq7Var.Y.k(j, fi7Var);
                                                        }
                                                    }
                                                    arrayList2 = arrayList8;
                                                } else {
                                                    arrayList2 = arrayList8;
                                                    i3 = i9;
                                                }
                                                i9 = i3 + 1;
                                                arrayList8 = arrayList2;
                                            }
                                        }
                                        arrayList = arrayList8;
                                        pq7Var.o4.d(dialog2.id);
                                        z = true;
                                    }
                                    i8 = i2 + 1;
                                    size = i;
                                    arrayList8 = arrayList;
                                    z2 = true;
                                }
                                et7 messagesStorage = pq7Var.getMessagesStorage();
                                messagesStorage.a.b(new mr7(messagesStorage, arrayList6, arrayList7, (byte) 1));
                            } else {
                                z = false;
                            }
                            if (z2) {
                                if (z) {
                                    arrayList3.clear();
                                    int m = mv6Var.m();
                                    for (int i10 = 0; i10 < m; i10++) {
                                        TLRPC.Dialog dialog4 = (TLRPC.Dialog) mv6Var.n(i10);
                                        if (pq7Var.z0.h(dialog4.id) < 0) {
                                            arrayList3.add(dialog4);
                                        }
                                    }
                                }
                                pq7Var.m5(null);
                                pq7Var.getNotificationCenter().k(3, new Object[0]);
                            }
                            et7 messagesStorage2 = pq7Var.getMessagesStorage();
                            messagesStorage2.a.b(new pr7(messagesStorage2, arrayList5, i4));
                            pq7Var.getMessagesStorage().h1(this.n, 1);
                            pq7Var.getUserConfig().x(i4, true);
                            pq7Var.getUserConfig().u(false);
                            break;
                        }
                    }
                    i5++;
                    i7 = i7;
                }
                ArrayList arrayList52 = new ArrayList();
                if (arrayList4.isEmpty()) {
                }
                if (z2) {
                }
                et7 messagesStorage22 = pq7Var.getMessagesStorage();
                messagesStorage22.a.b(new pr7(messagesStorage22, arrayList52, i4));
                pq7Var.getMessagesStorage().h1(this.n, 1);
                pq7Var.getUserConfig().x(i4, true);
                pq7Var.getUserConfig().u(false);
        }
    }
}
