// default package

import j$.util.Objects;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zx5 implements e84 {
    public g84 b;
    public byte c;
    public int d;
    public int e;
    public ji7 g;
    public ab3 h;
    public mg2 i;
    public ui7 j;
    public final r18 a = new r18(2);
    public long f = -1;

    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(f84 f84Var, y21 y21Var) {
        String v;
        mg2 mg2Var;
        da9 da9Var;
        int i;
        ji7 ji7Var;
        long j;
        byte b = this.c;
        long j2 = -1;
        r18 r18Var = this.a;
        if (b == 0) {
            r18Var.K(2);
            ((ab3) f84Var).f(r18Var.a, 0, 2, false);
            int H = r18Var.H();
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
            r18Var.K(2);
            ((ab3) f84Var).j(r18Var.a, 0, 2, false);
            this.e = r18Var.H() - 2;
            ((ab3) f84Var).h(2, false);
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    fce.a();
                    return 0;
                }
                if (this.i == null || f84Var != this.h) {
                    ab3 ab3Var = (ab3) f84Var;
                    this.h = ab3Var;
                    this.i = new mg2(ab3Var, this.f);
                }
                ui7 ui7Var = this.j;
                ui7Var.getClass();
                int b2 = ui7Var.b(this.i, y21Var);
                if (b2 == 1) {
                    y21Var.a += this.f;
                }
                return b2;
            }
            long j3 = ((ab3) f84Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                y21Var.a = j4;
                return 1;
            }
            ab3 ab3Var2 = (ab3) f84Var;
            if (!ab3Var2.j(r18Var.a, 0, 1, true)) {
                g();
                return 0;
            }
            ab3Var2.f = 0;
            if (this.j == null) {
                this.j = new ui7(kcb.E, 8);
            }
            mg2 mg2Var2 = new mg2(ab3Var2, this.f);
            this.i = mg2Var2;
            if (!this.j.c(mg2Var2)) {
                g();
                return 0;
            }
            ui7 ui7Var2 = this.j;
            long j5 = this.f;
            g84 g84Var = this.b;
            g84Var.getClass();
            ui7Var2.f(new mg2(j5, g84Var, (byte) 10));
            ji7 ji7Var2 = this.g;
            ji7Var2.getClass();
            g84 g84Var2 = this.b;
            g84Var2.getClass();
            p8f D1 = g84Var2.D1(1024, 4);
            vo4 vo4Var = new vo4();
            vo4Var.r = ch7.n("image/jpeg");
            vo4Var.l = new tg7(ji7Var2);
            dja.s(vo4Var, D1);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            r18 r18Var2 = new r18(this.e);
            ((ab3) f84Var).f(r18Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(r18Var2.v()) && (v = r18Var2.v()) != null) {
                long j6 = ((ab3) f84Var).c;
                if (j6 != -1) {
                    try {
                        mg2Var = jrg.a(v);
                    } catch (NumberFormatException | XmlPullParserException | u18 unused) {
                        dog.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        mg2Var = null;
                    }
                    if (mg2Var != null && (i = (da9Var = (da9) mg2Var.c).d) >= 2) {
                        int i2 = i - 1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        while (i2 >= 0) {
                            hi7 hi7Var = (hi7) da9Var.get(i2);
                            String str = hi7Var.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            long j11 = j2;
                            if (i2 == 0) {
                                j6 -= hi7Var.d;
                                j = 0;
                            } else {
                                j = j6 - hi7Var.c;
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
                            ji7Var = new ji7(j7, j8, mg2Var.b, j9, j10);
                            this.g = ji7Var;
                            if (ji7Var != null) {
                                this.f = ji7Var.d;
                            }
                        }
                    }
                }
                ji7Var = null;
                this.g = ji7Var;
                if (ji7Var != null) {
                }
            }
        } else {
            ((ab3) f84Var).h(this.e, false);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        String v;
        r18 r18Var = this.a;
        r18Var.K(2);
        ((ab3) f84Var).j(r18Var.a, 0, 2, false);
        if (r18Var.H() == 65496) {
            while (true) {
                ab3 ab3Var = (ab3) f84Var;
                r18Var.K(2);
                ab3Var.j(r18Var.a, 0, 2, false);
                int H = r18Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                r18Var.K(2);
                ab3Var.j(r18Var.a, 0, 2, false);
                int H2 = r18Var.H() - 2;
                if (H2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    ab3Var.a(H2, false);
                } else {
                    r18Var.K(H2);
                    ab3Var.j(r18Var.a, 0, H2, false);
                    if (Objects.equals(r18Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = r18Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(jrg.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // e84
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            ui7 ui7Var = this.j;
            ui7Var.getClass();
            ui7Var.d(j, j2);
        }
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.b = g84Var;
    }

    public final void g() {
        g84 g84Var = this.b;
        g84Var.getClass();
        g84Var.J0();
        this.b.I1(new je0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // e84
    public final void release() {
        ui7 ui7Var = this.j;
        if (ui7Var != null) {
            ui7Var.getClass();
        }
    }

    @Override // e84
    public final e84 a() {
        return this;
    }
}
