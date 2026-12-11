// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xu3 implements lx3 {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public xu3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new dac[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // lx3
    public final void b(o58 o58Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (o58Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (o58Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (o58Var.a() == 0) {
                            z = false;
                        } else {
                            if (o58Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = o58Var.b;
                    int a = o58Var.a();
                    for (dac dacVar : (dac[]) this.g) {
                        o58Var.N(i);
                        dacVar.e(a, o58Var);
                    }
                    this.e += a;
                    break;
                }
                break;
            default:
                o58 o58Var2 = (o58) this.f;
                ((dac) this.g).getClass();
                if (this.b) {
                    int a2 = o58Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(o58Var.a, o58Var.b, o58Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            o58Var2.N(0);
                            if (73 != o58Var2.A() || 68 != o58Var2.A() || 51 != o58Var2.A()) {
                                hod.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                break;
                            } else {
                                o58Var2.O(3);
                                this.d = o58Var2.z() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((dac) this.g).e(min2, o58Var);
                    this.e += min2;
                    break;
                }
                break;
        }
    }

    @Override // lx3
    public final void d() {
        switch (this.a) {
            case 0:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
            default:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
        }
    }

    @Override // lx3
    public final void e() {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    g5f.p(this.c != -9223372036854775807L);
                    for (dac dacVar : (dac[]) this.g) {
                        dacVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ((dac) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    g5f.p(this.c != -9223372036854775807L);
                    ((dac) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // lx3
    public final void f() {
        byte b = this.a;
    }

    @Override // lx3
    public final void g(int i, long j) {
        int i2 = i & 4;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    this.b = true;
                    this.c = j;
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    this.b = true;
                    this.c = j;
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
        }
    }

    @Override // lx3
    public final void h(na4 na4Var, tec tecVar) {
        switch (this.a) {
            case 0:
                dac[] dacVarArr = (dac[]) this.g;
                for (int i = 0; i < dacVarArr.length; i++) {
                    sec secVar = (sec) ((List) this.f).get(i);
                    tecVar.a();
                    tecVar.b();
                    dac o0 = na4Var.o0(tecVar.d, 3);
                    rr4 rr4Var = new rr4();
                    tecVar.b();
                    rr4Var.a = tecVar.e;
                    rr4Var.r = tl7.n("video/mp2t");
                    rr4Var.s = tl7.n("application/dvbsubs");
                    rr4Var.v = Collections.singletonList(secVar.b);
                    rr4Var.d = secVar.a;
                    gwb.v(rr4Var, o0);
                    dacVarArr[i] = o0;
                }
                break;
            default:
                tecVar.a();
                tecVar.b();
                dac o02 = na4Var.o0(tecVar.d, 5);
                this.g = o02;
                rr4 rr4Var2 = new rr4();
                tecVar.b();
                rr4Var2.a = tecVar.e;
                rr4Var2.r = tl7.n("video/mp2t");
                rr4Var2.s = tl7.n("application/id3");
                gwb.v(rr4Var2, o02);
                break;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public xu3() {
        this.a = (byte) 1;
        this.f = new o58(10);
        this.c = -9223372036854775807L;
    }
}
