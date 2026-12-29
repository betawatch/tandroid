// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ xv4 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ ule f;

    public /* synthetic */ vv4(Activity activity, int i, xv4 xv4Var, String str, ule uleVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = xv4Var;
        this.e = str;
        this.f = uleVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ule uleVar = this.f;
                xv4 xv4Var = this.d;
                yaf.g(this.b, this.c, xv4Var, this.e, xv4Var.k1, uleVar);
                break;
            default:
                ule uleVar2 = this.f;
                xv4 xv4Var2 = this.d;
                yaf.g(this.b, this.c, xv4Var2, this.e, xv4Var2.k1, uleVar2);
                break;
        }
    }
}
