// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class z21 extends ro4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ z21(byte b) {
        this.a = b;
    }

    @Override // ro4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((f31) obj).inOutOffset;
            case 1:
                return ((tq6) obj).O;
            default:
                return ((tq6) obj).N;
        }
    }

    @Override // ro4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((f31) obj).setInOutOffset(f);
                break;
            case 1:
                tq6 tq6Var = (tq6) obj;
                tq6Var.O = f;
                tq6Var.invalidate();
                break;
            default:
                tq6 tq6Var2 = (tq6) obj;
                tq6Var2.N = f;
                tq6Var2.invalidate();
                break;
        }
    }
}
