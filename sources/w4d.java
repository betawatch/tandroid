// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class w4d {
    public static final y4d a;

    static {
        y4d tk2Var;
        try {
            tk2Var = new ru8((WebViewProviderFactoryBoundaryInterface) bz0.a(WebViewProviderFactoryBoundaryInterface.class, u8f.a()), (byte) 23);
        } catch (ClassNotFoundException unused) {
            tk2Var = new tk2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            rmb.h(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            rmb.h(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            rmb.h(e);
            return;
        }
        a = tk2Var;
    }
}
