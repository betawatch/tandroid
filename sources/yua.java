// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yua extends ava {
    public final /* synthetic */ byte f;
    public final /* synthetic */ xua g;
    public final /* synthetic */ bva h;

    public /* synthetic */ yua(bva bvaVar, xua xuaVar, byte b) {
        this.f = b;
        this.h = bvaVar;
        this.g = xuaVar;
    }

    @Override // ava
    public final void a() {
        byte b = this.f;
        bva bvaVar = this.h;
        switch (b) {
            case 0:
                sua suaVar = bvaVar.h;
                float f = suaVar.i;
                float f2 = suaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                sua suaVar2 = bvaVar.h;
                float f3 = suaVar2.d;
                float f4 = suaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // ava
    public final void b(float f, float f2) {
        byte b = this.f;
        xua xuaVar = this.g;
        bva bvaVar = this.h;
        switch (b) {
            case 0:
                sua suaVar = bvaVar.h;
                suaVar.i = f;
                suaVar.j = f2;
                this.d = f;
                this.e = f2;
                xuaVar.a();
                break;
            default:
                sua suaVar2 = bvaVar.h;
                suaVar2.d = f;
                suaVar2.e = f2;
                this.d = f;
                this.e = f2;
                xuaVar.a();
                break;
        }
    }
}
