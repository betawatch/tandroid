// default package

import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wy5 implements cu7 {
    public final /* synthetic */ byte a;

    @Override // x34
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new a44("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                du7 du7Var = (du7) obj2;
                du7Var.a(f09.f, entry.getKey());
                du7Var.a(f09.g, entry.getValue());
                return;
            default:
                throw new a44("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
