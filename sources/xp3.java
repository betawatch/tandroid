// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xp3(cq3 cq3Var, String str, byte b) {
        this.a = b;
        this.b = cq3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        cq3 cq3Var = this.b;
        switch (b) {
            case 0:
                cq3Var.D(str);
                break;
            default:
                cq3Var.L = str;
                vo3 vo3Var = new vo3(qgc.B0(qgc.G0(str, null, null)), 0L, null, false);
                vo3Var.e = str;
                vo3Var.f = R.drawable.outline_ai_translate2;
                cq3Var.c(vo3Var);
                break;
        }
    }
}
