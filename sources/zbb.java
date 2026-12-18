// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zbb extends wbb {
    public final boolean c;
    public final ImageReceiver d;

    public zbb(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        fhb.m1(imageReceiver, stargiftattributemodel.document, v18.p2);
    }

    @Override // wbb
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override // wbb
    public final boolean b() {
        return this.d.x() != null;
    }

    public zbb(xf0 xf0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = xf0Var.getImageReceiver();
    }
}
