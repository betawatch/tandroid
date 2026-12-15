// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp3 b;

    public /* synthetic */ xo3(jp3 jp3Var, byte b) {
        this.a = b;
        this.b = jp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jp3 jp3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.U(jp3Var);
                break;
            default:
                DictationAsr.U(jp3Var);
                break;
        }
    }
}
