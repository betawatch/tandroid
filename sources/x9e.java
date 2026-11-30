// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class x9e extends jg0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9e(dbd dbdVar, byte[] bArr, String str) {
        super(jw9.a, dbdVar);
        this.r = bArr;
        this.s = str;
        this.t = new kif(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, kg0
    public final /* bridge */ /* synthetic */ void a(zh9 zh9Var) {
        switch (this.q) {
            case 0:
                a(zh9Var);
                break;
            default:
                a(zh9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ zh9 d(Status status) {
        switch (this.q) {
            case 0:
                return new tbe(status, -1);
            default:
                return new ogf(status, null);
        }
    }

    @Override // jg0
    public final void n(v15 v15Var) {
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
                s8e s8eVar = (s8e) ((qte) v15Var).k();
                mse mseVar = new mse();
                mseVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(s8eVar.c);
                int i = hqd.a;
                obtain.writeStrongBinder(mseVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    s8eVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                vfd vfdVar = (vfd) v15Var;
                kif kifVar = (kif) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = vfdVar.F;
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
                nle nleVar = (nle) vfdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = fqd.a;
                if (kifVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(kifVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    nleVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9e(dbd dbdVar, String str, String str2, byte[] bArr) {
        super(b1d.a, dbdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
