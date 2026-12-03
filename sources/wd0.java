// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class wd0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(wd0.class, "notCompletedCount$volatile");
    public final sf3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public wd0(sf3[] sf3VarArr) {
        this.a = sf3VarArr;
        this.notCompletedCount$volatile = sf3VarArr.length;
    }
}
