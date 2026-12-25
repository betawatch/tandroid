// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vc9 implements pc7 {
    public final ic3 a;
    public final dc8 b;
    public final z63 c;
    public final jxe d;
    public final int e;

    public vc9(ic3 ic3Var, wg3 wg3Var) {
        dc8 dc8Var = new dc8(wg3Var, (byte) 25);
        z63 z63Var = new z63((byte) 3);
        jxe jxeVar = new jxe();
        this.a = ic3Var;
        this.b = dc8Var;
        this.c = z63Var;
        this.d = jxeVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // pc7
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final wc9 d(d67 d67Var) {
        d67Var.b.getClass();
        return new wc9(d67Var, this.a, this.b, this.c.q(d67Var), this.d, this.e, null);
    }

    @Override // pc7
    public final pc7 a() {
        return this;
    }

    @Override // pc7
    public final pc7 c() {
        return this;
    }

    @Override // pc7
    public final pc7 b(ntf ntfVar) {
        return this;
    }
}
