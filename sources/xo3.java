// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np3 b;

    public /* synthetic */ xo3(np3 np3Var, byte b) {
        this.a = b;
        this.b = np3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        np3 np3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.e0(np3Var);
                break;
            default:
                DictationAsr.e0(np3Var);
                break;
        }
    }
}
