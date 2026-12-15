// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w08 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ayb d;
    public final /* synthetic */ v08 e;

    public /* synthetic */ w08(Context context, int i, ayb aybVar, v08 v08Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = aybVar;
        this.e = v08Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        v08 v08Var = this.e;
        switch (b) {
            case 0:
                m41 j = v08Var.j();
                w18.v(this.b, this.c, this.d, j, (String) obj, null);
                break;
            default:
                m41 j2 = v08Var.j();
                w18.v(this.b, this.c, this.d, j2, (String) obj, null);
                break;
        }
    }
}
