// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zd0 extends vz5 {
    public static final /* synthetic */ long n = wx.a.objectFieldOffset(zd0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final bc1 e;
    public lr3 f;
    public final /* synthetic */ be0 h;

    public zd0(be0 be0Var, bc1 bc1Var) {
        this.h = be0Var;
        this.e = bc1Var;
    }

    @Override // vz5
    public final void l(Throwable th) {
        bc1 bc1Var = this.e;
        if (th != null) {
            xu5 E = bc1Var.E(new tr2(th, false), null);
            if (E != null) {
                bc1Var.e(E);
                ae0 ae0Var = (ae0) wx.a.getObjectVolatile(this, n);
                if (ae0Var != null) {
                    ae0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = be0.b;
        be0 be0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(be0Var) == 0) {
            xf3[] xf3VarArr = be0Var.a;
            ArrayList arrayList = new ArrayList(xf3VarArr.length);
            for (xf3 xf3Var : xf3VarArr) {
                arrayList.add(xf3Var.getCompleted());
            }
            bc1Var.resumeWith(arrayList);
        }
    }
}
