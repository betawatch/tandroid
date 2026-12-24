// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class yf4 {
    public static yf4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public yf4(Context context) {
        this.d = context;
    }

    public static yf4 c() {
        yf4 yf4Var = e;
        if (yf4Var != null) {
            return yf4Var;
        }
        yf4 yf4Var2 = new yf4();
        e = yf4Var2;
        return yf4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zf4 a() {
        boolean z;
        ire ireVar = new ire();
        boolean z2 = this.c;
        ireVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        ireVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        ireVar.c = 0;
        ireVar.d = false;
        ireVar.e = this.b;
        ireVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (ireVar.b == 2 && ireVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new zf4(new d4e((Context) this.d, ireVar));
        }
        wo6.j("Invalid build options");
        return null;
    }

    public final zld b(String str) {
        d();
        zld zldVar = (zld) ((HashMap) this.d).get(str);
        if (zldVar == null) {
            return null;
        }
        zldVar.a = Math.max(zldVar.a, System.currentTimeMillis());
        e();
        return zldVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new wld(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        cn.r(new wld(this, b));
        if (this.c) {
            return;
        }
        wld wldVar = new wld(this, b);
        boolean z = g41.a;
        cn.h3(wldVar, 1000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i) {
        if (i == 0 || i == 1 || i == 2) {
            this.a = i;
            return;
        }
        StringBuilder sb = new StringBuilder(34);
        sb.append("Invalid landmark type: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(int i) {
        if (i == 0 || i == 1 || i == 2) {
            this.c = i;
            return;
        }
        StringBuilder sb = new StringBuilder(25);
        sb.append("Invalid mode: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }
}
