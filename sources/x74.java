// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class x74 extends y74 {
    public final n2c c;

    public x74(long j, n2c n2cVar) {
        super(j);
        this.c = n2cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // y74
    public final String toString() {
        return super.toString() + this.c;
    }
}
