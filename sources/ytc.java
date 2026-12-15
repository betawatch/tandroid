// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ytc implements Runnable {
    public final /* synthetic */ exb a;

    public ytc(exb exbVar) {
        this.a = exbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.c) {
            this.a.d = null;
        }
    }
}
