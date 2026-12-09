// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xr2 implements gz2 {
    public static final xr2 b = new xr2(0);
    public static final xr2 c = new xr2(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ xr2(byte b2) {
        this.a = b2;
    }

    @Override // gz2
    public final tz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return g54.a;
        }
    }

    @Override // gz2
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
