// default package

import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x1a extends na {
    public w8d c;
    public r2c d;
    public ujd e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public ppe l;
    public ppe m;
    public kif n;
    public kif o;
    public View p;

    public x1a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static x1a b(String str) {
        x1a x1aVar = new x1a(8, false);
        x1aVar.f = str;
        return x1aVar;
    }

    public static x1a c(w8d w8dVar, boolean z) {
        x1a x1aVar = new x1a(3, true);
        x1aVar.c = w8dVar;
        x1aVar.d = null;
        x1aVar.j = z;
        return x1aVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (x1a.class == naVar.getClass()) {
                x1a x1aVar = (x1a) naVar;
                if (this.j == x1aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, x1aVar.g)) {
                            if ((this.l == null) != (x1aVar.l == null)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        long m;
        if (this == obj) {
            return true;
        }
        if (obj == null || x1a.class != obj.getClass()) {
            return false;
        }
        x1a x1aVar = (x1a) obj;
        int i = this.a;
        if (i != x1aVar.a) {
            return false;
        }
        if (i == -1 && this.k != x1aVar.k) {
            return false;
        }
        if (i == 3) {
            w8d w8dVar = this.c;
            long j = 0;
            if (w8dVar != null) {
                m = w8dVar.id;
            } else {
                r2c r2cVar = this.d;
                m = r2cVar != null ? pth.m(r2cVar) : 0L;
            }
            w8d w8dVar2 = x1aVar.c;
            if (w8dVar2 != null) {
                j = w8dVar2.id;
            } else {
                r2c r2cVar2 = x1aVar.d;
                if (r2cVar2 != null) {
                    j = pth.m(r2cVar2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != x1aVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, x1aVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, x1aVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, x1aVar.f) && this.h == x1aVar.h && this.i == x1aVar.i)) {
            return this.a != 10 || this.p == x1aVar.p;
        }
        return false;
    }
}
