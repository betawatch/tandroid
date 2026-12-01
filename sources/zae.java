// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zae extends ug0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zae(gcd gcdVar, byte[] bArr, String str) {
        super(lx9.a, gcdVar);
        this.r = bArr;
        this.s = str;
        this.t = new mjf(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, vg0
    public final /* bridge */ /* synthetic */ void a(dj9 dj9Var) {
        switch (this.q) {
            case 0:
                a(dj9Var);
                break;
            default:
                a(dj9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ dj9 d(Status status) {
        switch (this.q) {
            case 0:
                return new vce(status, -1);
            default:
                return new qhf(status, null);
        }
    }

    @Override // ug0
    public final void n(t25 t25Var) {
        Parcel obtain;
        Parcel obtain2;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        byte b = this.q;
        String str = this.s;
        byte[] bArr = this.r;
        Object obj = this.t;
        switch (b) {
            case 0:
                u9e u9eVar = (u9e) ((sue) t25Var).k();
                ote oteVar = new ote();
                oteVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(u9eVar.c);
                int i = krd.a;
                obtain.writeStrongBinder(oteVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    u9eVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                ygd ygdVar = (ygd) t25Var;
                mjf mjfVar = (mjf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = ygdVar.F;
                    str = "";
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null) {
                            String str2 = (String) bundle.get("com.google.android.safetynet.ATTEST_API_KEY");
                            if (str2 != null) {
                                str = str2;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                pme pmeVar = (pme) ygdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = ird.a;
                if (mjfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(mjfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    pmeVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zae(gcd gcdVar, String str, String str2, byte[] bArr) {
        super(e2d.a, gcdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
