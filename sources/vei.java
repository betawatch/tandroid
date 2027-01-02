// default package

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vei implements qdi {
    public final r36 a;
    public final mdi b;

    public vei(Context context, mdi mdiVar) {
        this.b = mdiVar;
        s61 s61Var = s61.e;
        pcf.b(context);
        ncf c = pcf.a().c(s61Var);
        if (s61.d.contains(new g34("json"))) {
            new r36(new mbi(c, (byte) 2));
        }
        this.a = new r36(new mbi(c, (byte) 3));
    }

    @Override // qdi
    public final void a(slg slgVar) {
        klg klgVar;
        vt7 vt7Var;
        mdi mdiVar = this.b;
        mdiVar.getClass();
        ocf ocfVar = (ocf) this.a.get();
        mdiVar.getClass();
        cri criVar = cri.n;
        mlf mlfVar = (mlf) slgVar.a;
        ((rlf) slgVar.b).i = false;
        rlf rlfVar = (rlf) slgVar.b;
        rlfVar.g = Boolean.FALSE;
        mlfVar.b = new s9i(rlfVar);
        try {
            kfi.l();
            hzh hzhVar = new hzh(mlfVar);
            ubg ubgVar = new ubg((byte) 6);
            criVar.y(ubgVar);
            HashMap hashMap = new HashMap((HashMap) ubgVar.b);
            HashMap hashMap2 = new HashMap((HashMap) ubgVar.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                klgVar = new klg(byteArrayOutputStream, hashMap, hashMap2);
                vt7Var = (vt7) hashMap.get(hzh.class);
            } catch (IOException unused) {
            }
            if (vt7Var == null) {
                throw new h34("No encoder for ".concat(String.valueOf(hzh.class)));
            }
            vt7Var.a(hzhVar, klgVar);
            ocfVar.a(new lb0(null, byteArrayOutputStream.toByteArray(), uo8.b, null), new o7f((byte) 10));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
