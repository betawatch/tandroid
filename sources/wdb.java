// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class wdb extends tdb {
    public final boolean c;
    public final ImageReceiver d;

    public wdb(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        djb.m1(imageReceiver, stargiftattributemodel.document, j38.p2);
    }

    @Override // tdb
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override // tdb
    public final boolean b() {
        return this.d.x() != null;
    }

    public wdb(yg0 yg0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = yg0Var.getImageReceiver();
    }
}
