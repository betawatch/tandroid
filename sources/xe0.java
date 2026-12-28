// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xe0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(xe0.class, "notCompletedCount$volatile");
    public final ch3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public xe0(ch3[] ch3VarArr) {
        this.a = ch3VarArr;
        this.notCompletedCount$volatile = ch3VarArr.length;
    }
}
