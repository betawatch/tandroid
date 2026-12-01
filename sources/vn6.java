// default package

import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vn6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ yn6 c;

    public vn6(Map.Entry entry, yn6 yn6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = yn6Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.d(entry.getKey(), entry.getValue());
    }
}
