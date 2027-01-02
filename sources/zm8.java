// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zm8 extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gn8 b;

    public /* synthetic */ zm8(gn8 gn8Var, byte b) {
        this.a = b;
        this.b = gn8Var;
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        gn8 gn8Var = this.b;
        switch (b) {
            case 0:
                gn8Var.b.invalidate();
                gn8Var.z0();
                break;
            default:
                gn8Var.b.invalidate();
                gn8Var.z0();
                break;
        }
    }
}
