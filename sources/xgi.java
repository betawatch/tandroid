// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xgi implements mgi {
    public final d96 a;
    public final ggi b;

    public xgi(Context context, ggi ggiVar) {
        this.b = ggiVar;
        j71 j71Var = j71.e;
        p0f.b(context);
        n0f c = p0f.a().c(j71Var);
        if (j71.d.contains(new v64("json"))) {
            new d96(new l0i(c, (byte) 6));
        }
        this.a = new d96(new l0i(c, (byte) 7));
    }

    @Override // mgi
    public final void a(cz czVar) {
        this.b.getClass();
        ((o0f) this.a.get()).a(czVar.b ? rb0.a(czVar.k()) : new rb0(null, czVar.k(), dv8.b, null), new wte((byte) 7));
    }
}
