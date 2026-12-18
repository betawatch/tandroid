// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yae extends bdf {
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ fce c;

    public yae(TaskCompletionSource taskCompletionSource, fce fceVar) {
        this.b = taskCompletionSource;
        this.c = fceVar;
    }

    @Override // hif
    public final void t(yve yveVar) {
        amf.a(yveVar.a, null, this.b);
    }

    @Override // hif
    public final void zze() {
        this.c.T();
    }
}
