// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class voa extends zl4 {
    public final toa a;
    public final uoa b;
    public float c = 1.0f;

    public voa(toa toaVar, uoa uoaVar) {
        this.a = toaVar;
        this.b = uoaVar;
    }

    @Override // zl4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // zl4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
