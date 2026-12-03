// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zva implements wy2, tz2 {
    public final wy2 a;
    public final jz2 b;

    public zva(wy2 wy2Var, jz2 jz2Var) {
        this.a = wy2Var;
        this.b = jz2Var;
    }

    @Override // tz2
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.a;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    @Override // wy2
    public final jz2 getContext() {
        return this.b;
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
