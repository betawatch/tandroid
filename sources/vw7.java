// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw7 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ atb d;
    public final /* synthetic */ uw7 e;

    public /* synthetic */ vw7(Context context, int i, atb atbVar, uw7 uw7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = atbVar;
        this.e = uw7Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        uw7 uw7Var = this.e;
        switch (b) {
            case 0:
                p31 j = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j, (String) obj, null);
                break;
            default:
                p31 j2 = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j2, (String) obj, null);
                break;
        }
    }
}
