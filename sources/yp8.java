// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yp8 extends up8 {
    public final uu6 b;
    public final qga c;

    public yp8(qga qgaVar) {
        tt5 tt5Var;
        this.c = qgaVar;
        uu6 uu6Var = qgaVar.y;
        this.b = uu6Var;
        this.a.q0(bm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = uu6Var.g;
        int i = uu6Var.C;
        if (str != null) {
            tt5Var = tt5.g(str);
        } else {
            String str2 = uu6Var.c;
            if (str2 != null) {
                tt5Var = tt5.g(str2);
            } else if (uu6Var.I == null) {
                imageReceiver.f();
                tt5Var = null;
            } else if (!uu6Var.b || uu6Var.d()) {
                StringBuilder l = qs9.l(i, "thumb://", ":");
                l.append(uu6Var.I);
                tt5Var = tt5.g(l.toString());
                imageReceiver.o0(uu6Var.J, uu6Var.K, true);
            } else {
                StringBuilder l2 = qs9.l(i, "vthumb://", ":");
                l2.append(uu6Var.I);
                tt5Var = tt5.g(l2.toString());
            }
        }
        tt5 tt5Var2 = tt5Var;
        if (tt5Var2 != null) {
            imageReceiver.d0(tt5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
