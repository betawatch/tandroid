// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class w78 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ f6c d;
    public final /* synthetic */ i78 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ w78(Context context, int i, f6c f6cVar, i78 i78Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = f6cVar;
        this.e = i78Var;
        this.f = bool;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        i78 i78Var = this.e;
        switch (b) {
            case 0:
                d51 j = i78Var.j();
                j88.v(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                d51 j2 = i78Var.j();
                j88.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                d51 j3 = i78Var.j();
                j88.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                d51 j4 = i78Var.j();
                j88.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}
