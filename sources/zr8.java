// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zr8 implements i09 {
    public final /* synthetic */ byte a = 0;
    public final i09 b;
    public final h44 c;

    public zr8(h44 h44Var, i09 i09Var) {
        this.c = h44Var;
        this.b = i09Var;
    }

    @Override // j09
    public final Object get() {
        byte b = this.a;
        h44 h44Var = this.c;
        i09 i09Var = this.b;
        switch (b) {
            case 0:
                return new yr8((Context) h44Var.b, (tgc) i09Var.get());
            default:
                return new rd9((sr) i09Var.get(), (xx2) h44Var.b);
        }
    }

    public zr8(i09 i09Var, h44 h44Var) {
        this.b = i09Var;
        this.c = h44Var;
    }
}
