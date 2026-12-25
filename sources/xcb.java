// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class xcb extends ucb {
    public final boolean c;
    public final ImageReceiver d;

    public xcb(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        eib.m1(imageReceiver, stargiftattributemodel.document, v28.p2);
    }

    @Override // ucb
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override // ucb
    public final boolean b() {
        return this.d.x() != null;
    }

    public xcb(yg0 yg0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = yg0Var.getImageReceiver();
    }
}
