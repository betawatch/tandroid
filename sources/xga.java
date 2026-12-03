// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xga implements oic, pic, lw7 {
    public final /* synthetic */ gha a;

    public /* synthetic */ xga(gha ghaVar) {
        this.a = ghaVar;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(cecVar, view));
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((cec) obj);
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        gu5 I0 = pl.I0(d9dVar, false);
        int i = I0.d;
        gha ghaVar = this.a;
        ghaVar.d0 = i;
        int i2 = I0.b;
        if (ghaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = ghaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                ghaVar.Q.setLayoutParams(layoutParams);
            }
        }
        dh0.i(ghaVar.c, i2, i, pl.M(12.0f), ghaVar.e0);
        return d9d.b;
    }
}
