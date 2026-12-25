// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ a05 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ z6c f;

    public /* synthetic */ yz4(Activity activity, int i, a05 a05Var, String str, z6c z6cVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = a05Var;
        this.e = str;
        this.f = z6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z6c z6cVar = this.f;
                a05 a05Var = this.d;
                fwc.g(this.b, this.c, a05Var, this.e, a05Var.k1, z6cVar);
                break;
            default:
                z6c z6cVar2 = this.f;
                a05 a05Var2 = this.d;
                fwc.g(this.b, this.c, a05Var2, this.e, a05Var2.k1, z6cVar2);
                break;
        }
    }
}
