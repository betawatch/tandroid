// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dt3 b;

    public /* synthetic */ ys3(dt3 dt3Var, byte b) {
        this.a = b;
        this.b = dt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dt3 dt3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(dt3Var);
                break;
            default:
                DictationAsr.e0(dt3Var);
                break;
        }
    }
}
