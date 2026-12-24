// default package

import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class vae {
    protected int zza;

    public final byte[] a() {
        try {
            gle gleVar = (gle) this;
            int e = gleVar.e();
            byte[] bArr = new byte[e];
            ffe ffeVar = new ffe(e, bArr);
            due a = lte.c.a(gleVar.getClass());
            yfe yfeVar = ffeVar.a;
            if (yfeVar == null) {
                yfeVar = new yfe();
                Charset charset = lme.a;
                yfeVar.a = ffeVar;
                ffeVar.a = yfeVar;
            }
            a.b(gleVar, yfeVar);
            if (e - ffeVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            gic.h(ho4.x("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(due dueVar);
}
