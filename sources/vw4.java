// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vw4 implements g4b {
    public final TaskCompletionSource a;

    public vw4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // g4b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // g4b
    public final boolean b(ia0 ia0Var) {
        int i = ia0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(ia0Var.a);
        return true;
    }
}
