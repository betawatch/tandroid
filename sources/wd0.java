// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
