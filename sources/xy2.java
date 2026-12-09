// default package

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xy2 extends LinearLayout {
    public final lf0 a;
    public final qua b;
    public final iwb c;
    public TLRPC.StickerSetCovered d;

    public xy2(Context context, iwb iwbVar) {
        super(context);
        this.c = iwbVar;
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        qua quaVar = new qua(context);
        this.b = quaVar;
        quaVar.setTextSize(16);
        quaVar.setTextColor(-1);
        setOrientation(0);
        addView(lf0Var, k1f.t(24, 24, 17, 17, 0, 17, 0));
        addView(quaVar, k1f.t(-2, -2, 17, 0, 0, 12, 0));
    }
}
