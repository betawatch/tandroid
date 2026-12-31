// default package

import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class yb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ ynd f;
    public final /* synthetic */ bm6 h;
    public final /* synthetic */ gmd n;

    public /* synthetic */ yb7(gg7 gg7Var, int i, ArrayList arrayList, boolean z, ynd yndVar, bm6 bm6Var, gmd gmdVar, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = i;
        this.d = arrayList;
        this.e = z;
        this.f = yndVar;
        this.h = bm6Var;
        this.n = gmdVar;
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
                pm.h3(new yb7(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1));
                break;
            default:
                gg7 gg7Var = this.b;
                ArrayList arrayList3 = gg7Var.y;
                bm6 bm6Var = gg7Var.W;
                SparseIntArray sparseIntArray = gg7Var.m2;
                int i4 = this.c;
                sparseIntArray.delete(i4);
                ArrayList arrayList4 = this.d;
                gg7Var.n(arrayList4);
                ArrayList Y0 = gg7Var.Y0(i4);
                int i5 = 0;
                int i6 = 0;
                boolean z2 = false;
                int i7 = this.e;
                while (i5 < Y0.size()) {
                    qub qubVar = (qub) Y0.get(i5);
                    if (!(qubVar instanceof gvb)) {
                        if (nth.B(qubVar.id)) {
                            if (i7 < arrayList4.size()) {
                                arrayList4.add(i7, qubVar);
                            } else {
                                arrayList4.add(qubVar);
                            }
                            i7++;
                        } else if (qubVar.pinned) {
                            i6 = Math.max(qubVar.pinnedNum, i6);
                            qubVar.pinned = false;
                            qubVar.pinnedNum = 0;
                            i7++;
                            z2 = true;
                        } else if (qubVar.id != gg7Var.x2) {
                            ArrayList arrayList5 = new ArrayList();
                            if (arrayList4.isEmpty()) {
                                ynd yndVar = this.f;
                                gg7Var.o4(yndVar.users, false);
                                gg7Var.h4(yndVar.chats, false);
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                int size = arrayList4.size();
                                int i8 = 0;
                                z = false;
                                ArrayList arrayList8 = arrayList4;
                                while (i8 < size) {
                                    qub qubVar2 = (qub) arrayList8.get(i8);
                                    qubVar2.pinnedNum = (size - i8) + i6;
                                    ArrayList arrayList9 = arrayList7;
                                    arrayList5.add(Long.valueOf(qubVar2.id));
                                    qub qubVar3 = (qub) bm6Var.f(qubVar2.id);
                                    if (qubVar3 != null) {
                                        qubVar3.pinned = true;
                                        qubVar3.pinnedNum = qubVar2.pinnedNum;
                                        arrayList6.add(Long.valueOf(qubVar2.id));
                                        arrayList7 = arrayList9;
                                        arrayList7.add(Integer.valueOf(qubVar2.pinnedNum));
                                        arrayList = arrayList8;
                                        i = size;
                                        i2 = i8;
                                    } else {
                                        i = size;
                                        arrayList7 = arrayList9;
                                        i2 = i8;
                                        bm6Var.k(qubVar2.id, qubVar2);
                                        ArrayList arrayList10 = (ArrayList) this.h.f(qubVar2.id);
                                        gg7Var.X.k(qubVar2.id, arrayList10);
                                        if (arrayList10 != null) {
                                            int i9 = 0;
                                            arrayList8 = arrayList8;
                                            while (i9 < arrayList10.size()) {
                                                z77 z77Var = (z77) arrayList10.get(i9);
                                                if (z77Var != null) {
                                                    i3 = i9;
                                                    if (z77Var.k.peer_id.channel_id == 0) {
                                                        gg7Var.a0.put(z77Var.j1(), z77Var);
                                                        gg7Var.R = Math.min(gg7Var.R, z77Var.k.date);
                                                        long j = z77Var.k.random_id;
                                                        if (j != 0) {
                                                            arrayList2 = arrayList8;
                                                            gg7Var.Y.k(j, z77Var);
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
                                        gg7Var.o4.f(qubVar2.id);
                                        z = true;
                                    }
                                    i8 = i2 + 1;
                                    size = i;
                                    arrayList8 = arrayList;
                                    z2 = true;
                                }
                                wi7 messagesStorage = gg7Var.getMessagesStorage();
                                messagesStorage.a.b(new ch7(messagesStorage, arrayList6, arrayList7, (byte) 1));
                            } else {
                                z = false;
                            }
                            if (z2) {
                                if (z) {
                                    arrayList3.clear();
                                    int m = bm6Var.m();
                                    for (int i10 = 0; i10 < m; i10++) {
                                        qub qubVar4 = (qub) bm6Var.n(i10);
                                        if (gg7Var.z0.h(qubVar4.id) < 0) {
                                            arrayList3.add(qubVar4);
                                        }
                                    }
                                }
                                gg7Var.m5(null);
                                gg7Var.getNotificationCenter().k(3, new Object[0]);
                            }
                            wi7 messagesStorage2 = gg7Var.getMessagesStorage();
                            messagesStorage2.a.b(new fh7(messagesStorage2, arrayList5, i4));
                            gg7Var.getMessagesStorage().j1(this.n, 1);
                            gg7Var.getUserConfig().x(i4, true);
                            gg7Var.getUserConfig().u(false);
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
                wi7 messagesStorage22 = gg7Var.getMessagesStorage();
                messagesStorage22.a.b(new fh7(messagesStorage22, arrayList52, i4));
                gg7Var.getMessagesStorage().j1(this.n, 1);
                gg7Var.getUserConfig().x(i4, true);
                gg7Var.getUserConfig().u(false);
        }
    }
}
