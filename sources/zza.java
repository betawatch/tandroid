// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zza extends wza {
    public final boolean c;
    public final ImageReceiver d;

    public zza(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        e5b.e1(imageReceiver, stargiftattributemodel.document, ds7.p2);
    }

    @Override // wza
    public final void a() {
        if (this.c) {
            this.d.K();
        }
    }

    @Override // wza
    public final boolean b() {
        return this.d.y() != null;
    }

    public zza(af0 af0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = af0Var.getImageReceiver();
    }
}
