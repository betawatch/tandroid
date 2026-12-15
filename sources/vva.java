// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vva extends to4 {
    public final tva a;
    public final uva b;
    public float c = 1.0f;

    public vva(tva tvaVar, uva uvaVar) {
        this.a = tvaVar;
        this.b = uvaVar;
    }

    @Override // to4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // to4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
