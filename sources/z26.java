// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z26 implements za4 {
    public bb4 b;
    public byte c;
    public int d;
    public int e;
    public xn7 g;
    public yd3 h;
    public jj2 i;
    public io7 j;
    public final p68 a = new p68(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, e31 e31Var) {
        String v;
        jj2 jj2Var;
        fi9 fi9Var;
        int i;
        xn7 xn7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        p68 p68Var = this.a;
        if (b == 0) {
            p68Var.K(2);
            ((yd3) ab4Var).d(p68Var.a, 0, 2, false);
            int H = p68Var.H();
            this.d = H;
            if (H == 65498) {
                if (this.f != -1) {
                    this.c = (byte) 4;
                    return 0;
                }
                g();
                return 0;
            }
            if ((H < 65488 || H > 65497) && H != 65281) {
                this.c = (byte) 1;
            }
            return 0;
        }
        if (b == 1) {
            p68Var.K(2);
            ((yd3) ab4Var).f(p68Var.a, 0, 2, false);
            this.e = p68Var.H() - 2;
            ((yd3) ab4Var).l(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    irb.a();
                    return 0;
                }
                if (this.i == null || ab4Var != this.h) {
                    yd3 yd3Var = (yd3) ab4Var;
                    this.h = yd3Var;
                    this.i = new jj2(yd3Var, this.f);
                }
                io7 io7Var = this.j;
                io7Var.getClass();
                int b2 = io7Var.b(this.i, e31Var);
                if (b2 == 1) {
                    e31Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((yd3) ab4Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                e31Var.a = j4;
                return 1;
            }
            yd3 yd3Var2 = (yd3) ab4Var;
            if (!yd3Var2.f(p68Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            yd3Var2.f = 0;
            if (this.j == null) {
                this.j = new io7(kob.B, 8);
            }
            jj2 jj2Var2 = new jj2(yd3Var2, this.f);
            this.i = jj2Var2;
            if (!this.j.c(jj2Var2)) {
                g();
                return 0;
            }
            io7 io7Var2 = this.j;
            long j5 = this.f;
            bb4 bb4Var = this.b;
            bb4Var.getClass();
            io7Var2.f(new jj2(j5, bb4Var, (byte) 9));
            xn7 xn7Var2 = this.g;
            xn7Var2.getClass();
            bb4 bb4Var2 = this.b;
            bb4Var2.getClass();
            wbc m0 = bb4Var2.m0(1024, 4);
            es4 es4Var = new es4();
            es4Var.r = qm7.n("image/jpeg");
            es4Var.l = new hm7(xn7Var2);
            c4c.v(es4Var, m0);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            p68 p68Var2 = new p68(this.e);
            ((yd3) ab4Var).d(p68Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(p68Var2.v()) && (v = p68Var2.v()) != null) {
                long j6 = ((yd3) ab4Var).c;
                if (j6 != -1) {
                    try {
                        jj2Var = dtd.a(v);
                    } catch (NumberFormatException | XmlPullParserException | s68 unused) {
                        zpd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        jj2Var = null;
                    }
                    if (jj2Var != null && (i = (fi9Var = (fi9) jj2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            vn7 vn7Var = (vn7) fi9Var.get(i2);
                            String str = vn7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= vn7Var.d;
                                j = 0;
                            } else {
                                j = j6 - vn7Var.c;
                            }
                            long j12 = j6;
                            j6 = j;
                            if (z && j6 != j12) {
                                j10 = j12 - j6;
                                j9 = j6;
                            }
                            if (i2 == 0) {
                                j8 = j12;
                                j7 = j6;
                            }
                            i2--;
                            j2 = j11;
                        }
                        long j13 = j2;
                        if (j9 != j13 && j10 != j13 && j7 != j13 && j8 != j13) {
                            xn7Var = new xn7(j7, j8, jj2Var.b, j9, j10);
                            this.g = xn7Var;
                            if (xn7Var != null) {
                                this.f = xn7Var.d;
                            }
                        }
                    }
                }
                xn7Var = null;
                this.g = xn7Var;
                if (xn7Var != null) {
                }
            }
        } else {
            ((yd3) ab4Var).l(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        String v;
        p68 p68Var = this.a;
        p68Var.K(2);
        ((yd3) ab4Var).f(p68Var.a, 0, 2, false);
        if (p68Var.H() == 65496) {
            while (true) {
                yd3 yd3Var = (yd3) ab4Var;
                p68Var.K(2);
                yd3Var.f(p68Var.a, 0, 2, false);
                int H = p68Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                p68Var.K(2);
                yd3Var.f(p68Var.a, 0, 2, false);
                int H2 = p68Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    yd3Var.a(H2, false);
                } else {
                    p68Var.K(H2);
                    yd3Var.f(p68Var.a, 0, H2, false);
                    if (Objects.equals(p68Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = p68Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(dtd.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // za4
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            io7 io7Var = this.j;
            io7Var.getClass();
            io7Var.d(j, j2);
        }
    }

    @Override // za4
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.b = bb4Var;
    }

    public final void g() {
        bb4 bb4Var = this.b;
        bb4Var.getClass();
        bb4Var.C();
        this.b.w0(new zd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // za4
    public final void release() {
        io7 io7Var = this.j;
        if (io7Var != null) {
            io7Var.getClass();
        }
    }

    @Override // za4
    public final za4 a() {
        return this;
    }
}
