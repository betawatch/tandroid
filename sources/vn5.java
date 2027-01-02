// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vn5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public vn5(float f, int i, String str, String str2) {
        int i2 = gph.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vn5)) {
            return false;
        }
        vn5 vn5Var = (vn5) obj;
        return y5i.a(this.a, vn5Var.a) && Float.compare(this.b, vn5Var.b) == 0 && this.c == vn5Var.c && y5i.a(this.d, vn5Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        mlf mlfVar = new mlf(vn5.class.getSimpleName(), (byte) 18);
        byte b = 15;
        mlf mlfVar2 = new mlf(b);
        ((mlf) mlfVar.d).d = mlfVar2;
        mlfVar.d = mlfVar2;
        mlfVar2.c = this.a;
        mlfVar2.b = "text";
        String valueOf = String.valueOf(this.b);
        rog rogVar = new rog(b);
        ((mlf) mlfVar.d).d = rogVar;
        mlfVar.d = rogVar;
        rogVar.c = valueOf;
        rogVar.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        rog rogVar2 = new rog(b);
        ((mlf) mlfVar.d).d = rogVar2;
        rogVar2.c = valueOf2;
        rogVar2.b = "index";
        mlf mlfVar3 = new mlf(b);
        rogVar2.d = mlfVar3;
        mlfVar.d = mlfVar3;
        mlfVar3.c = this.d;
        mlfVar3.b = "mid";
        return mlfVar.toString();
    }
}
