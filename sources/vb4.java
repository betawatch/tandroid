// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vb4 extends wb4 {
    public final evd c;

    public vb4(long j, evd evdVar) {
        super(j);
        this.c = evdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // wb4
    public final String toString() {
        return super.toString() + this.c;
    }
}
