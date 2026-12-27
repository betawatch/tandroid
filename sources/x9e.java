// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x9e implements a6b {
    public int a;
    public boolean b;
    public final /* synthetic */ y9e c;

    public x9e(y9e y9eVar) {
        this.c = y9eVar;
    }

    @Override // a6b
    public final void Q(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > an.M(20.0f)) {
            y9e y9eVar = this.c;
            if (y9eVar.b0) {
                return;
            }
            y9eVar.i0.s0 = false;
            y9eVar.b0 = true;
        }
    }
}
