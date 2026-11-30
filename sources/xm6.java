// default package

import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xm6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ an6 c;

    public xm6(Map.Entry entry, an6 an6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = an6Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.c(entry.getKey(), entry.getValue());
    }
}
