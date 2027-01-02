// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w21 extends hl4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ w21(byte b) {
        this.a = b;
    }

    @Override // hl4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((c31) obj).inOutOffset;
            case 1:
                return ((el6) obj).R;
            default:
                return ((el6) obj).Q;
        }
    }

    @Override // hl4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((c31) obj).setInOutOffset(f);
                break;
            case 1:
                el6 el6Var = (el6) obj;
                el6Var.R = f;
                el6Var.invalidate();
                break;
            default:
                el6 el6Var2 = (el6) obj;
                el6Var2.Q = f;
                el6Var2.invalidate();
                break;
        }
    }
}
