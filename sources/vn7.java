// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vn7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ jw2 c;

    public vn7(jw2 jw2Var, wa3 wa3Var, Executor executor) {
        this.c = jw2Var;
        this.a = new WeakReference(wa3Var);
        this.b = executor;
    }
}
