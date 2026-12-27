// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class v6f {
    public final w5f a;
    public final w6f[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final c7f g;
    public final boolean h;
    public final boolean i;

    public v6f(w5f w5fVar, w6f[] w6fVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, c7f c7fVar, boolean z, boolean z2) {
        this.g = c7fVar;
        this.h = z;
        this.i = z2;
        this.a = w5fVar;
        this.b = w6fVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (w6f w6fVar : this.b) {
                if (w6fVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
