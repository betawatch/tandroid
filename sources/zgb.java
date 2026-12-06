// default package

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class zgb extends ma {
    public byte c;
    public BitmapDrawable d;
    public CharSequence e;
    public CharSequence f;
    public TLRPC.User g;
    public TLRPC.Chat h;
    public byte i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public byte q;

    public zgb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zgb b(String str, CharSequence charSequence, int i) {
        zgb zgbVar = new zgb(9, false);
        zgbVar.e = str;
        zgbVar.f = charSequence;
        zgbVar.q = i;
        return zgbVar;
    }

    public static zgb c() {
        return new zgb(0, false);
    }

    public static zgb d() {
        zgb zgbVar = new zgb(-1, false);
        zgbVar.o = -1;
        return zgbVar;
    }

    public static zgb e() {
        return new zgb(1, false);
    }

    public static zgb f() {
        return new zgb(2, false);
    }

    public static zgb g(CharSequence charSequence) {
        zgb zgbVar = new zgb(6, false);
        zgbVar.e = charSequence;
        return zgbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zgb h(int i, int i2, boolean z) {
        zgb zgbVar = new zgb(3, false);
        zgbVar.i = i;
        zgbVar.k = z;
        zgbVar.j = i2;
        return zgbVar;
    }

    public static zgb i(TLRPC.User user, boolean z, boolean z2) {
        zgb zgbVar = new zgb(3, true);
        zgbVar.g = user;
        zgbVar.k = z;
        zgbVar.l = z2;
        return zgbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zgb.class != obj.getClass()) {
            return false;
        }
        zgb zgbVar = (zgb) obj;
        int i = this.a;
        if (i != zgbVar.a) {
            return false;
        }
        if (i == -1 && (this.o != zgbVar.o || this.p != zgbVar.p)) {
            return false;
        }
        if (i == 3 && (this.g != zgbVar.g || this.h != zgbVar.h || this.i != zgbVar.i || this.j != zgbVar.j || this.k != zgbVar.k || this.m != zgbVar.m || this.n != zgbVar.n)) {
            return false;
        }
        if (i == 0 && this.c != zgbVar.c) {
            return false;
        }
        if (i == 2 && !TextUtils.equals(this.e, zgbVar.e)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.e, zgbVar.e)) {
            return false;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 11) && !(TextUtils.equals(this.e, zgbVar.e) && TextUtils.equals(this.f, zgbVar.f))) {
            return false;
        }
        if (this.a == 6 && (!TextUtils.equals(this.e, zgbVar.e) || this.c != zgbVar.c)) {
            return false;
        }
        if (this.a == 7 && (this.c != zgbVar.c || !TextUtils.equals(this.e, zgbVar.e) || this.k != zgbVar.k)) {
            return false;
        }
        if (this.a != 9 || (this.q == zgbVar.q && this.d == zgbVar.d && TextUtils.equals(this.e, zgbVar.e) && TextUtils.equals(this.f, zgbVar.f))) {
            return this.a != 10 || this.q == zgbVar.q;
        }
        return false;
    }
}
