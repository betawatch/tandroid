// default package

import android.media.VolumeProvider;
import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xy3 {
    public byte a;
    public int b;
    public int c;
    public final Object d;
    public Object e;
    public Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public xy3(zm3 zm3Var, int i, int i2, int i3, String str) {
        this.f = zm3Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final int a(int i) {
        ih7 ih7Var = (ih7) ((ih7) this.e).a.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a == 2) {
            if (ih7Var != null) {
                this.e = ih7Var;
                this.c++;
            } else if (i == 65038) {
                c();
            } else if (i != 65039) {
                ih7 ih7Var2 = (ih7) this.e;
                if (ih7Var2.b != null) {
                    i3 = 3;
                    if (this.c != 1) {
                        this.f = ih7Var2;
                        c();
                    } else if (d()) {
                        this.f = (ih7) this.e;
                        c();
                    } else {
                        c();
                    }
                } else {
                    c();
                }
            }
            i2 = i3;
        } else if (ih7Var == null) {
            c();
        } else {
            this.a = (byte) 2;
            this.e = ih7Var;
            this.c = 1;
            i2 = i3;
        }
        this.b = i;
        return i2;
    }

    public final VolumeProvider b() {
        xy3 xy3Var;
        if (((VolumeProvider) this.e) != null) {
            xy3Var = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            xy3Var = this;
            xy3Var.e = new arc(xy3Var, this.a, this.b, this.c, (String) this.d);
        } else {
            xy3Var = this;
            xy3Var.e = new brc(xy3Var, xy3Var.a, xy3Var.b, xy3Var.c);
        }
        return (VolumeProvider) xy3Var.e;
    }

    public final void c() {
        this.a = (byte) 1;
        this.e = (ih7) this.d;
        this.c = 0;
    }

    public final boolean d() {
        fh7 b = ((ih7) this.e).b.b();
        int a = b.a(6);
        return !(a == 0 || b.b.get(a + b.a) == 0) || this.b == 65039;
    }

    public xy3(ih7 ih7Var) {
        this.a = (byte) 1;
        this.d = ih7Var;
        this.e = ih7Var;
    }
}
