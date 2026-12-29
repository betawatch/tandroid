// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yz3 extends rzh {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rzh
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b04) obj).m3 = false;
                break;
            case 1:
                ((u54) obj).j0 = false;
                break;
            case 2:
                ((xu7) obj).m2();
                break;
            case 3:
                ((z99) obj).w = false;
                break;
            default:
                ((qba) obj).B1 = false;
                break;
        }
    }

    @Override // rzh
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b04) obj).m3 = true;
                break;
            case 1:
                ((u54) obj).j0 = true;
                break;
            case 4:
                ((qba) obj).B1 = true;
                break;
        }
    }
}
