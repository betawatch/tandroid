// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class y5b extends v5b {
    public final boolean c;
    public final ImageReceiver d;

    public y5b(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        fbb.f1(imageReceiver, stargiftattributemodel.document, xw7.p2);
    }

    @Override // v5b
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override // v5b
    public final boolean b() {
        return this.d.x() != null;
    }

    public y5b(mf0 mf0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = mf0Var.getImageReceiver();
    }
}
