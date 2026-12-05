// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vja extends wja {
    public final oja f;
    public final float g;
    public final float h;
    public final /* synthetic */ xja i;

    public vja(xja xjaVar, oja ojaVar, boolean z, boolean z2) {
        this.i = xjaVar;
        this.b = false;
        this.f = ojaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // wja
    public final void a() {
        oja ojaVar = this.f;
        if (ojaVar != null) {
            float f = (this.g * ojaVar.d) + ojaVar.b;
            float f2 = (this.h * ojaVar.e) + ojaVar.c;
            xja xjaVar = this.i;
            xjaVar.c(f, f2, true);
            float[] fArr = xjaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // wja
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        oja ojaVar = this.f;
        float f3 = ((-this.g) * ojaVar.d) + ojaVar.b;
        float f4 = ((-this.h) * ojaVar.e) + ojaVar.c;
        xja xjaVar = this.i;
        xjaVar.c(f, f2, false);
        xjaVar.c(f3, f4, true);
        float[] fArr = xjaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - ojaVar.h;
        double cos = Math.cos(atan2) * o1f.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * o1f.a(f, f2, f5, f6);
        ojaVar.d = ((float) Math.abs(cos)) / 2.0f;
        ojaVar.e = ((float) Math.abs(sin)) / 2.0f;
        ojaVar.b = (f + f5) / 2.0f;
        ojaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < xjaVar.m.size(); i++) {
            ((wja) xjaVar.m.get(i)).a();
        }
    }
}
