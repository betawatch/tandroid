// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class wq6 implements ar6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ qq4 c;

    public /* synthetic */ wq6(Context context, qq4 qq4Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = qq4Var;
    }

    @Override // ar6
    public final int a(Object obj) {
        byte b = this.a;
        qq4 qq4Var = this.c;
        Context context = this.b;
        sq6 sq6Var = (sq6) obj;
        switch (b) {
            case 0:
                String str = sq6Var.b;
                return ((str.equals(qq4Var.t) || str.equals(br6.c(qq4Var))) && sq6Var.c(context, qq4Var, false) && sq6Var.d(qq4Var)) ? 1 : 0;
            default:
                return sq6Var.e(context, qq4Var) ? 1 : 0;
        }
    }
}
