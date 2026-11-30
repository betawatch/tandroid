// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yc0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(yc0.class, "notCompletedCount$volatile");
    public final ae3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public yc0(ae3[] ae3VarArr) {
        this.a = ae3VarArr;
        this.notCompletedCount$volatile = ae3VarArr.length;
    }
}
