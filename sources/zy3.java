// default package

import android.media.VolumeProvider;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zy3 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public zy3(int i, int i2, int i3, qg2 qg2Var, String str) {
        this.f = qg2Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        zg7 zg7Var = (zg7) ((zg7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a == 2) {
            if (zg7Var != null) {
                this.e = zg7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                zg7 zg7Var2 = (zg7) this.e;
                if (zg7Var2.b != null) {
                    i3 = 3;
                    if (this.c != 1) {
                        this.f = zg7Var2;
                        c();
                    } else if (d()) {
                        this.f = (zg7) this.e;
                        c();
                    } else {
                        c();
                    }
                } else {
                    c();
                }
            }
            i2 = i3;
        } else if (zg7Var == null) {
            c();
        } else {
            this.a = (byte) 2;
            this.e = zg7Var;
            this.c = 1;
            i2 = i3;
        }
        this.b = i;
        return i2;
    }

    public final VolumeProvider b() {
        zy3 zy3Var;
        if (((VolumeProvider) this.e) != null) {
            zy3Var = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            zy3Var = this;
            zy3Var.e = new gxf(zy3Var, this.a, this.b, this.c, (String) this.d);
        } else {
            zy3Var = this;
            zy3Var.e = new hxf(zy3Var, zy3Var.a, zy3Var.b, zy3Var.c);
        }
        return (VolumeProvider) zy3Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (zg7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        wg7 b = ((zg7) this.e).b.b();
        int a = b.a(6);
        return !(a == 0 || b.b.get(a + b.a) == 0) || this.b == 65039;
    }

    public zy3(zg7 zg7Var) {
        this.a = (byte) 1;
        this.d = zg7Var;
        this.e = zg7Var;
    }
}
