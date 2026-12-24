// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y88 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ h8c d;
    public final /* synthetic */ x88 e;

    public /* synthetic */ y88(Context context, int i, h8c h8cVar, x88 x88Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = h8cVar;
        this.e = x88Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        x88 x88Var = this.e;
        switch (b) {
            case 0:
                d61 j = x88Var.j();
                z98.v(this.b, this.c, this.d, j, (String) obj, null);
                break;
            default:
                d61 j2 = x88Var.j();
                z98.v(this.b, this.c, this.d, j2, (String) obj, null);
                break;
        }
    }
}
