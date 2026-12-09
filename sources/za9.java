// default package

import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class za9 {
    public static final String a;

    static {
        String str = wkc.a;
        a = "0";
    }

    public static za9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = il5.d;
            p5f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(il5.d, false) ? new il5(bundle.getBoolean(il5.e, false)) : new il5();
        }
        if (i == 1) {
            String str3 = oe8.c;
            p5f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(oe8.c, -1.0f);
            return f == -1.0f ? new oe8() : new oe8(f);
        }
        if (i == 2) {
            String str4 = p3b.d;
            p5f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(p3b.d, 5);
            float f2 = bundle.getFloat(p3b.e, -1.0f);
            return f2 == -1.0f ? new p3b(i2) : new p3b(i2, f2);
        }
        if (i != 3) {
            jh6.j(op9.k(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = yzb.d;
        p5f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(yzb.d, false) ? new yzb(bundle.getBoolean(yzb.e, false)) : new yzb();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
