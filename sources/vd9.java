// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vd9 implements ed7 {
    public final kc3 a;
    public final xc8 b;
    public final b73 c;
    public final sye d;
    public final int e;

    public vd9(kc3 kc3Var, yg3 yg3Var) {
        xc8 xc8Var = new xc8(yg3Var, (byte) 26);
        b73 b73Var = new b73((byte) 3);
        sye syeVar = new sye();
        this.a = kc3Var;
        this.b = xc8Var;
        this.c = b73Var;
        this.d = syeVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // ed7
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final wd9 d(s67 s67Var) {
        s67Var.b.getClass();
        return new wd9(s67Var, this.a, this.b, this.c.q(s67Var), this.d, this.e, null);
    }

    @Override // ed7
    public final ed7 a() {
        return this;
    }

    @Override // ed7
    public final ed7 c() {
        return this;
    }

    @Override // ed7
    public final ed7 b(wuf wufVar) {
        return this;
    }
}
