// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zva extends awa {
    public final sva f;
    public final float g;
    public final float h;
    public final /* synthetic */ bwa i;

    public zva(bwa bwaVar, sva svaVar, boolean z, boolean z2) {
        this.i = bwaVar;
        this.b = false;
        this.f = svaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // awa
    public final void a() {
        sva svaVar = this.f;
        if (svaVar != null) {
            float f = (this.g * svaVar.d) + svaVar.b;
            float f2 = (this.h * svaVar.e) + svaVar.c;
            bwa bwaVar = this.i;
            bwaVar.c(f, f2, true);
            float[] fArr = bwaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // awa
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        sva svaVar = this.f;
        float f3 = ((-this.g) * svaVar.d) + svaVar.b;
        float f4 = ((-this.h) * svaVar.e) + svaVar.c;
        bwa bwaVar = this.i;
        bwaVar.c(f, f2, false);
        bwaVar.c(f3, f4, true);
        float[] fArr = bwaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - svaVar.h;
        double cos = Math.cos(atan2) * phf.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * phf.a(f, f2, f5, f6);
        svaVar.d = ((float) Math.abs(cos)) / 2.0f;
        svaVar.e = ((float) Math.abs(sin)) / 2.0f;
        svaVar.b = (f + f5) / 2.0f;
        svaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < bwaVar.m.size(); i++) {
            ((awa) bwaVar.m.get(i)).a();
        }
    }
}
