// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class yp5 extends bi0 implements Serializable {
    public final transient ia9 e;
    public final transient int f;

    public yp5(ia9 ia9Var, int i) {
        this.e = ia9Var;
        this.f = i;
    }

    @Override // s3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // s3
    public final Collection e() {
        return new dq5(this);
    }

    @Override // s3
    public final Collection g() {
        return (tp5) super.g();
    }

    @Override // s3
    public final Iterator h() {
        return new cq5(this);
    }

    @Override // s3
    public final Collection i(Object obj) {
        xp5 xp5Var = (xp5) this.e.get(obj);
        if (xp5Var != null) {
            return xp5Var;
        }
        sn4 sn4Var = xp5.b;
        return da9.e;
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
    public bq5 a() {
        return this.e;
    }
}
