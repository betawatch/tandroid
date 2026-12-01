// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xha extends yha {
    public final qha f;
    public final float g;
    public final float h;
    public final /* synthetic */ zha i;

    public xha(zha zhaVar, qha qhaVar, boolean z, boolean z2) {
        this.i = zhaVar;
        this.b = false;
        this.f = qhaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // yha
    public final void a() {
        qha qhaVar = this.f;
        if (qhaVar != null) {
            float f = (this.g * qhaVar.d) + qhaVar.b;
            float f2 = (this.h * qhaVar.e) + qhaVar.c;
            zha zhaVar = this.i;
            zhaVar.c(f, f2, true);
            float[] fArr = zhaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // yha
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        qha qhaVar = this.f;
        float f3 = ((-this.g) * qhaVar.d) + qhaVar.b;
        float f4 = ((-this.h) * qhaVar.e) + qhaVar.c;
        zha zhaVar = this.i;
        zhaVar.c(f, f2, false);
        zhaVar.c(f3, f4, true);
        float[] fArr = zhaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - qhaVar.h;
        double cos = Math.cos(atan2) * zye.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * zye.a(f, f2, f5, f6);
        qhaVar.d = ((float) Math.abs(cos)) / 2.0f;
        qhaVar.e = ((float) Math.abs(sin)) / 2.0f;
        qhaVar.b = (f + f5) / 2.0f;
        qhaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < zhaVar.m.size(); i++) {
            ((yha) zhaVar.m.get(i)).a();
        }
    }
}
