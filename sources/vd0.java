// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
