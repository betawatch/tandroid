// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yva extends awa {
    public final /* synthetic */ byte f;
    public final /* synthetic */ xva g;
    public final /* synthetic */ bwa h;

    public /* synthetic */ yva(bwa bwaVar, xva xvaVar, byte b) {
        this.f = b;
        this.h = bwaVar;
        this.g = xvaVar;
    }

    @Override // awa
    public final void a() {
        byte b = this.f;
        bwa bwaVar = this.h;
        switch (b) {
            case 0:
                sva svaVar = bwaVar.h;
                float f = svaVar.i;
                float f2 = svaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                sva svaVar2 = bwaVar.h;
                float f3 = svaVar2.d;
                float f4 = svaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // awa
    public final void b(float f, float f2) {
        byte b = this.f;
        xva xvaVar = this.g;
        bwa bwaVar = this.h;
        switch (b) {
            case 0:
                sva svaVar = bwaVar.h;
                svaVar.i = f;
                svaVar.j = f2;
                this.d = f;
                this.e = f2;
                xvaVar.a();
                break;
            default:
                sva svaVar2 = bwaVar.h;
                svaVar2.d = f;
                svaVar2.e = f2;
                this.d = f;
                this.e = f2;
                xvaVar.a();
                break;
        }
    }
}
