// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zjd implements zrd, rv3, et2, fuf {
    @Override // et2
    public final Object H(mo2 mo2Var) {
        return new ti9(mo2Var.e(kle.class));
    }

    @Override // rv3
    public final int a(Context context, String str, boolean z) {
        return tv3.d(context, str, z);
    }

    @Override // rv3
    public final int b(Context context, String str) {
        return tv3.a(context, str);
    }

    @Override // zrd
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
