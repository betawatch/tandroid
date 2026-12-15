// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class x59 implements hnc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public re4 d;
    public final gz7 e;

    public /* synthetic */ x59(gz7 gz7Var, byte b) {
        this.a = b;
        this.e = gz7Var;
    }

    @Override // hnc
    public final hnc b(String str) {
        byte b = this.a;
        gz7 gz7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new o64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((v59) gz7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new o64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((rnd) gz7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new o64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hod) gz7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new o64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hyd) gz7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new o64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((l0e) gz7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // hnc
    public final hnc c(boolean z) {
        byte b = this.a;
        gz7 gz7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new o64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((v59) gz7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new o64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((rnd) gz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new o64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hod) gz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new o64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hyd) gz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new o64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((l0e) gz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
