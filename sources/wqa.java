// default package

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wqa {
    public static final up9 d;
    public static final up9 e;
    public static final up9 f;
    public static final up9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        d = up9Var;
        e = r06.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        g1h.a(7, objArr);
        f = r06.o(7, objArr);
        g = up9Var;
        String str = ufe.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public wqa(int i2) {
        v2h.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", i2 != 0);
        this.a = i2;
        this.b = "";
        this.c = Bundle.EMPTY;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putInt(h, this.a);
        bundle.putString(i, this.b);
        bundle.putBundle(j, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wqa)) {
            return false;
        }
        wqa wqaVar = (wqa) obj;
        return this.a == wqaVar.a && TextUtils.equals(this.b, wqaVar.b);
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public wqa(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
