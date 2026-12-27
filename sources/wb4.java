// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wb4 extends xb4 {
    public final rwd c;

    public wb4(long j, rwd rwdVar) {
        super(j);
        this.c = rwdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // xb4
    public final String toString() {
        return super.toString() + this.c;
    }
}
