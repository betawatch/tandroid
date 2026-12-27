// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class z1g {
    protected int zza;

    public final byte[] a() {
        try {
            jcg jcgVar = (jcg) this;
            int e = jcgVar.e();
            byte[] bArr = new byte[e];
            k6g k6gVar = new k6g(e, bArr);
            glg a = okg.c.a(jcgVar.getClass());
            h8a h8aVar = k6gVar.a;
            if (h8aVar == null) {
                h8aVar = new h8a(k6gVar);
            }
            a.b(jcgVar, h8aVar);
            if (e - k6gVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            mvd.h(cz6.n("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(glg glgVar);
}
