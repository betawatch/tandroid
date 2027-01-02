// default package

import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo7 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp7 b;

    public /* synthetic */ yo7(cp7 cp7Var, byte b) {
        this.a = b;
        this.b = cp7Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        cp7 cp7Var = this.b;
        switch (b) {
            case 0:
                cp7Var.l0((HashSet) obj);
                break;
            case 1:
                cp7Var.t0((String) obj);
                break;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = cp7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                cp7Var.j0();
                break;
            case 3:
                cp7Var.m0((String) obj);
                break;
            case 4:
                cp7Var.n0((String) obj);
                break;
            default:
                cp7Var.f = true;
                cp7Var.L = ((Integer) obj).intValue();
                break;
        }
    }
}
