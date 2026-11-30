// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x69 extends ul4 {
    public final /* synthetic */ c79 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x69(c79 c79Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.V = c79Var;
    }

    @Override // ul4
    public final int getAdditionalHeight() {
        w57 w57Var;
        c79 c79Var = this.V;
        if (c79Var.I.isEmpty() || (w57Var = c79Var.K) == null) {
            return 0;
        }
        return hl.M(8.0f) + w57Var.getMeasuredHeight();
    }
}
