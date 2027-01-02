// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wx8 implements b17 {
    public final n63 a;
    public final jx8 b;
    public final qg2 c;
    public final kfi d;
    public final int e;

    public wx8(n63 n63Var, bb3 bb3Var) {
        jx8 jx8Var = new jx8((Object) bb3Var, (byte) 1);
        qg2 qg2Var = new qg2((byte) 9);
        kfi kfiVar = new kfi();
        this.a = n63Var;
        this.b = jx8Var;
        this.c = qg2Var;
        this.d = kfiVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // b17
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final xx8 d(pu6 pu6Var) {
        pu6Var.b.getClass();
        return new xx8(pu6Var, this.a, this.b, this.c.r(pu6Var), this.d, this.e, null);
    }

    @Override // b17
    public final b17 a() {
        return this;
    }

    @Override // b17
    public final b17 b() {
        return this;
    }

    @Override // b17
    public final b17 c(cri criVar) {
        return this;
    }
}
