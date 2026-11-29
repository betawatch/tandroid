// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yd0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(yd0.class, "notCompletedCount$volatile");
    public final bf3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public yd0(bf3[] bf3VarArr) {
        this.a = bf3VarArr;
        this.notCompletedCount$volatile = bf3VarArr.length;
    }
}
