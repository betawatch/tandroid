// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wcf extends scf {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ scf n;
    public final /* synthetic */ hbf r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wcf(hbf hbfVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, scf scfVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = scfVar;
        this.r = hbfVar;
    }

    @Override // scf
    public final void b() {
        synchronized (this.r.f) {
            hbf hbfVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            hbfVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new x5b(hbfVar, taskCompletionSource, (byte) 10));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            hbf.b(this.r, this.n);
        }
    }
}
