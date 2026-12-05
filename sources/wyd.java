// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class wyd implements s9, hg9, hle, whd {
    public Object a;

    public /* synthetic */ wyd(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + c());
    }

    @Override // hg9
    public final void accept(Object obj, Object obj2) {
        n74 n74Var = (n74) this.a;
        qze qzeVar = new qze((TaskCompletionSource) obj2, (byte) 0);
        nbe nbeVar = (nbe) ((wcf) obj).k();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = xtd.a;
        obtain.writeStrongBinder(qzeVar);
        obtain.writeInt(1);
        n74Var.writeToParcel(obtain, 0);
        nbeVar.a(obtain, 2);
    }

    public final void b(long j) {
        long c = c();
        if (c != j) {
            if (c != -1) {
                if (c != -2) {
                    return;
                } else {
                    c = -2;
                }
            }
            StringBuilder o = xq8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(c);
            throw new IOException(o.toString());
        }
    }

    public final long c() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void d(int i, Object obj, ptf ptfVar) {
        drf drfVar = (drf) this.a;
        drfVar.i(i, 3);
        ptfVar.g((fqf) obj, drfVar.a);
        drfVar.i(i, 4);
    }

    public final void e(int i, Object obj, xne xneVar) {
        a9e a9eVar = (a9e) this.a;
        a9eVar.m(i, 3);
        xneVar.f((q4e) obj, a9eVar.a);
        a9eVar.m(i, 4);
    }

    public final void f(int i, Object obj, ptf ptfVar) {
        fqf fqfVar = (fqf) obj;
        drf drfVar = (drf) this.a;
        drfVar.j((i << 3) | 2);
        drfVar.j(fqfVar.a(ptfVar));
        ptfVar.g(fqfVar, drfVar.a);
    }

    @Override // whd
    public final void g(Bitmap bitmap) {
        ((gtf) this.a).e(3, bitmap);
    }

    public final void h(int i, Object obj, xne xneVar) {
        q4e q4eVar = (q4e) obj;
        a9e a9eVar = (a9e) this.a;
        a9eVar.o((i << 3) | 2);
        a9eVar.o(q4eVar.b(xneVar));
        xneVar.f(q4eVar, a9eVar.a);
    }

    @Override // s9
    public final void k(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        r9 r9Var = (r9) obj;
        Intent intent = r9Var.b;
        int i = wtd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = r9Var.a;
        if (i2 != -1 || i != 0) {
            wtd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // hle
    public final rne zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            hle hleVar = ((hle[]) this.a)[i];
            if (hleVar.zzc(cls)) {
                return hleVar.zzb(cls);
            }
        }
        ucc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // hle
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((hle[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
