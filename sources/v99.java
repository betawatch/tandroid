// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v99 implements xmc, ymc {
    public final /* synthetic */ aa9 a;

    public /* synthetic */ v99(aa9 aa9Var) {
        this.a = aa9Var;
    }

    @Override // ymc
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (iicVar.a == 16) {
            Object obj = iicVar.H;
            if (!(obj instanceof da9) || !((da9) obj).g) {
                this.a.j0(iicVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.h0((iic) obj, (View) obj2);
    }
}
