// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zp8 extends hc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq8 b;

    public /* synthetic */ zp8(gq8 gq8Var, byte b) {
        this.a = b;
        this.b = gq8Var;
    }

    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        gq8 gq8Var = this.b;
        switch (b) {
            case 0:
                gq8Var.b.invalidate();
                gq8Var.y0();
                break;
            default:
                gq8Var.b.invalidate();
                gq8Var.y0();
                break;
        }
    }
}
