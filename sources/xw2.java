// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class xw2 extends c2 implements sw2 {
    public static final ww2 b = new ww2(fh5.b, new vw2((byte) 0));

    public xw2() {
        super(fh5.b);
    }

    public void d(uw2 uw2Var, Runnable runnable) {
        nb3.d.d(uw2Var, runnable);
    }

    public boolean e(uw2 uw2Var) {
        return !(this instanceof nff);
    }

    public xw2 f(int i) {
        u2i.a(i);
        return new v56(this, i);
    }

    @Override // c2, uw2
    public final sw2 get(tw2 tw2Var) {
        sw2 sw2Var;
        tw2Var.getClass();
        if (!(tw2Var instanceof ww2)) {
            if (fh5.b == tw2Var) {
                return this;
            }
            return null;
        }
        ww2 ww2Var = (ww2) tw2Var;
        tw2 tw2Var2 = this.a;
        if ((tw2Var2 == ww2Var || ww2Var.b == tw2Var2) && (sw2Var = (sw2) ww2Var.a.invoke(this)) != null) {
            return sw2Var;
        }
        return null;
    }

    @Override // c2, uw2
    public final uw2 minusKey(tw2 tw2Var) {
        tw2Var.getClass();
        if (tw2Var instanceof ww2) {
            ww2 ww2Var = (ww2) tw2Var;
            tw2 tw2Var2 = this.a;
            if (tw2Var2 != ww2Var && ww2Var.b != tw2Var2) {
                return this;
            }
            if (((sw2) ww2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (fh5.b != tw2Var) {
            return this;
        }
        return j24.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + s83.a(this);
    }
}
