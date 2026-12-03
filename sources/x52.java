// default package

import android.location.Location;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x52 implements mv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d62 b;

    public /* synthetic */ x52(d62 d62Var, byte b) {
        this.a = b;
        this.b = d62Var;
    }

    @Override // mv2
    public final void accept(Object obj) {
        byte b = this.a;
        d62 d62Var = this.b;
        switch (b) {
            case 0:
                d62Var.h0((i45) obj);
                break;
            default:
                d62Var.o0((Location) obj);
                break;
        }
    }
}
