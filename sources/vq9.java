// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class vq9 {
    public final /* synthetic */ mr9 a;

    public vq9(mr9 mr9Var) {
        this.a = mr9Var;
    }

    public final void a(wl0 wl0Var) {
        mr9 mr9Var = this.a;
        ArrayList arrayList = mr9Var.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf < 0 || !mr9.A3(wl0Var)) {
            return;
        }
        int T3 = mr9Var.T3(indexOf);
        if (T3 >= arrayList.size()) {
            T3 = arrayList.size() - 1;
        }
        aq9 aq9Var = mr9Var.S3;
        if (aq9Var != null) {
            aq9Var.d();
        }
        while (T3 >= indexOf) {
            arrayList.remove(T3);
            T3--;
        }
        wl0 wl0Var2 = null;
        wl0 wl0Var3 = indexOf > 0 ? (wl0) arrayList.get(indexOf - 1) : null;
        if (wl0Var3 != null && !wl0Var3.i && !mr9.A3(wl0Var3) && !mr9.H3(wl0Var3.b)) {
            wl0Var2 = wl0Var3;
        }
        if (arrayList.isEmpty()) {
            wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(wl0Var2);
        }
        mr9Var.h3.O(false);
        aq9 aq9Var2 = mr9Var.S3;
        if (aq9Var2 != null) {
            aq9Var2.h();
        }
        if (wl0Var2 != null) {
            mr9Var.post(new iq9(mr9Var, wl0Var2, (byte) 23));
        }
    }
}
