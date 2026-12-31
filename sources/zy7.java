// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy7 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ wue d;
    public final /* synthetic */ ly7 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ zy7(Context context, int i, wue wueVar, ly7 ly7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = wueVar;
        this.e = ly7Var;
        this.f = bool;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        ly7 ly7Var = this.e;
        switch (b) {
            case 0:
                j41 j = ly7Var.j();
                mz7.w(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                j41 j2 = ly7Var.j();
                mz7.w(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                j41 j3 = ly7Var.j();
                mz7.w(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                j41 j4 = ly7Var.j();
                mz7.w(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
