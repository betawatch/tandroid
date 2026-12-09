// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xn7 {
    public final bac a;
    public final kac b;
    public final jac c;
    public final sec d;
    public final boolean e;
    public final boolean f;
    public int g;
    public ur4 h;

    public xn7(bac bacVar, kac kacVar, jac jacVar) {
        this.a = bacVar;
        this.b = kacVar;
        this.c = jacVar;
        int i = bacVar.b;
        ur4 ur4Var = bacVar.g;
        this.e = i == 2;
        this.f = Objects.equals(ur4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(ur4Var.t) ? new sec() : null;
    }
}
