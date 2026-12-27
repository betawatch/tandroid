// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v9b implements wfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;

    public /* synthetic */ v9b(hdb hdbVar, byte b) {
        this.a = b;
        this.b = hdbVar;
    }

    @Override // wfe
    public final Object run() {
        byte b = this.a;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                return hdbVar.j();
            default:
                if (hdbVar.L) {
                    return null;
                }
                return hdbVar.U0();
        }
    }
}
