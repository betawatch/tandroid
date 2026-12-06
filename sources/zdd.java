// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zdd extends vdd {
    public final /* synthetic */ TaskCompletionSource h;
    public final /* synthetic */ vdd n;
    public final /* synthetic */ kcd r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zdd(kcd kcdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, vdd vddVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = vddVar;
        this.r = kcdVar;
    }

    @Override // vdd
    public final void b() {
        synchronized (this.r.f) {
            kcd kcdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            kcdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new cxa(kcdVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            kcd.b(this.r, this.n);
        }
    }
}
