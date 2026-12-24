// default package

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class z93 implements hl0 {
    public static final zrb d = gef.a(new u50((byte) 1));
    public final uo7 a;
    public final vj2 b;
    public final int c;

    public z93(qd qdVar) {
        this.b = new vj2((Context) qdVar.c);
        uo7 uo7Var = (uo7) d.get();
        uo7Var.getClass();
        this.a = uo7Var;
        this.c = qdVar.b;
    }

    @Override // hl0
    public final cf6 F(x07 x07Var) {
        byte[] bArr = x07Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = x07Var.n;
        if (uri == null) {
            return null;
        }
        return this.a.a(new y93(this, uri, (byte) 1));
    }

    @Override // hl0
    public final cf6 O(byte[] bArr) {
        return this.a.a(new y93(this, bArr, (byte) 0));
    }
}
