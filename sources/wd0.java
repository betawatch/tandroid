// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wd0 extends ex5 {
    public static final /* synthetic */ long n = fy.a.objectFieldOffset(wd0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final xb1 e;
    public lq3 f;
    public final /* synthetic */ yd0 h;

    public wd0(yd0 yd0Var, xb1 xb1Var) {
        this.h = yd0Var;
        this.e = xb1Var;
    }

    @Override // ex5
    public final void l(Throwable th) {
        xb1 xb1Var = this.e;
        if (th != null) {
            ky5 E = xb1Var.E(new er2(th, false), null);
            if (E != null) {
                xb1Var.e(E);
                xd0 xd0Var = (xd0) fy.a.getObjectVolatile(this, n);
                if (xd0Var != null) {
                    xd0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = yd0.b;
        yd0 yd0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(yd0Var) == 0) {
            bf3[] bf3VarArr = yd0Var.a;
            ArrayList arrayList = new ArrayList(bf3VarArr.length);
            for (bf3 bf3Var : bf3VarArr) {
                arrayList.add(bf3Var.getCompleted());
            }
            xb1Var.resumeWith(arrayList);
        }
    }
}
