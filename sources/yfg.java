// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class yfg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ugg b;

    public /* synthetic */ yfg(ugg uggVar, byte b) {
        this.a = b;
        this.b = uggVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ugg uggVar = this.b;
        switch (b) {
            case 0:
                ul9 ul9Var = uggVar.e;
                x37 x37Var = (x37) ul9Var.c;
                if (x37Var == null) {
                    x37Var = x37.d((Context) ul9Var.b);
                    ul9Var.c = x37Var;
                }
                x37Var.h(uggVar);
                break;
            default:
                uggVar.n();
                break;
        }
    }
}
