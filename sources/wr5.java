// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class wr5 extends ci0 implements Serializable {
    public final transient be9 e;
    public final transient int f;

    public wr5(be9 be9Var, int i) {
        this.e = be9Var;
        this.f = i;
    }

    @Override // s3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // s3
    public final Collection e() {
        return new bs5(this);
    }

    @Override // s3
    public final Collection g() {
        return (rr5) super.g();
    }

    @Override // s3
    public final Iterator h() {
        return new as5(this);
    }

    @Override // s3
    public final Collection i(Object obj) {
        vr5 vr5Var = (vr5) this.e.get(obj);
        if (vr5Var != null) {
            return vr5Var;
        }
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // s3
    public final Set j() {
        return this.e.keySet();
    }

    @Override // s3
    public final boolean k(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // s3
    public final int l() {
        return this.f;
    }

    @Override // s3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public zr5 a() {
        return this.e;
    }
}
