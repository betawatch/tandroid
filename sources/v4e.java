// default package

import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class v4e {
    protected int zza;

    public final byte[] a() {
        try {
            ffe ffeVar = (ffe) this;
            int e = ffeVar.e();
            byte[] bArr = new byte[e];
            f9e f9eVar = new f9e(e, bArr);
            doe a = lne.c.a(ffeVar.getClass());
            crd crdVar = f9eVar.a;
            if (crdVar == null) {
                crdVar = new crd();
                Charset charset = kge.a;
                crdVar.a = f9eVar;
                f9eVar.a = crdVar;
            }
            a.f(ffeVar, crdVar);
            if (e - f9eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            lec.g(xg4.y("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(doe doeVar);
}
