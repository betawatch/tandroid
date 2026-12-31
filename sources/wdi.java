// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class wdi {
    public static mq4 e(mq4[] mq4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        mq4 mq4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (mq4 mq4Var2 : mq4VarArr) {
            int abs = (Math.abs(mq4Var2.c - i2) << 1) + (mq4Var2.d == z ? 0 : 1);
            if (mq4Var == null || i3 > abs) {
                mq4Var = mq4Var2;
                i3 = abs;
            }
        }
        return mq4Var;
    }

    public abstract Typeface a(Context context, iq4 iq4Var, Resources resources, int i);

    public abstract Typeface b(Context context, mq4[] mq4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = ydi.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (ydi.a(c, resources, i)) {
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
