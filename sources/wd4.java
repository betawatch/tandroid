// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wd4 {
    public final int a;
    public final dsb b;
    public final String c;
    public final n57 d;
    public final String e;
    public boolean f;
    public boolean g;

    public wd4(int i, n57 n57Var, dsb dsbVar, String str) {
        this.a = i;
        this.d = n57Var;
        this.b = dsbVar;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? sc4.t(null, dsbVar) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? op1.u(str) : false;
        int i = this.a;
        if (!u) {
            sc4.I(i);
            u = sc4.L(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && sc4.I(i).V(str2)) {
            z = true;
        }
        this.g = z;
    }
}
