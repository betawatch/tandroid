// default package

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class y37 extends bg0 {
    public static final y37[] b = new y37[4];
    public final LongSparseArray a;

    public y37(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static y37 a(int i) {
        y37 y37Var;
        y37[] y37VarArr = b;
        y37 y37Var2 = y37VarArr[i];
        if (y37Var2 != null) {
            return y37Var2;
        }
        synchronized (y37.class) {
            y37Var = y37VarArr[i];
            if (y37Var == null) {
                y37Var = new y37(i);
                y37VarArr[i] = y37Var;
            }
        }
        return y37Var;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -z77.B1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().P1(N0, false);
            or7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(or7.T, N0, 0, bool, bool);
        }
    }
}
