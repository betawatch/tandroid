// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y28 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ k0c d;
    public final /* synthetic */ k28 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ y28(Context context, int i, k0c k0cVar, k28 k28Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = k0cVar;
        this.e = k28Var;
        this.f = bool;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        k28 k28Var = this.e;
        switch (b) {
            case 0:
                j41 j = k28Var.j();
                l38.v(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                j41 j2 = k28Var.j();
                l38.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                j41 j3 = k28Var.j();
                l38.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                j41 j4 = k28Var.j();
                l38.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
