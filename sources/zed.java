// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zed implements ih0 {
    public final c45 a;
    public final zo b;
    public fn5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ m45 f;

    public zed(m45 m45Var, c45 c45Var, zo zoVar) {
        Objects.requireNonNull(m45Var);
        this.f = m45Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = c45Var;
        this.b = zoVar;
    }

    @Override // ih0
    public final void a(wu2 wu2Var) {
        this.f.y.post(new xyd((Object) this, (Object) wu2Var, false, (byte) 12));
    }

    public final void b(wu2 wu2Var) {
        xed xedVar = (xed) this.f.s.get(this.b);
        if (xedVar != null) {
            xedVar.k(wu2Var);
        }
    }
}
