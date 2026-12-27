// default package

import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.webkit.WebView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.telegram.messenger.ImageReceiver;
import org.telegram.utils.twidget.WidgetEngineService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class xxe implements bye, tz5, ve, g6f, OnCompleteListener, v0c, cr9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xxe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bye
    public final void a(float f, float f2, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cye) obj).M.setShadowLayer(f * 2.0f, f2, -0.0f, gr2.p(i, Math.round(Color.alpha(i) * 0.5f)));
                break;
            default:
                ((hp) obj).s(f, f2, i);
                break;
        }
    }

    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        ocf ocfVar = (ocf) this.b;
        kcf kcfVar = (kcf) obj;
        kcfVar.getClass();
        xcf xcfVar = new xcf((TaskCompletionSource) obj2);
        vcf vcfVar = (vcf) kcfVar.k();
        hq hqVar = new hq(new nu2(-1, -1, 0, true), false);
        hqVar.c = false;
        rcf rcfVar = (rcf) vcfVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.firebase.pnv.internal.IFpnvService");
        int i = sbf.a;
        obtain.writeStrongBinder(xcfVar);
        obtain.writeInt(1);
        ocfVar.writeToParcel(obtain, 0);
        obtain.writeInt(1);
        hqVar.writeToParcel(obtain, 0);
        Parcel obtain2 = Parcel.obtain();
        try {
            rcfVar.a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    public final InputStream b(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                ZipFile zipFile = (ZipFile) obj;
                String str2 = WidgetEngineService.b;
                ZipEntry entry = zipFile.getEntry("assets/WidgetSandbox/".concat(str));
                if (entry != null) {
                    return zipFile.getInputStream(entry);
                }
                throw new FileNotFoundException(str);
            default:
                String str3 = WidgetEngineService.b;
                return ((AssetManager) obj).open("WidgetSandbox/".concat(str));
        }
    }

    @Override // g6f
    public final void c(WebView webView, rz rzVar, Uri uri, boolean z, x76 x76Var) {
        x76 x76Var2;
        x5f x5fVar = (x5f) this.b;
        if (webView == x5fVar.o && z && uri != null && x5fVar.f.equals(uri.toString()) && x5fVar.j(webView)) {
            boolean z2 = rzVar.b;
            if (z2) {
                if (z2) {
                    synchronized (x5fVar.a) {
                        if (x5fVar.u || (x76Var2 = x5fVar.p) == null || x76Var2 != x76Var) {
                            return;
                        }
                        rzVar.a(1);
                        byte[] bArr = (byte[]) rzVar.d;
                        Objects.requireNonNull(bArr);
                        x5fVar.k.execute(new f4f(x5fVar, bArr, (byte) 8));
                        return;
                    }
                }
                return;
            }
            rzVar.a(0);
            String str = (String) rzVar.c;
            if (x5fVar.q || str == null || !str.startsWith("tproxy-base64:")) {
                x5fVar.i(str, x76Var);
                return;
            }
            synchronized (x5fVar.a) {
                if (!x5fVar.u && x5fVar.r && x5fVar.p == x76Var) {
                    if (str.length() - 14 > 1398112) {
                        x5fVar.h();
                    } else {
                        x5fVar.k.execute(new f4f(x5fVar, str, (byte) 7));
                    }
                }
            }
        }
    }

    @Override // v0c
    public final Object f() {
        ira iraVar = (ira) this.b;
        Iterator it = ((Iterable) ((w9a) iraVar.c).d(new jv9((byte) 23))).iterator();
        while (it.hasNext()) {
            ((t63) iraVar.d).A((ld0) it.next(), 1, false);
        }
        return null;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ((f0f) this.b).l0();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ((maf) obj).b.trySetResult(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ((tze) this.b).d0.h0();
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }
}
