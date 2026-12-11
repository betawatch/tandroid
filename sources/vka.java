// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vka extends wka {
    public final oka f;
    public final float g;
    public final float h;
    public final /* synthetic */ xka i;

    public vka(xka xkaVar, oka okaVar, boolean z, boolean z2) {
        this.i = xkaVar;
        this.b = false;
        this.f = okaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // wka
    public final void a() {
        oka okaVar = this.f;
        if (okaVar != null) {
            float f = (this.g * okaVar.d) + okaVar.b;
            float f2 = (this.h * okaVar.e) + okaVar.c;
            xka xkaVar = this.i;
            xkaVar.c(f, f2, true);
            float[] fArr = xkaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // wka
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        oka okaVar = this.f;
        float f3 = ((-this.g) * okaVar.d) + okaVar.b;
        float f4 = ((-this.h) * okaVar.e) + okaVar.c;
        xka xkaVar = this.i;
        xkaVar.c(f, f2, false);
        xkaVar.c(f3, f4, true);
        float[] fArr = xkaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - okaVar.h;
        double cos = Math.cos(atan2) * e2f.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * e2f.a(f, f2, f5, f6);
        okaVar.d = ((float) Math.abs(cos)) / 2.0f;
        okaVar.e = ((float) Math.abs(sin)) / 2.0f;
        okaVar.b = (f + f5) / 2.0f;
        okaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < xkaVar.m.size(); i++) {
            ((wka) xkaVar.m.get(i)).a();
        }
    }
}
