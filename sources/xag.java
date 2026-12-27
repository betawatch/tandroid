// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xag extends cj0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xag(icf icfVar, byte[] bArr, String str) {
        super(l9a.a, icfVar);
        this.r = bArr;
        this.s = str;
        this.t = new ijh(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, dj0
    public final /* bridge */ /* synthetic */ void a(ru9 ru9Var) {
        switch (this.q) {
            case 0:
                a(ru9Var);
                break;
            default:
                a(ru9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ ru9 d(Status status) {
        switch (this.q) {
            case 0:
                return new tcg(status, -1);
            default:
                return new mhh(status, null);
        }
    }

    @Override // cj0
    public final void n(rb5 rb5Var) {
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
                t9g t9gVar = (t9g) ((oug) rb5Var).k();
                ltg ltgVar = new ltg();
                ltgVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(t9gVar.c);
                int i = krf.a;
                obtain.writeStrongBinder(ltgVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    t9gVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                ahf ahfVar = (ahf) rb5Var;
                ijh ijhVar = (ijh) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = ahfVar.F;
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
                mmg mmgVar = (mmg) ahfVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = irf.a;
                if (ijhVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(ijhVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    mmgVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xag(icf icfVar, String str, String str2, byte[] bArr) {
        super(g2f.a, icfVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
