// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wga implements nic, oic, kw7 {
    public final /* synthetic */ fha a;

    public /* synthetic */ wga(fha fhaVar) {
        this.a = fhaVar;
    }

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(becVar, view));
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((bec) obj);
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        eu5 I0 = ol.I0(d9dVar, false);
        int i = I0.d;
        fha fhaVar = this.a;
        fhaVar.d0 = i;
        int i2 = I0.b;
        if (fhaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = fhaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                fhaVar.Q.setLayoutParams(layoutParams);
            }
        }
        ch0.i(fhaVar.c, i2, i, ol.M(12.0f), fhaVar.e0);
        return d9d.b;
    }
}
