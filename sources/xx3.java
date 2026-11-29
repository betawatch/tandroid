// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xx3 extends p5b {
    public final /* synthetic */ boolean H3;
    public final /* synthetic */ yx3 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx3(yx3 yx3Var, Context context, int i, wqb wqbVar, boolean z) {
        super(i, wqbVar, context);
        this.I3 = yx3Var;
        this.H3 = z;
    }

    @Override // p5b
    public final m5b[] G1(m5b[] m5bVarArr) {
        if (m5bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i >= m5bVarArr.length) {
                    i = -1;
                    break;
                }
                m5b m5bVar = m5bVarArr[i];
                if (m5bVar != null && m5bVar.b) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int length = m5bVarArr.length;
                m5b[] m5bVarArr2 = new m5b[length];
                m5bVarArr2[0] = m5bVarArr[i];
                int i2 = 1;
                while (i2 < length) {
                    m5bVarArr2[i2] = m5bVarArr[i2 <= i ? i2 - 1 : i2];
                    i2++;
                }
                return m5bVarArr2;
            }
        }
        return m5bVarArr;
    }

    @Override // p5b
    public final void J1(int i) {
        super.J1(i);
        this.I3.d(false);
    }
}
