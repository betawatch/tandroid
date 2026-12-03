// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class zb7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ zb7(ah7 ah7Var, ArrayList arrayList, long j, TLRPC.updates_ChannelDifference updates_channeldifference, TLRPC.Chat chat, bm6 bm6Var, int i, long j2) {
        this.b = ah7Var;
        this.f = arrayList;
        this.c = j;
        this.h = updates_channeldifference;
        this.n = chat;
        this.r = bm6Var;
        this.d = i;
        this.e = j2;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Serializable, java.lang.Runnable[]] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                ah7 ah7Var = this.b;
                boolean[] zArr = (boolean[]) this.f;
                pj7 pj7Var = (pj7) this.h;
                long j = this.c;
                ?? r8 = (Runnable[]) this.n;
                long j2 = this.e;
                int i2 = this.d;
                pg7 pg7Var = (pg7) this.r;
                if (!zArr[0]) {
                    pl.e3(new ye(ah7Var, zArr, pj7Var.P(j), r8, j2, i2, pg7Var, (byte) 3));
                    break;
                }
                break;
            default:
                ah7 ah7Var2 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                long j3 = this.c;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.h;
                TLRPC.Chat chat = (TLRPC.Chat) this.n;
                bm6 bm6Var = (bm6) this.r;
                int i3 = this.d;
                long j4 = this.e;
                if (!arrayList.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        int i4 = i + 1;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        ArrayList arrayList2 = arrayList;
                        long[] d2 = ah7Var2.getMessagesStorage().d2(tL_updateMessageID.random_id, -j3, null, tL_updateMessageID.id, 0, -1, 0);
                        if (d2 != null) {
                            sparseArray.put(tL_updateMessageID.id, d2);
                        }
                        i = i4;
                        arrayList = arrayList2;
                    }
                    if (sparseArray.size() != 0) {
                        pl.e3(new cd7(ah7Var2, sparseArray, (byte) 1));
                    }
                }
                Utilities.d.b(new ge7(ah7Var2, updates_channeldifference, j3, chat, bm6Var, i3, j4));
                break;
        }
    }

    public /* synthetic */ zb7(ah7 ah7Var, boolean[] zArr, pj7 pj7Var, long j, Runnable[] runnableArr, long j2, int i, pg7 pg7Var) {
        this.b = ah7Var;
        this.f = zArr;
        this.h = pj7Var;
        this.c = j;
        this.n = runnableArr;
        this.e = j2;
        this.d = i;
        this.r = pg7Var;
    }
}
