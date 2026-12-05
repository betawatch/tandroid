// default package

import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zo6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ cp6 c;

    public zo6(Map.Entry entry, cp6 cp6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = cp6Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.e(entry.getKey(), entry.getValue());
    }
}
