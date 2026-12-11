// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wr2 implements dz2 {
    public static final wr2 b = new wr2(0);
    public static final wr2 c = new wr2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ wr2(byte b2) {
        this.a = b2;
    }

    @Override // dz2
    public final qz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return e54.a;
        }
    }

    @Override // dz2
    public final void resumeWith(Object obj) {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void a(Object obj) {
    }
}
