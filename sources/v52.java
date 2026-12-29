// default package

import android.location.Location;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class v52 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b62 b;

    public /* synthetic */ v52(b62 b62Var, byte b) {
        this.a = b;
        this.b = b62Var;
    }

    @Override // pv2
    public final void accept(Object obj) {
        byte b = this.a;
        b62 b62Var = this.b;
        switch (b) {
            case 0:
                b62Var.i0((k85) obj);
                break;
            default:
                b62Var.p0((Location) obj);
                break;
        }
    }
}
