// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
