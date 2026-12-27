// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xfb implements zf4, h2b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xhb b;

    public /* synthetic */ xfb(xhb xhbVar, byte b) {
        this.a = b;
        this.b = xhbVar;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        byte b = this.a;
        xhb xhbVar = this.b;
        switch (b) {
            case 0:
                xhbVar.A1();
                break;
            case 1:
                xhbVar.A1();
                break;
            default:
                xhbVar.a0.setAlpha(f);
                break;
        }
    }

    @Override // h2b
    public final int b() {
        return this.b.e0;
    }

    @Override // zf4
    public final void e0(float f, int i) {
        byte b = this.a;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
