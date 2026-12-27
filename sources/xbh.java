// default package

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xbh implements tah {
    public final df6 a;
    public final oah b;

    public xbh(Context context, oah oahVar) {
        this.b = oahVar;
        m81 m81Var = m81.e;
        g8e.b(context);
        e8e c = g8e.a().c(m81Var);
        if (m81.d.contains(new ka4("json"))) {
            new df6(new o8h(c, (byte) 2));
        }
        this.a = new df6(new o8h(c, (byte) 3));
    }

    @Override // tah
    public final void a(m7b m7bVar) {
        lif lifVar;
        f68 f68Var;
        oah oahVar = this.b;
        oahVar.getClass();
        f8e f8eVar = (f8e) this.a.get();
        oahVar.getClass();
        hoh hohVar = hoh.n;
        ymf ymfVar = (ymf) m7bVar.b;
        ((u2h) m7bVar.c).h = false;
        u2h u2hVar = (u2h) m7bVar.c;
        u2hVar.f = Boolean.FALSE;
        ymfVar.b = new u6h(u2hVar);
        try {
            nch.H1();
            kwg kwgVar = new kwg(ymfVar);
            m7b m7bVar2 = new m7b((byte) 16);
            hohVar.f(m7bVar2);
            HashMap hashMap = new HashMap((HashMap) m7bVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) m7bVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                lifVar = new lif(byteArrayOutputStream, hashMap, hashMap2);
                f68Var = (f68) hashMap.get(kwg.class);
            } catch (IOException unused) {
            }
            if (f68Var == null) {
                throw new la4("No encoder for ".concat(String.valueOf(kwg.class)));
            }
            f68Var.a(kwgVar, lifVar);
            f8eVar.a(new hc0(null, byteArrayOutputStream.toByteArray(), q29.b, null), new mvd((byte) 8));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
