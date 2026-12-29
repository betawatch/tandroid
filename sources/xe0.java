// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xe0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(xe0.class, "notCompletedCount$volatile");
    public final dh3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public xe0(dh3[] dh3VarArr) {
        this.a = dh3VarArr;
        this.notCompletedCount$volatile = dh3VarArr.length;
    }
}
