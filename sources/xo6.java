// default package

import android.os.Trace;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xo6 implements yof {
    public final /* synthetic */ io6 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ap6 c;

    public xo6(ap6 ap6Var, io6 io6Var, int i, long j) {
        this.c = ap6Var;
        this.a = io6Var;
        this.b = i;
    }

    @Override // yof
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override // yof
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.e(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
