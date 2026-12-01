// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class w09 implements x27 {
    public final l83 a;
    public final s38 b;
    public final u07 c;
    public final rcf d;
    public final int e;

    public w09(l83 l83Var, jc3 jc3Var) {
        s38 s38Var = new s38(jc3Var, (byte) 21);
        u07 u07Var = new u07();
        rcf rcfVar = new rcf((byte) 17);
        this.a = l83Var;
        this.b = s38Var;
        this.c = u07Var;
        this.d = rcfVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // x27
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final x09 d(iw6 iw6Var) {
        iw6Var.b.getClass();
        return new x09(iw6Var, this.a, this.b, this.c.H(iw6Var), this.d, this.e, null);
    }

    @Override // x27
    public final x27 a() {
        return this;
    }

    @Override // x27
    public final x27 b() {
        return this;
    }

    @Override // x27
    public final x27 c(mof mofVar) {
        return this;
    }
}
