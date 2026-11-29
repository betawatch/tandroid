// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class w8d extends s8d {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ s8d n;
    public final /* synthetic */ h7d r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8d(h7d h7dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, s8d s8dVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = s8dVar;
        this.r = h7dVar;
    }

    @Override // s8d
    public final void b() {
        synchronized (this.r.f) {
            h7d h7dVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            h7dVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new ufb(h7dVar, taskCompletionSource, false, (byte) 8));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            h7d.b(this.r, this.n);
        }
    }
}
