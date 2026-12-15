// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class y59 implements jnc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public se4 d;
    public final hz7 e;

    public /* synthetic */ y59(hz7 hz7Var, byte b) {
        this.a = b;
        this.e = hz7Var;
    }

    @Override // jnc
    public final jnc b(String str) {
        byte b = this.a;
        hz7 hz7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((w59) hz7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tnd) hz7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jod) hz7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jyd) hz7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((n0e) hz7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // jnc
    public final jnc c(boolean z) {
        byte b = this.a;
        hz7 hz7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((w59) hz7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tnd) hz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jod) hz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jyd) hz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((n0e) hz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
