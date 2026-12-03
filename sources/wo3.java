// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wo3(cp3 cp3Var, String str, byte b) {
        this.a = b;
        this.b = cp3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        cp3 cp3Var = this.b;
        switch (b) {
            case 0:
                cp3Var.D(str);
                break;
            default:
                cp3Var.L = str;
                zn3 zn3Var = new zn3(o9c.z0(o9c.E0(str, null, null)), 0L, null, false);
                zn3Var.e = str;
                zn3Var.f = R.drawable.outline_ai_translate2;
                cp3Var.c(zn3Var);
                break;
        }
    }
}
