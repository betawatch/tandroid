// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class yha extends zha {
    public final rha f;
    public final float g;
    public final float h;
    public final /* synthetic */ aia i;

    public yha(aia aiaVar, rha rhaVar, boolean z, boolean z2) {
        this.i = aiaVar;
        this.b = false;
        this.f = rhaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // zha
    public final void a() {
        rha rhaVar = this.f;
        if (rhaVar != null) {
            float f = (this.g * rhaVar.d) + rhaVar.b;
            float f2 = (this.h * rhaVar.e) + rhaVar.c;
            aia aiaVar = this.i;
            aiaVar.c(f, f2, true);
            float[] fArr = aiaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // zha
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        rha rhaVar = this.f;
        float f3 = ((-this.g) * rhaVar.d) + rhaVar.b;
        float f4 = ((-this.h) * rhaVar.e) + rhaVar.c;
        aia aiaVar = this.i;
        aiaVar.c(f, f2, false);
        aiaVar.c(f3, f4, true);
        float[] fArr = aiaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - rhaVar.h;
        double cos = Math.cos(atan2) * aze.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * aze.a(f, f2, f5, f6);
        rhaVar.d = ((float) Math.abs(cos)) / 2.0f;
        rhaVar.e = ((float) Math.abs(sin)) / 2.0f;
        rhaVar.b = (f + f5) / 2.0f;
        rhaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < aiaVar.m.size(); i++) {
            ((zha) aiaVar.m.get(i)).a();
        }
    }
}
