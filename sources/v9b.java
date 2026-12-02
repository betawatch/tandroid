// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class v9b extends tb9 {
    public final Activity c;
    public final /* synthetic */ w9b d;

    public v9b(w9b w9bVar, Activity activity) {
        this.d = w9bVar;
        this.c = activity;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override // cc9
    public final int b() {
        return this.d.c.size();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        ds dsVar = (ds) zc9Var.a;
        ArrayList arrayList = this.d.c;
        dsVar.b((TLRPC.StickerSetCovered) arrayList.get(i), i != arrayList.size() - 1);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        ds dsVar = new ds(this.c, false);
        dsVar.setLayoutParams(new lc9(-1, gl.M(82.0f)));
        return new eb9(dsVar);
    }
}
