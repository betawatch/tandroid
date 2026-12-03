// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vd0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(vd0.class, "notCompletedCount$volatile");
    public final rf3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public vd0(rf3[] rf3VarArr) {
        this.a = rf3VarArr;
        this.notCompletedCount$volatile = rf3VarArr.length;
    }
}
