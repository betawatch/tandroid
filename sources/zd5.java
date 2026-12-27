// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class zd5 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfe b;

    public /* synthetic */ zd5(xfe xfeVar, byte b) {
        this.a = b;
        this.b = xfeVar;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xfe xfeVar = this.b;
        switch (b) {
            case 0:
                xfeVar.a((qe5) obj, (String) obj2);
                break;
            default:
                xfeVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
