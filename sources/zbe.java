// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zbe extends hh0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zbe(gdd gddVar, byte[] bArr, String str) {
        super(cy9.a, gddVar);
        this.r = bArr;
        this.s = str;
        this.t = new nkf(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, ih0
    public final /* bridge */ /* synthetic */ void a(tj9 tj9Var) {
        switch (this.q) {
            case 0:
                a(tj9Var);
                break;
            default:
                a(tj9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ tj9 d(Status status) {
        switch (this.q) {
            case 0:
                return new vde(status, -1);
            default:
                return new rif(status, null);
        }
    }

    @Override // hh0
    public final void n(n35 n35Var) {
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
                uae uaeVar = (uae) ((rve) n35Var).k();
                oue oueVar = new oue();
                oueVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(uaeVar.c);
                int i = lsd.a;
                obtain.writeStrongBinder(oueVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    uaeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                yhd yhdVar = (yhd) n35Var;
                nkf nkfVar = (nkf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = yhdVar.F;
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
                pne pneVar = (pne) yhdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = jsd.a;
                if (nkfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(nkfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    pneVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zbe(gdd gddVar, String str, String str2, byte[] bArr) {
        super(e3d.a, gddVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
