// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class wcf {
    public static bs4 e(bs4[] bs4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        bs4 bs4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (bs4 bs4Var2 : bs4VarArr) {
            int abs = (Math.abs(bs4Var2.c - i2) << 1) + (bs4Var2.d == z ? 0 : 1);
            if (bs4Var == null || i3 > abs) {
                bs4Var = bs4Var2;
                i3 = abs;
            }
        }
        return bs4Var;
    }

    public abstract Typeface a(Context context, xr4 xr4Var, Resources resources, int i);

    public abstract Typeface b(Context context, bs4[] bs4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = xcf.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (xcf.a(c, resources, i)) {
                typeface = Typeface.createFromFile(c.getPath());
            }
        } catch (RuntimeException unused) {
        } catch (Throwable th) {
            c.delete();
            throw th;
        }
        c.delete();
        return typeface;
    }
}
