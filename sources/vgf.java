// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vgf implements pof, jz3, ev2, sqh {
    @Override // jz3
    public final int a(Context context, String str, boolean z) {
        return lz3.d(context, str, z);
    }

    @Override // jz3
    public final int b(Context context, String str) {
        return lz3.a(context, str);
    }

    @Override // pof
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        return new hr9(jq2Var.c(yhg.class));
    }
}
