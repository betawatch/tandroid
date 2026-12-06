// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w1b extends t1b {
    public final boolean c;
    public final ImageReceiver d;

    public w1b(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        c7b.e1(imageReceiver, stargiftattributemodel.document, yt7.p2);
    }

    @Override // t1b
    public final void a() {
        if (this.c) {
            this.d.K();
        }
    }

    @Override // t1b
    public final boolean b() {
        return this.d.y() != null;
    }

    public w1b(gf0 gf0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = gf0Var.getImageReceiver();
    }
}
