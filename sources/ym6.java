// default package

import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ym6 implements gt4 {
    public final /* synthetic */ an6 a;

    public ym6(an6 an6Var) {
        this.a = an6Var;
    }

    @Override // gt4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        an6 an6Var = this.a;
        an6Var.getClass();
        entry.getClass();
        return new xm6(entry, an6Var);
    }
}
