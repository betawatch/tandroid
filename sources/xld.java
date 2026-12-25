// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class xld {
    public static final zld a;

    static {
        zld xr5Var;
        try {
            xr5Var = new ef9((WebViewProviderFactoryBoundaryInterface) l11.a(WebViewProviderFactoryBoundaryInterface.class, oqf.a()), (byte) 26);
        } catch (ClassNotFoundException unused) {
            xr5Var = new xr5();
        } catch (IllegalAccessException e) {
            e = e;
            qac.k(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            qac.k(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            qac.k(e);
            return;
        }
        a = xr5Var;
    }
}
