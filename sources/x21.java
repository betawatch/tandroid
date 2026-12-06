// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x21 extends yn4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ x21(byte b) {
        this.a = b;
    }

    @Override // yn4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((d31) obj).inOutOffset;
            case 1:
                return ((yn6) obj).O;
            default:
                return ((yn6) obj).N;
        }
    }

    @Override // yn4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((d31) obj).setInOutOffset(f);
                break;
            case 1:
                yn6 yn6Var = (yn6) obj;
                yn6Var.O = f;
                yn6Var.invalidate();
                break;
            default:
                yn6 yn6Var2 = (yn6) obj;
                yn6Var2.N = f;
                yn6Var2.invalidate();
                break;
        }
    }
}
