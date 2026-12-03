// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zfd implements bod, vu3, js2, gqf {
    @Override // js2
    public final Object X(rn2 rn2Var) {
        return new gf9(rn2Var.e(khe.class));
    }

    @Override // vu3
    public final int a(Context context, String str, boolean z) {
        return xu3.d(context, str, z);
    }

    @Override // vu3
    public final int b(Context context, String str) {
        return xu3.a(context, str);
    }

    @Override // bod
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
