// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w30 extends Exception {
    public final int a;
    public final boolean b;
    public final ip4 c;

    public w30(int i, ip4 ip4Var, boolean z) {
        super(ck9.k(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = ip4Var;
    }
}
