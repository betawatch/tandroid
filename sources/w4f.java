// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class w4f {
    public static final y4f a;

    static {
        y4f qr5Var;
        try {
            qr5Var = new hde(g11.a(WebViewProviderFactoryBoundaryInterface.class, v9h.a()), (byte) 2);
        } catch (ClassNotFoundException unused) {
            qr5Var = new qr5();
        } catch (IllegalAccessException e) {
            e = e;
            mvd.j(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            mvd.j(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            mvd.j(e);
            return;
        }
        a = qr5Var;
    }
}
