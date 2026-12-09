// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yy7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public yy7(xy7 xy7Var) {
        boolean z;
        boolean e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = xy7Var.a;
        ByteBuffer byteBuffer = xy7Var.b;
        boolean z2 = true;
        p5f.f(b4 == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        kf1 kf1Var = new kf1(remaining, bArr);
        this.g = kf1Var.f(3);
        kf1Var.m();
        boolean e2 = kf1Var.e();
        this.a = e2;
        if (e2) {
            kf1Var.f(5);
            this.b = false;
            this.h = false;
        } else {
            if (kf1Var.e()) {
                kf1Var.n(64);
                if (kf1Var.e()) {
                    int i = 0;
                    while (!kf1Var.e()) {
                        i++;
                    }
                    if (i < 32) {
                        kf1Var.n(i);
                    }
                }
                boolean e3 = kf1Var.e();
                this.b = e3;
                if (e3) {
                    kf1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.h = kf1Var.e();
            int f = kf1Var.f(5);
            for (int i2 = 0; i2 <= f; i2++) {
                kf1Var.n(12);
                if (i2 == 0) {
                    if (kf1Var.f(5) > 7) {
                        kf1Var.e();
                    }
                } else if (kf1Var.f(5) > 7) {
                    kf1Var.m();
                }
                if (this.b) {
                    kf1Var.m();
                }
                if (this.h && kf1Var.e()) {
                    if (i2 == 0) {
                        kf1Var.f(4);
                    } else {
                        kf1Var.n(4);
                    }
                }
            }
        }
        int f2 = kf1Var.f(4);
        int f3 = kf1Var.f(4);
        kf1Var.n(f2 + 1);
        kf1Var.n(f3 + 1);
        if (this.a) {
            this.c = false;
            z = false;
        } else {
            z = kf1Var.e();
            this.c = z;
        }
        if (z) {
            kf1Var.n(4);
            kf1Var.n(3);
        }
        kf1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            kf1Var.n(4);
            boolean e4 = kf1Var.e();
            if (e4) {
                kf1Var.n(2);
            }
            if (kf1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = kf1Var.e();
                this.d = e;
            }
            if (!e) {
                this.e = true;
            } else if (kf1Var.e()) {
                this.e = true;
            } else {
                this.e = kf1Var.e();
            }
            if (e4) {
                this.f = kf1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        kf1Var.n(3);
        boolean e5 = (this.g == 2 && kf1Var.e()) ? kf1Var.e() : false;
        boolean e6 = this.g != 1 ? kf1Var.e() : false;
        if (kf1Var.e()) {
            b2 = (byte) kf1Var.f(8);
            b3 = (byte) kf1Var.f(8);
            b = (byte) kf1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (e6) {
            kf1Var.m();
        } else if (b2 != 1 || b3 != 13 || b != 0) {
            kf1Var.m();
            int i3 = this.g;
            if (i3 == 0) {
                r1 = true;
            } else if (i3 == 1) {
                z2 = false;
            } else if (e5) {
                boolean e7 = kf1Var.e();
                z2 = e7 ? kf1Var.e() : false;
                r1 = e7;
            } else {
                z2 = false;
                r1 = true;
            }
            if (r1 && z2) {
                kf1Var.f(2);
            }
        }
        kf1Var.m();
    }
}
