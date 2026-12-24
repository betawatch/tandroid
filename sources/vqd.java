// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vqd extends uqd {
    @Override // uqd, bsf
    public final boolean b() {
        return (this.a.getSystemBarsAppearance() & 16) != 0;
    }

    @Override // uqd, bsf
    public final boolean c() {
        return (this.a.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // uqd, bsf
    public final void f() {
        this.a.setSystemBarsBehavior(2);
    }
}
