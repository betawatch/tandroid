// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xy3 extends l5b {
    public final /* synthetic */ boolean K3;
    public final /* synthetic */ yy3 L3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy3(yy3 yy3Var, Context context, int i, wue wueVar, boolean z) {
        super(i, wueVar, context);
        this.L3 = yy3Var;
        this.K3 = z;
    }

    @Override // l5b
    public final j5b[] N1(j5b[] j5bVarArr) {
        if (j5bVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i >= j5bVarArr.length) {
                    i = -1;
                    break;
                }
                j5b j5bVar = j5bVarArr[i];
                if (j5bVar != null && j5bVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = j5bVarArr.length;
                j5b[] j5bVarArr2 = new j5b[length];
                j5bVarArr2[0] = j5bVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    j5bVarArr2[i2] = j5bVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return j5bVarArr2;
            }
        }
        return j5bVarArr;
    }

    @Override // l5b
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
