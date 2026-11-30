// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xda implements efc, ffc, it7 {
    public final /* synthetic */ gea a;

    public /* synthetic */ xda(gea geaVar) {
        this.a = geaVar;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        lr5 I0 = gl.I0(i5dVar, false);
        int i = I0.d;
        gea geaVar = this.a;
        geaVar.d0 = i;
        int i2 = I0.b;
        if (geaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = geaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                geaVar.Q.setLayoutParams(layoutParams);
            }
        }
        eg0.g(geaVar.c, i2, i, gl.M(12.0f), geaVar.e0);
        return i5d.b;
    }

    @Override // ffc
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.h0(tacVar, view));
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.g0((tac) obj);
    }
}
