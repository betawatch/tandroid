// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xi0 {
    public static xi0 m;
    public String a;
    public int b;
    public String c;
    public String d;
    public long e;
    public String f;
    public boolean h;
    public boolean j;
    public float k;
    public HttpGetFileTask l;
    public boolean g = true;
    public final vi0 i = new vi0(this, (byte) 0);

    public xi0() {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("beta", 0);
        this.a = sharedPreferences.getString("version", null);
        this.b = sharedPreferences.getInt("versionCode", 0);
        this.c = sharedPreferences.getString("changelog", null);
        this.d = sharedPreferences.getString("path", null);
        this.e = sharedPreferences.getLong("lastCheck", 0L);
        if (d() >= this.b || !(TextUtils.isEmpty(this.d) || new File(this.d).exists())) {
            this.a = null;
            this.b = 0;
            this.d = null;
            this.c = null;
            this.e = 0L;
            f();
        }
    }

    public static String c() {
        try {
            return a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionName;
        } catch (Exception e) {
            mf4.g(e, true);
            return "";
        }
    }

    public static int d() {
        try {
            return a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            mf4.g(e, true);
            return 0;
        }
    }

    public static xi0 e() {
        xi0 xi0Var = m;
        if (xi0Var != null) {
            return xi0Var;
        }
        xi0 xi0Var2 = new xi0();
        m = xi0Var2;
        return xi0Var2;
    }

    public final void a(Runnable runnable, boolean z) {
        long j;
        if (this.h) {
            return;
        }
        if (this.g) {
            z = true;
        }
        if (!z) {
            long currentTimeMillis = System.currentTimeMillis() - this.e;
            if (a.x) {
                j = 86400000;
            } else {
                boolean z2 = o21.a;
                j = 1200000;
            }
            if (currentTimeMillis < j) {
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            }
        }
        this.h = true;
        this.g = false;
        new bo5(new y0(this, runnable, (byte) 4)).execute("https://telegram.org/dl/android/apk-public-beta.json");
    }

    public final void b(boolean z) {
        if (this.j || !TextUtils.isEmpty(this.d)) {
            return;
        }
        final byte b = 1;
        this.j = true;
        this.k = 0.0f;
        final byte b2 = 0;
        dv7.e().k(dv7.W4, new Object[0]);
        if (!TextUtils.isEmpty(this.f)) {
            HttpGetFileTask overrideExtension = new HttpGetFileTask(new glc(this) { // from class: wi0
                public final /* synthetic */ xi0 b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b3 = b2;
                    xi0 xi0Var = this.b;
                    switch (b3) {
                        case 0:
                            bm.f3(new f40(xi0Var, (File) obj, (byte) 7));
                            break;
                        default:
                            xi0Var.k = ((Float) obj).floatValue();
                            dv7.e().k(dv7.W4, new Object[0]);
                            break;
                    }
                }
            }, new glc(this) { // from class: wi0
                public final /* synthetic */ xi0 b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b3 = b;
                    xi0 xi0Var = this.b;
                    switch (b3) {
                        case 0:
                            bm.f3(new f40(xi0Var, (File) obj, (byte) 7));
                            break;
                        default:
                            xi0Var.k = ((Float) obj).floatValue();
                            dv7.e().k(dv7.W4, new Object[0]);
                            break;
                    }
                }
            }).setOverrideExtension("apk");
            this.l = overrideExtension;
            overrideExtension.execute(this.f);
        } else if (z) {
            this.j = false;
        } else {
            a(new vi0(this, (byte) 1), true);
        }
    }

    public final void f() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("beta", 0).edit();
        if (TextUtils.isEmpty(this.a)) {
            edit.remove("version");
        } else {
            edit.putString("version", this.a);
        }
        if (TextUtils.isEmpty(this.c)) {
            edit.remove("changelog");
        } else {
            edit.putString("changelog", this.c);
        }
        int i = this.b;
        if (i == 0) {
            edit.remove("versionCode");
        } else {
            edit.putInt("versionCode", i);
        }
        if (TextUtils.isEmpty(this.d)) {
            edit.remove("path");
        } else {
            edit.putString("path", this.d);
        }
        long j = this.e;
        if (j == 0) {
            edit.remove("lastCheck");
        } else {
            edit.putLong("lastCheck", j);
        }
        edit.apply();
    }
}
