// default package

import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vj0 implements nn6, ox3 {
    public final Context a;

    public vj0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                break;
            case 2:
                this.a = context;
                break;
            case 3:
                this.a = context.getApplicationContext();
                break;
            default:
                context.getClass();
                this.a = context;
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int e(ip4 ip4Var) {
        String str = ip4Var.t;
        if (str == null || !lh7.k(str)) {
            return uv6.a(0, 0, 0, 0);
        }
        String str2 = ip4Var.t;
        String str3 = xec.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return uv6.a(4, 0, 0, 0);
        }
        return uv6.a(1, 0, 0, 0);
    }

    @Override // nn6
    public final on6 a(ep epVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 && ((context = this.a) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new zh7((byte) 27).a(epVar);
        }
        int h = lh7.h(((ip4) epVar.c).t);
        bid.e("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(xec.K(h)));
        qx qxVar = new qx(new px(h, (byte) 0), new px(h, (byte) 1));
        qxVar.b = true;
        return qxVar.a(epVar);
    }

    @Override // ox3
    public final void b(ome omeVar) {
        ur2 ur2Var = new ur2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), ur2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new lv2(this, omeVar, threadPoolExecutor, (byte) 21));
    }

    public final Object c(Context context, c23 c23Var, n18 n18Var) {
        xa1 xa1Var = new xa1(1, use.a(n18Var));
        xa1Var.s();
        CancellationSignal cancellationSignal = new CancellationSignal();
        xa1Var.u(new p23(cancellationSignal, (byte) 0));
        kp9 kp9Var = new kp9((Object) xa1Var, (byte) 23);
        hc hcVar = new hc((byte) 1);
        context.getClass();
        t23 b = ej0.b(new ej0(this.a, (byte) 1), c23Var);
        if (b == null) {
            kp9Var.B(new e13("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            kp9Var.B(new e13("createCredential is not supported on this device", (byte) 3));
        } else {
            b.onCreateCredential(context, c23Var, cancellationSignal, hcVar, kp9Var);
        }
        return xa1Var.q();
    }

    public final void d(Context context, xv4 xv4Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var) {
        executor.getClass();
        t23 b = ej0.b(new ej0(context, (byte) 1), xv4Var);
        if (b == null) {
            q23Var.B(new uv4("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 1));
        } else {
            b.onGetCredential(context, xv4Var, cancellationSignal, executor, q23Var);
        }
    }
}
