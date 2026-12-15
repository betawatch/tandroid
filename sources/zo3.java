// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lp3 b;

    public /* synthetic */ zo3(lp3 lp3Var, byte b) {
        this.a = b;
        this.b = lp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lp3 lp3Var = this.b;
        switch (b) {
            case 0:
                jp3[] jp3VarArr = DictationAsr.a;
                jp3 jp3Var = (jp3) lp3Var.b;
                if (DictationAsr.i(jp3Var) != 0) {
                    DictationAsr.g0(jp3Var);
                    break;
                }
                break;
            default:
                DictationAsr.B0((jp3) lp3Var.b, false, new if6());
                break;
        }
    }
}
