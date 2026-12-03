// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx7 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ kx7 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ vx7(Context context, int i, stb stbVar, kx7 kx7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = stbVar;
        this.e = kx7Var;
        this.f = bool;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        kx7 kx7Var = this.e;
        switch (b) {
            case 0:
                c41 j = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                c41 j2 = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                c41 j3 = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                c41 j4 = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
