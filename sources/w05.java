// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class w05 extends q0b {
    public final /* synthetic */ byte u3 = 0;
    public final /* synthetic */ mz0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w05(i15 i15Var, Context context, int i, long j, stb stbVar) {
        super(context, i, j, stbVar, null);
        this.v3 = i15Var;
    }

    @Override // ly0
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((q0b) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override // q0b, ly0, yg0
    public final c41 j() {
        switch (this.u3) {
            case 0:
                i15 i15Var = (i15) this.v3;
                return new c41(i15Var.c, i15Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w05(q0b q0bVar, Context context, int i, long j, stb stbVar, View view) {
        super(context, i, j, stbVar, view);
        this.v3 = q0bVar;
    }
}
