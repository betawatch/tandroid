// default package

import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xo6 extends o3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ q56 c;

    public xo6(Map.Entry entry, q56 q56Var) {
        super((byte) 0);
        this.b = entry;
        this.c = q56Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.l(entry.getKey(), entry.getValue());
    }
}
