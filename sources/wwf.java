// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class wwf {
    public static final ywf a;

    static {
        ywf dm5Var;
        try {
            dm5Var = new x6b(f01.a(WebViewProviderFactoryBoundaryInterface.class, o2i.a()), (byte) 10);
        } catch (ClassNotFoundException unused) {
            dm5Var = new dm5((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            wte.l(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            wte.l(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            wte.l(e);
            return;
        }
        a = dm5Var;
    }
}
