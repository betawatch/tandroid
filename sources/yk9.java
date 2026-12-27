// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yk9 extends it4 {
    public final /* synthetic */ dl9 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk9(dl9 dl9Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.b0 = dl9Var;
    }

    @Override // it4
    public final int getAdditionalHeight() {
        rg7 rg7Var;
        dl9 dl9Var = this.b0;
        if (dl9Var.L.isEmpty() || (rg7Var = dl9Var.N) == null) {
            return 0;
        }
        return an.M(8.0f) + rg7Var.getMeasuredHeight();
    }
}
