// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yva extends np4 {
    public final wva a;
    public final xva b;
    public float c = 1.0f;

    public yva(wva wvaVar, xva xvaVar) {
        this.a = wvaVar;
        this.b = xvaVar;
    }

    @Override // np4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // np4
    public final void b(Object obj, float f) {
        this.b.c(obj, f / this.c);
    }
}
