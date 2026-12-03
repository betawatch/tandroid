// default package

import android.location.Location;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w52 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;

    public /* synthetic */ w52(c62 c62Var, byte b) {
        this.a = b;
        this.b = c62Var;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                c62Var.h0((g45) obj);
                break;
            default:
                c62Var.o0((Location) obj);
                break;
        }
    }
}
