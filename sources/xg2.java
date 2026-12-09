// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xg2 implements ResultCallback {
    public final /* synthetic */ qxb a;
    public final /* synthetic */ sm1 b;

    public xg2(qxb qxbVar, sm1 sm1Var) {
        this.a = qxbVar;
        this.b = sm1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        sm1 sm1Var;
        r14 r14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            sm1Var = this.b;
            if (!hasNext) {
                sm1Var.onComplete(null);
                return;
            }
            r14Var = (r14) it.next();
        } while (!this.a.equals(r14Var.c));
        r14Var.k();
        sm1Var.onComplete(r14Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
