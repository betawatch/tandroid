// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                    DictationAsr.h0(jp3Var);
                    break;
                }
                break;
            default:
                DictationAsr.C0((jp3) lp3Var.b, false, new jf6());
                break;
        }
    }
}
