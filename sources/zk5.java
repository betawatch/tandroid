// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zk5 extends f6f {
    public final /* synthetic */ ul5 a;

    public zk5(ul5 ul5Var) {
        this.a = ul5Var;
    }

    @Override // f6f
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // f6f
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ul5 ul5Var = this.a;
        pl5 pl5Var = ul5Var.H1;
        int i8 = pl5Var.x;
        if (i8 >= 0) {
            if (i == ul5Var.V4) {
                if (i2 != i8) {
                    if (i2 != i8) {
                        return false;
                    }
                }
                return true;
            }
            if (i2 == i8) {
                return false;
            }
        }
        int i9 = pl5Var.y;
        if (i9 >= 0) {
            if (i == ul5Var.i5) {
                if (i2 != i9) {
                    if (i2 != i9) {
                        return false;
                    }
                }
                return true;
            }
            if (i2 == i9) {
                return false;
            }
        }
        int i10 = pl5Var.H;
        if (i10 >= 0) {
            if (i == ul5Var.j5) {
                if (i2 != i10) {
                    if (i2 != i10) {
                        return false;
                    }
                }
                return true;
            }
            if (i2 == i10) {
                return false;
            }
        }
        int i11 = pl5Var.O;
        if (i11 >= 0) {
            if (i == ul5Var.U4) {
                if (i2 != i11) {
                    if (i2 != i11) {
                        return false;
                    }
                }
                return true;
            }
            if (i2 == i11) {
                return false;
            }
        }
        int i12 = pl5Var.N;
        if (i12 >= 0) {
            if (i == ul5Var.h5) {
                if (i2 != i12) {
                    if (i2 != i12) {
                        return false;
                    }
                }
                return true;
            }
            if (i2 == i12) {
                return false;
            }
        }
        int i13 = pl5Var.M;
        if (i13 < 0 || i13 != i2 || i != ul5Var.g5) {
            int i14 = ul5Var.B2 - 1;
            int i15 = pl5Var.J - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else {
                if (i2 == i15) {
                    return false;
                }
                if (i2 >= pl5Var.K && i2 < pl5Var.L && i >= (i7 = ul5Var.e5) && i < ul5Var.f5) {
                    return ((eh2) ul5Var.x2.get(i - i7)).equals((eh2) ul5Var.i2.get(i2 - pl5Var.K));
                }
                if (i2 < pl5Var.d || i2 >= pl5Var.e || i < (i6 = ul5Var.W4) || i >= ul5Var.X4) {
                    if (i2 >= pl5Var.f && i2 < pl5Var.h && i >= (i5 = ul5Var.Y4) && i < ul5Var.Z4) {
                        return ((Long) ul5Var.y2.get(i - i5)).equals((Long) ul5Var.S2.j.get(i2 - pl5Var.f));
                    }
                    if (i2 >= pl5Var.n && i2 < pl5Var.r && i >= (i4 = ul5Var.a5) && i < ul5Var.b5) {
                        return ((Long) ul5Var.z2.get(i - i4)).equals((Long) ul5Var.S2.m.get(i2 - pl5Var.n));
                    }
                    if (i2 < pl5Var.s || i2 >= pl5Var.w || i < (i3 = ul5Var.c5) || i >= ul5Var.d5) {
                        return false;
                    }
                    return ((Long) ul5Var.A2.get(i - i3)).equals((Long) ul5Var.S2.l.get(i2 - pl5Var.s));
                }
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ul5Var.w2.get(i - i6);
                if (qh7.F1(groupCallParticipant.peer) != qh7.F1(((TLRPC.GroupCallParticipant) ul5Var.S2.g.get(i2 - pl5Var.d)).peer)) {
                    return false;
                }
                if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // f6f
    public final int c() {
        return this.a.H1.J;
    }

    @Override // f6f
    public final int d() {
        return this.a.B2;
    }
}
