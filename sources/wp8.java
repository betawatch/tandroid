// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wp8 extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq8 b;

    public /* synthetic */ wp8(dq8 dq8Var, byte b) {
        this.a = b;
        this.b = dq8Var;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        dq8 dq8Var = this.b;
        switch (b) {
            case 0:
                dq8Var.b.invalidate();
                dq8Var.y0();
                break;
            default:
                dq8Var.b.invalidate();
                dq8Var.y0();
                break;
        }
    }
}
