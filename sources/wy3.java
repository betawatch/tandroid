// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wy3 extends aab {
    public final /* synthetic */ boolean H3;
    public final /* synthetic */ xy3 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy3(xy3 xy3Var, Context context, int i, hvb hvbVar, boolean z) {
        super(i, hvbVar, context);
        this.I3 = xy3Var;
        this.H3 = z;
    }

    @Override // aab
    public final x9b[] K1(x9b[] x9bVarArr) {
        if (x9bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i >= x9bVarArr.length) {
                    i = -1;
                    break;
                }
                x9b x9bVar = x9bVarArr[i];
                if (x9bVar != null && x9bVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = x9bVarArr.length;
                x9b[] x9bVarArr2 = new x9b[length];
                x9bVarArr2[0] = x9bVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    x9bVarArr2[i2] = x9bVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return x9bVarArr2;
            }
        }
        return x9bVarArr;
    }

    @Override // aab
    public final void N1(int i) {
        super.N1(i);
        this.I3.d(false);
    }
}
