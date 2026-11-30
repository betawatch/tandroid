// default package

import android.util.LongSparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y17 extends rf0 {
    public static final y17[] b = new y17[4];
    public final LongSparseArray a;

    public y17(int i) {
        super(i);
        this.a = new LongSparseArray();
    }

    public static y17 a(int i) {
        y17 y17Var;
        y17[] y17VarArr = b;
        y17 y17Var2 = y17VarArr[i];
        if (y17Var2 != null) {
            return y17Var2;
        }
        synchronized (y17.class) {
            y17Var = y17VarArr[i];
            if (y17Var == null) {
                y17Var = new y17(i);
                y17VarArr[i] = y17Var;
            }
        }
        return y17Var;
    }

    public final void b(TL_update.TL_updatePendingJoinRequests tL_updatePendingJoinRequests) {
        long j = -y57.B1(tL_updatePendingJoinRequests.peer);
        this.a.put(j, null);
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            N0.requests_pending = tL_updatePendingJoinRequests.requests_pending;
            N0.recent_requesters = tL_updatePendingJoinRequests.recent_requesters;
            N0.flags |= 131072;
            getMessagesStorage().P1(N0, false);
            ep7 notificationCenter = getNotificationCenter();
            Boolean bool = Boolean.FALSE;
            notificationCenter.k(ep7.T, N0, 0, bool, bool);
        }
    }
}
