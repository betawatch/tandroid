// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class yeb implements rl4 {
    public final /* synthetic */ qfb a;

    public yeb(qfb qfbVar) {
        this.a = qfbVar;
    }

    @Override // rl4
    public final void setInvert(float f) {
        qfb qfbVar = this.a;
        hl.k3(qfbVar.n, f > 0.5f);
        hl.n3(qfbVar.n, f > 0.5f);
    }

    @Override // rl4
    public final void invalidate() {
    }
}
