// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wha extends yha {
    public final /* synthetic */ byte f;
    public final /* synthetic */ vha g;
    public final /* synthetic */ zha h;

    public /* synthetic */ wha(zha zhaVar, vha vhaVar, byte b) {
        this.f = b;
        this.h = zhaVar;
        this.g = vhaVar;
    }

    @Override // yha
    public final void a() {
        byte b = this.f;
        zha zhaVar = this.h;
        switch (b) {
            case 0:
                qha qhaVar = zhaVar.h;
                float f = qhaVar.i;
                float f2 = qhaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                qha qhaVar2 = zhaVar.h;
                float f3 = qhaVar2.d;
                float f4 = qhaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // yha
    public final void b(float f, float f2) {
        byte b = this.f;
        vha vhaVar = this.g;
        zha zhaVar = this.h;
        switch (b) {
            case 0:
                qha qhaVar = zhaVar.h;
                qhaVar.i = f;
                qhaVar.j = f2;
                this.d = f;
                this.e = f2;
                vhaVar.a();
                break;
            default:
                qha qhaVar2 = zhaVar.h;
                qhaVar2.d = f;
                qhaVar2.e = f2;
                this.d = f;
                this.e = f2;
                vhaVar.a();
                break;
        }
    }
}
