// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y8h implements t7h {
    public final df6 a;
    public final m6h b;

    public y8h(Context context, m6h m6hVar) {
        this.b = m6hVar;
        m81 m81Var = m81.e;
        g8e.b(context);
        e8e c = g8e.a().c(m81Var);
        if (m81.d.contains(new ka4("json"))) {
            new df6(new o8h(c, (byte) 0));
        }
        this.a = new df6(new o8h(c, (byte) 1));
    }

    @Override // t7h
    public final void a(rz rzVar) {
        this.b.getClass();
        ((f8e) this.a.get()).a(rzVar.b ? hc0.a(rzVar.k()) : new hc0(null, rzVar.k(), q29.b, null), new mvd((byte) 8));
    }
}
