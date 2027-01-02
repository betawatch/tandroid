// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class x4h {
    protected int zza;

    public final byte[] a() {
        try {
            hfh hfhVar = (hfh) this;
            int e = hfhVar.e();
            byte[] bArr = new byte[e];
            h9h h9hVar = new h9h(e, bArr);
            doh a = mnh.c.a(hfhVar.getClass());
            pqf pqfVar = h9hVar.a;
            if (pqfVar == null) {
                pqfVar = new pqf(h9hVar);
            }
            a.f(hfhVar, pqfVar);
            if (e - h9hVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            o7f.g(tm6.p("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(doh dohVar);
}
