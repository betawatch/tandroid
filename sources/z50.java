// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z50 extends Exception {
    public final int a;
    public final boolean b;
    public final dt4 c;

    public z50(int i, dt4 dt4Var, boolean z) {
        super(emb.j(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = dt4Var;
    }
}
