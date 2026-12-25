// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xre extends fj0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xre(itd itdVar, byte[] bArr, String str) {
        super(s9a.a, itdVar);
        this.r = bArr;
        this.s = str;
        this.t = new i0g(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, gj0
    public final /* bridge */ /* synthetic */ void a(vu9 vu9Var) {
        switch (this.q) {
            case 0:
                a(vu9Var);
                break;
            default:
                a(vu9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ vu9 d(Status status) {
        switch (this.q) {
            case 0:
                return new tte(status, -1);
            default:
                return new myf(status, null);
        }
    }

    @Override // fj0
    public final void n(vb5 vb5Var) {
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
                sqe sqeVar = (sqe) ((obf) vb5Var).k();
                laf lafVar = new laf();
                lafVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(sqeVar.c);
                int i = j8e.a;
                obtain.writeStrongBinder(lafVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    sqeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                zxd zxdVar = (zxd) vb5Var;
                i0g i0gVar = (i0g) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = zxdVar.F;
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
                m3f m3fVar = (m3f) zxdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = h8e.a;
                if (i0gVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(i0gVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    m3fVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xre(itd itdVar, String str, String str2, byte[] bArr) {
        super(fjd.a, itdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
