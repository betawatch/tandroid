// default package

import android.os.Trace;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class z07 implements i3d {
    public final /* synthetic */ k07 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ c17 c;

    public z07(c17 c17Var, k07 k07Var, int i, long j) {
        this.c = c17Var;
        this.a = k07Var;
        this.b = i;
    }

    @Override // i3d
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override // i3d
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.f(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
