// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zvc implements et3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ewc b;

    public /* synthetic */ zvc(ewc ewcVar, byte b) {
        this.a = b;
        this.b = ewcVar;
    }

    @Override // et3
    public final void a(pta ptaVar, float f, float f2) {
        byte b = this.a;
        ewc ewcVar = this.b;
        switch (b) {
            case 0:
                ewcVar.c.setScaleX(f);
                ewcVar.c.setScaleY(f);
                break;
            default:
                ewcVar.Q = f2;
                break;
        }
    }
}
