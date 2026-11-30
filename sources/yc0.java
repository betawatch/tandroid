// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yc0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(yc0.class, "notCompletedCount$volatile");
    public final de3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public yc0(de3[] de3VarArr) {
        this.a = de3VarArr;
        this.notCompletedCount$volatile = de3VarArr.length;
    }
}
