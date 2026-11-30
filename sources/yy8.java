// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yy8 implements qfc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public ob4 d;
    public final vs7 e;

    public /* synthetic */ yy8(vs7 vs7Var, byte b) {
        this.a = b;
        this.e = vs7Var;
    }

    @Override // qfc
    public final qfc b(String str) {
        byte b = this.a;
        vs7 vs7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new x34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((wy8) vs7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new x34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ofd) vs7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new x34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((egd) vs7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new x34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((dqd) vs7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new x34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hsd) vs7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // qfc
    public final qfc c(boolean z) {
        byte b = this.a;
        vs7 vs7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new x34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((wy8) vs7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new x34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ofd) vs7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new x34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((egd) vs7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new x34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((dqd) vs7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new x34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hsd) vs7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
