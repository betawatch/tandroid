// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z74 extends a84 {
    public final v2c c;

    public z74(long j, v2c v2cVar) {
        super(j);
        this.c = v2cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // a84
    public final String toString() {
        return super.toString() + this.c;
    }
}
