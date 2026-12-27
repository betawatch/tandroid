// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y24 extends w3h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // w3h
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b34) obj).m3 = false;
                break;
            case 1:
                ((k08) obj).m2();
                break;
            case 2:
                ((gg9) obj).w = false;
                break;
            default:
                ((pia) obj).B1 = false;
                break;
        }
    }

    @Override // w3h
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b34) obj).m3 = true;
                break;
            case 3:
                ((pia) obj).B1 = true;
                break;
        }
    }
}
