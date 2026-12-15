// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
