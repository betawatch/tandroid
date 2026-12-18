// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wa4 extends xa4 {
    public final ibc c;

    public wa4(long j, ibc ibcVar) {
        super(j);
        this.c = ibcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // xa4
    public final String toString() {
        return super.toString() + this.c;
    }
}
