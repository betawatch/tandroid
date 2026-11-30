// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xdd implements xld, ht3, dr2, eof {
    @Override // ht3
    public final int a(Context context, String str, boolean z) {
        return jt3.d(context, str, z);
    }

    @Override // ht3
    public final int b(Context context, String str) {
        return jt3.a(context, str);
    }

    @Override // dr2
    public final Object b0(km2 km2Var) {
        return new md9(km2Var.d(jfe.class));
    }

    @Override // xld
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
