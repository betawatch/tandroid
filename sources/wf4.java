// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class wf4 {
    public static wf4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public wf4(Context context) {
        this.d = context;
    }

    public static wf4 c() {
        wf4 wf4Var = e;
        if (wf4Var != null) {
            return wf4Var;
        }
        wf4 wf4Var2 = new wf4();
        e = wf4Var2;
        return wf4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final xf4 a() {
        boolean z;
        zpe zpeVar = new zpe();
        boolean z2 = this.c;
        zpeVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        zpeVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        zpeVar.c = 0;
        zpeVar.d = false;
        zpeVar.e = this.b;
        zpeVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (zpeVar.b == 2 && zpeVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new xf4(new u2e((Context) this.d, zpeVar));
        }
        to6.k("Invalid build options");
        return null;
    }

    public final qkd b(String str) {
        d();
        qkd qkdVar = (qkd) ((HashMap) this.d).get(str);
        if (qkdVar == null) {
            return null;
        }
        qkdVar.a = Math.max(qkdVar.a, System.currentTimeMillis());
        e();
        return qkdVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new nkd(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        cn.r(new nkd(this, b));
        if (this.c) {
            return;
        }
        nkd nkdVar = new nkd(this, b);
        boolean z = e41.a;
        cn.h3(nkdVar, 1000L);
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
