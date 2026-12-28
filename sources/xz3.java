// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xz3 extends awh {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // awh
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a04) obj).m3 = false;
                break;
            case 1:
                ((t54) obj).j0 = false;
                break;
            case 2:
                ((st7) obj).m2();
                break;
            case 3:
                ((g89) obj).w = false;
                break;
            default:
                ((v9a) obj).B1 = false;
                break;
        }
    }

    @Override // awh
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a04) obj).m3 = true;
                break;
            case 1:
                ((t54) obj).j0 = true;
                break;
            case 4:
                ((v9a) obj).B1 = true;
                break;
        }
    }
}
