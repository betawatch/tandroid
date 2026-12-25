// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ydd implements kz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ded b;

    public /* synthetic */ ydd(ded dedVar, byte b) {
        this.a = b;
        this.b = dedVar;
    }

    @Override // kz3
    public final void a(h8b h8bVar, float f, float f2) {
        byte b = this.a;
        ded dedVar = this.b;
        switch (b) {
            case 0:
                dedVar.c.setScaleX(f);
                dedVar.c.setScaleY(f);
                break;
            default:
                dedVar.T = f2;
                break;
        }
    }
}
