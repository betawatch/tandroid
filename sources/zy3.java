// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zy3 extends i8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i8f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dz3) obj).k3 = false;
                break;
            case 1:
                ((jt7) obj).f2();
                break;
            case 2:
                ((q89) obj).w = false;
                break;
            default:
                ((jaa) obj).y1 = false;
                break;
        }
    }

    @Override // i8f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dz3) obj).k3 = true;
                break;
            case 3:
                ((jaa) obj).y1 = true;
                break;
        }
    }
}
