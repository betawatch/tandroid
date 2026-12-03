// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                zn3 zn3Var = new zn3(p9c.z0(p9c.E0(str, null, null)), 0L, null, false);
                zn3Var.e = str;
                zn3Var.f = R.drawable.outline_ai_translate2;
                cp3Var.c(zn3Var);
                break;
        }
    }
}
