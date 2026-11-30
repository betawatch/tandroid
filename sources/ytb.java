// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ytb implements fub {
    public boolean a;
    public final /* synthetic */ cv1 b;

    public ytb(cv1 cv1Var, boolean z) {
        this.b = cv1Var;
        this.a = z;
    }

    @Override // fub
    public final boolean a() {
        return this.a;
    }

    @Override // fub
    public final boolean s() {
        return true;
    }

    @Override // fub
    public final void w(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        av1 av1Var = this.b.Da;
        av1Var.q(av1Var.f, av1Var.g, z, Boolean.valueOf(z2), false);
    }
}
