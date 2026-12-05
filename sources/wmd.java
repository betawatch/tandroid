// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class wmd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ snd b;

    public /* synthetic */ wmd(snd sndVar, byte b) {
        this.a = b;
        this.b = sndVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        snd sndVar = this.b;
        switch (b) {
            case 0:
                wqb wqbVar = sndVar.e;
                t07 t07Var = (t07) wqbVar.c;
                if (t07Var == null) {
                    t07Var = t07.d((Context) wqbVar.b);
                    wqbVar.c = t07Var;
                }
                t07Var.h(sndVar);
                break;
            default:
                sndVar.n();
                break;
        }
    }
}
