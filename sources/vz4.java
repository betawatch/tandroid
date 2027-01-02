// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vz4 extends bta {
    public final /* synthetic */ byte F3 = 1;
    public final /* synthetic */ nz0 G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz4(h05 h05Var, Context context, int i, long j, ave aveVar) {
        super(context, i, j, aveVar, null);
        this.G3 = h05Var;
    }

    @Override // ny0
    public final int I() {
        switch (this.F3) {
            case 1:
                return ((bta) this.G3).I();
            default:
                return super.I();
        }
    }

    @Override // bta, ny0, sh0
    public final d41 j() {
        switch (this.F3) {
            case 0:
                h05 h05Var = (h05) this.G3;
                return new d41(h05Var.c, h05Var.K0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz4(bta btaVar, Context context, int i, long j, ave aveVar, View view) {
        super(context, i, j, aveVar, view);
        this.G3 = btaVar;
    }
}
