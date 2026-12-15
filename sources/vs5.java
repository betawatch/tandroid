// default package

import java.io.File;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vs5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ vs5(rt5 rt5Var, String str, byte b) {
        this.a = b;
        this.b = rt5Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        rt5 rt5Var = this.b;
        switch (b) {
            case 0:
                ft5 ft5Var = (ft5) rt5Var.g.get(str);
                if (ft5Var != null) {
                    mt5 mt5Var = ft5Var.t;
                    if (mt5Var != null) {
                        mt5 mt5Var2 = new mt5(rt5Var, mt5Var.a, mt5Var.c);
                        ft5Var.t = mt5Var2;
                        rt5Var.n.add(mt5Var2);
                    }
                    rt5Var.R(false);
                    break;
                }
                break;
            case 1:
                ft5 ft5Var2 = (ft5) rt5Var.g.get(str);
                if (ft5Var2 != null) {
                    et5 et5Var = ft5Var2.s;
                    if (et5Var != null) {
                        et5 et5Var2 = new et5(rt5Var, et5Var.a);
                        ft5Var2.s = et5Var2;
                        rt5Var.o.add(et5Var2);
                    }
                    rt5Var.Q(false);
                    break;
                }
                break;
            case 2:
                ft5 ft5Var3 = (ft5) rt5Var.g.get(str);
                if (ft5Var3 != null) {
                    ft5Var3.c(null, null);
                    break;
                }
                break;
            case 3:
                rt5Var.w.remove(str);
                break;
            default:
                String x = rt5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(wf4.A(4), str2);
                if (!file.exists()) {
                    st5 g = st5.g(str);
                    ft5 ft5Var4 = new ft5(rt5Var);
                    ft5Var4.m = 1;
                    ft5Var4.d = Utilities.a(str);
                    ft5Var4.f = null;
                    ft5Var4.i = g;
                    ft5Var4.g = x;
                    ft5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        ft5Var4.l = b2;
                    }
                    ft5Var4.e = str2;
                    rt5Var.g.put(str2, ft5Var4);
                    ft5Var4.q = new File(wf4.A(4), io4.o(Utilities.a(g.g), "_temp.jpg"));
                    ft5Var4.p = file;
                    et5 et5Var3 = new et5(rt5Var, ft5Var4);
                    ft5Var4.s = et5Var3;
                    rt5Var.o.add(et5Var3);
                    rt5Var.Q(false);
                    break;
                }
                break;
        }
    }
}
