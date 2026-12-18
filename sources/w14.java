// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w14 extends ojf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w14(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ojf
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((z14) obj).n3 = false;
                break;
            case 1:
                ((pz7) obj).m2();
                break;
            case 2:
                ((rf9) obj).w = false;
                break;
            default:
                ((iia) obj).B1 = false;
                break;
        }
    }

    @Override // ojf
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((z14) obj).n3 = true;
                break;
            case 3:
                ((iia) obj).B1 = true;
                break;
        }
    }
}
