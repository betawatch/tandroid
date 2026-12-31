// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh2 b;

    public /* synthetic */ xn3(oh2 oh2Var, byte b) {
        this.a = b;
        this.b = oh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oh2 oh2Var = this.b;
        switch (b) {
            case 0:
                io3[] io3VarArr = DictationAsr.a;
                io3 io3Var = (io3) oh2Var.b;
                if (DictationAsr.o(io3Var) != 0) {
                    DictationAsr.s0(io3Var);
                    break;
                }
                break;
            default:
                DictationAsr.O0((io3) oh2Var.b, false, new cc6());
                break;
        }
    }
}
