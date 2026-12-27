// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class wz6 implements a07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ bx4 c;

    public /* synthetic */ wz6(Context context, bx4 bx4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = bx4Var;
    }

    @Override // a07
    public final int a(Object obj) {
        byte b = this.a;
        bx4 bx4Var = this.c;
        Context context = this.b;
        sz6 sz6Var = (sz6) obj;
        switch (b) {
            case 0:
                String str = sz6Var.b;
                return ((str.equals(bx4Var.t) || str.equals(b07.c(bx4Var))) && sz6Var.c(context, bx4Var, false) && sz6Var.d(bx4Var)) ? 1 : 0;
            default:
                return sz6Var.e(context, bx4Var) ? 1 : 0;
        }
    }
}
