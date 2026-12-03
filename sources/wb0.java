// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb0 implements md, yn2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc0 b;

    public /* synthetic */ wb0(lc0 lc0Var, byte b) {
        this.a = b;
        this.b = lc0Var;
    }

    @Override // yn2
    public final void c(int i, int i2, boolean z) {
        lc0 lc0Var = this.b;
        if (i2 == 0) {
            gc0 gc0Var = lc0Var.Z;
            int i3 = gc0Var.c;
            if (i3 != i && (i3 == 0 || i == 0)) {
                gc0 a = gc0Var.a();
                lc0Var.Z = a;
                lc0Var.a.b(a, true);
                lc0Var.s0();
            }
            lc0Var.Z.c = i;
        } else if (i2 == 1) {
            gc0 gc0Var2 = lc0Var.Z;
            int i4 = gc0Var2.d;
            if (i4 != i && (i4 == 0 || i == 0)) {
                gc0 a2 = gc0Var2.a();
                lc0Var.Z = a2;
                lc0Var.a.b(a2, true);
                lc0Var.s0();
            }
            lc0Var.Z.d = i;
        } else if (i2 == 2) {
            gc0 gc0Var3 = lc0Var.Z;
            int i5 = gc0Var3.e;
            if (i5 != i && (i5 == 0 || i == 0)) {
                gc0 a3 = gc0Var3.a();
                lc0Var.Z = a3;
                lc0Var.a.b(a3, true);
                lc0Var.s0();
            }
            lc0Var.Z.e = i;
        } else if (i2 == 3) {
            gc0 gc0Var4 = lc0Var.Z;
            int i6 = gc0Var4.f;
            if (i6 != i && (i6 == 0 || i == 0)) {
                gc0 a4 = gc0Var4.a();
                lc0Var.Z = a4;
                lc0Var.a.b(a4, true);
                lc0Var.s0();
            }
            lc0Var.Z.f = i;
        }
        es7.e().k(es7.u4, new Object[0]);
        lc0Var.a.invalidate();
    }

    @Override // yn2
    public final int d(int i) {
        return 0;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        lc0 lc0Var = this.b;
        switch (b) {
            case 0:
                lc0Var.finishFragment();
                break;
            default:
                lc0Var.finishFragment();
                break;
        }
    }

    @Override // yn2
    public final void a(boolean z) {
    }

    @Override // yn2
    public final void b() {
    }
}
