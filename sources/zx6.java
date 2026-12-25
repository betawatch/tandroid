// default package

import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zx6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ cy6 c;

    public zx6(Map.Entry entry, cy6 cy6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = cy6Var;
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
