// default package

import java.io.Serializable;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class z85 implements rjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ aa5 b;
    public final /* synthetic */ u1d c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ z85(aa5 aa5Var, ye2 ye2Var, u1d u1dVar, String str, byte[] bArr, JSONArray jSONArray, r8d r8dVar) {
        this.b = aa5Var;
        this.f = ye2Var;
        this.c = u1dVar;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = r8dVar;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        aa5 aa5Var = this.b;
        switch (b) {
            case 0:
                i75 i75Var = (i75) this.f;
                v75 v75Var = (v75) this.g;
                u1d u1dVar = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                w95 w95Var = (w95) this.h;
                evd evdVar = (evd) obj;
                jxb jxbVar = (jxb) obj2;
                aa5Var.getClass();
                if (jxbVar == null && evdVar != null) {
                    Utilities.e.b(new ep0((Object) aa5Var, (Object) v75Var, (Object) u1dVar, (Serializable) str, (Object) bArr, (Object) w95Var, (Object) evdVar, (Object) i75Var, (byte) 4));
                    break;
                } else {
                    i75Var.a(aa5.z(jxbVar, "registerKey"));
                    break;
                }
            default:
                ye2 ye2Var = (ye2) this.f;
                u1d u1dVar2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                r8d r8dVar = (r8d) this.h;
                v75 v75Var2 = (v75) obj;
                String str3 = (String) obj2;
                aa5Var.getClass();
                if (str3 == null && v75Var2 != null) {
                    v75 b2 = v75Var2.b();
                    Utilities.e.b(new ep0((Object) aa5Var, (Object) b2, (Object) u1dVar2, (Serializable) str2, (Object) bArr2, (Object) jSONArray, (Object) r8dVar, (Object) new ye2(b2, ye2Var, (byte) 24), (byte) 5));
                    break;
                } else {
                    if (str3 == null) {
                        str3 = "Recovery phrase is unavailable";
                    }
                    ye2Var.a(null, str3);
                    break;
                }
        }
    }

    public /* synthetic */ z85(aa5 aa5Var, i75 i75Var, v75 v75Var, u1d u1dVar, String str, byte[] bArr, w95 w95Var) {
        this.b = aa5Var;
        this.f = i75Var;
        this.g = v75Var;
        this.c = u1dVar;
        this.d = str;
        this.e = bArr;
        this.h = w95Var;
    }
}
