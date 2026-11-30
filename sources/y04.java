// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y04 extends r65 {
    public final /* synthetic */ x24 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(x24 x24Var) {
        super(8);
        this.Q = x24Var;
    }

    @Override // y99
    public final void u0(RecyclerView recyclerView, ka9 ka9Var, int i) {
        try {
            jw3 jw3Var = new jw3((byte) 2, recyclerView.getContext(), this);
            jw3Var.a = i;
            v0(jw3Var);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
