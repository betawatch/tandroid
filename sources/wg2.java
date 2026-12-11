// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wg2 implements ResultCallback {
    public final /* synthetic */ mxb a;
    public final /* synthetic */ pm1 b;

    public wg2(mxb mxbVar, pm1 pm1Var) {
        this.a = mxbVar;
        this.b = pm1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        pm1 pm1Var;
        p14 p14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            pm1Var = this.b;
            if (!hasNext) {
                pm1Var.onComplete(null);
                return;
            }
            p14Var = (p14) it.next();
        } while (!this.a.equals(p14Var.c));
        p14Var.k();
        pm1Var.onComplete(p14Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
