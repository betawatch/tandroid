// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yj4 {
    public final int a;
    public final int b;
    public final String c;
    public final byte d;
    public final qic e;
    public TLObject f;
    public wj4 g;
    public boolean h;

    /* JADX WARN: Multi-variable type inference failed */
    public yj4(int i, int i2, String str) {
        this.h = true;
        this.a = i;
        this.c = str;
        this.e = null;
        this.d = i2;
    }

    public final boolean a() {
        byte b = this.d;
        return b == 0 || b == 1 || b == 2 || b == 3 || b == 5;
    }

    public final boolean b(yj4 yj4Var) {
        if (this.d != yj4Var.d) {
            return a() && yj4Var.a();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yj4(int i, int i2, qic qicVar, int i3) {
        this.h = true;
        this.a = i;
        this.b = i2;
        this.e = qicVar;
        this.d = i3;
    }
}
