// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w30 extends Exception {
    public final int a;
    public final boolean b;
    public final np4 c;

    public w30(int i, np4 np4Var, boolean z) {
        super(jl9.j(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = np4Var;
    }
}
