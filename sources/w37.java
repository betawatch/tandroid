// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class w37 implements h47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i47 b;
    public final /* synthetic */ int c;

    public /* synthetic */ w37(i47 i47Var, int i, byte b) {
        this.a = b;
        this.b = i47Var;
        this.c = i;
    }

    @Override // h47
    public final void a(p27 p27Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                q37 q37Var = i47Var.j;
                q37Var.t();
                po8 po8Var = q37Var.t;
                int i3 = g86.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 == 2 || i2 == 3) {
                        i = 2;
                    } else {
                        ood.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                po8Var.n0(i);
                break;
            default:
                q37 q37Var2 = i47Var.j;
                q37Var2.t();
                po8 po8Var2 = q37Var2.t;
                int i4 = g86.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        jh6.j(op9.k(i2, "Unrecognized ShuffleMode: "));
                        break;
                    } else {
                        z = true;
                    }
                }
                po8Var2.v(z);
                break;
        }
    }
}
