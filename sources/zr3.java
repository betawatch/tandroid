// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class zr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs3 b;

    public /* synthetic */ zr3(fs3 fs3Var, byte b) {
        this.a = b;
        this.b = fs3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fs3 fs3Var = this.b;
        switch (b) {
            case 0:
                fs3Var.b();
                break;
            case 1:
                fs3Var.e = false;
                cs3 cs3Var = fs3Var.s;
                if (cs3Var != null) {
                    cs3Var.a(true);
                    fs3Var.s = null;
                }
                es3 es3Var = fs3Var.n;
                if (es3Var != null) {
                    es3Var.a();
                }
                fs3Var.c = false;
                fs3Var.d();
                break;
            default:
                if (fs3Var.c && fs3Var.r != null) {
                    fs3Var.n.b(R.raw.error, 3500, rf6.N0("VideoConvertFail"));
                    fs3Var.c = false;
                    fs3Var.d();
                    break;
                }
                break;
        }
    }
}
