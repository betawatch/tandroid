// default package

import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class vtg {
    protected int zza;

    public final byte[] a() {
        try {
            g4h g4hVar = (g4h) this;
            int e = g4hVar.e();
            byte[] bArr = new byte[e];
            gyg gygVar = new gyg(e, bArr);
            cdh a = kch.c.a(g4hVar.getClass());
            vrf vrfVar = gygVar.a;
            if (vrfVar == null) {
                vrfVar = new vrf(gygVar);
            }
            a.a(g4hVar, vrfVar);
            if (e - gygVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            wte.i(ss6.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(cdh cdhVar);
}
