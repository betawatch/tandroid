// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class wmf {
    public static final wmf d = new wmf();
    public final Runnable a;
    public final Executor b;
    public wmf c;

    public wmf() {
        this.a = null;
        this.b = null;
    }

    public wmf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
