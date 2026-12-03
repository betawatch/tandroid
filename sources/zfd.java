// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zfd implements bod, wu3, ks2, gqf {
    @Override // ks2
    public final Object X(sn2 sn2Var) {
        return new hf9(sn2Var.e(khe.class));
    }

    @Override // wu3
    public final int a(Context context, String str, boolean z) {
        return yu3.d(context, str, z);
    }

    @Override // wu3
    public final int b(Context context, String str) {
        return yu3.a(context, str);
    }

    @Override // bod
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
