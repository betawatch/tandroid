// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class vhd {
    public static final vhd b;
    public fl0 a;

    static {
        vhd vhdVar = new vhd();
        vhdVar.a = null;
        b = vhdVar;
    }

    public static fl0 a(Context context) {
        fl0 fl0Var;
        vhd vhdVar = b;
        synchronized (vhdVar) {
            fl0Var = vhdVar.a;
            if (fl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                fl0Var = new fl0(context, (byte) 2);
                vhdVar.a = fl0Var;
            }
        }
        return fl0Var;
    }
}
