// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;

    public /* synthetic */ xm3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                DictationAsr.J(an3Var);
                break;
            default:
                DictationAsr.J(an3Var);
                break;
        }
    }
}
