// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class x74 extends y74 {
    public final p5c c;

    public x74(long j, p5c p5cVar) {
        super(j);
        this.c = p5cVar;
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
