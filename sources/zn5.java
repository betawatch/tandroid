// default package

import java.io.File;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zn5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ zn5(uo5 uo5Var, String str, byte b) {
        this.a = b;
        this.b = uo5Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        uo5 uo5Var = this.b;
        switch (b) {
            case 0:
                io5 io5Var = (io5) uo5Var.g.get(str);
                if (io5Var != null) {
                    po5 po5Var = io5Var.t;
                    if (po5Var != null) {
                        po5 po5Var2 = new po5(uo5Var, po5Var.a, po5Var.c);
                        io5Var.t = po5Var2;
                        uo5Var.n.add(po5Var2);
                    }
                    uo5Var.R(false);
                    break;
                }
                break;
            case 1:
                io5 io5Var2 = (io5) uo5Var.g.get(str);
                if (io5Var2 != null) {
                    ho5 ho5Var = io5Var2.s;
                    if (ho5Var != null) {
                        ho5 ho5Var2 = new ho5(uo5Var, ho5Var.a);
                        io5Var2.s = ho5Var2;
                        uo5Var.o.add(ho5Var2);
                    }
                    uo5Var.Q(false);
                    break;
                }
                break;
            case 2:
                io5 io5Var3 = (io5) uo5Var.g.get(str);
                if (io5Var3 != null) {
                    io5Var3.c(null, null);
                    break;
                }
                break;
            case 3:
                uo5Var.w.remove(str);
                break;
            default:
                String x = uo5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(sc4.B(4), str2);
                if (!file.exists()) {
                    vo5 g = vo5.g(str);
                    io5 io5Var4 = new io5(uo5Var);
                    io5Var4.m = 1;
                    io5Var4.d = Utilities.a(str);
                    io5Var4.f = null;
                    io5Var4.i = g;
                    io5Var4.g = x;
                    io5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        io5Var4.l = b2;
                    }
                    io5Var4.e = str2;
                    uo5Var.g.put(str2, io5Var4);
                    io5Var4.q = new File(sc4.B(4), vd4.r(Utilities.a(g.g), "_temp.jpg"));
                    io5Var4.p = file;
                    ho5 ho5Var3 = new ho5(uo5Var, io5Var4);
                    io5Var4.s = ho5Var3;
                    uo5Var.o.add(ho5Var3);
                    uo5Var.Q(false);
                    break;
                }
                break;
        }
    }
}
