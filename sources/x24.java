// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x24 extends ba5 {
    public final /* synthetic */ w44 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x24(w44 w44Var) {
        super(8);
        this.Q = w44Var;
    }

    @Override // pe9
    public final void u0(RecyclerView recyclerView, bf9 bf9Var, int i) {
        try {
            ky3 ky3Var = new ky3((byte) 2, recyclerView.getContext(), this);
            ky3Var.a = i;
            v0(ky3Var);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
