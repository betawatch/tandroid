// default package

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vdh extends ci0 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ byte[] r;
    public final /* synthetic */ String s;
    public final Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vdh(nfg nfgVar, byte[] bArr, String str) {
        super(is9.a, nfgVar);
        this.r = bArr;
        this.s = str;
        this.t = new emi(this);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, di0
    public final /* bridge */ /* synthetic */ void a(ve9 ve9Var) {
        switch (this.q) {
            case 0:
                a(ve9Var);
                break;
            default:
                a(ve9Var);
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ ve9 d(Status status) {
        switch (this.q) {
            case 0:
                return new rfh(status, -1);
            default:
                return new jki(status, null);
        }
    }

    @Override // ci0
    public final void n(a35 a35Var) {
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
                qch qchVar = (qch) ((lxh) a35Var).k();
                iwh iwhVar = new iwh();
                iwhVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(qchVar.c);
                int i = jug.a;
                obtain.writeStrongBinder(iwhVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    qchVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                zjg zjgVar = (zjg) a35Var;
                emi emiVar = (emi) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = zjgVar.F;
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
                jph jphVar = (jph) zjgVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = hug.a;
                if (emiVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(emiVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    jphVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vdh(nfg nfgVar, String str, String str2, byte[] bArr) {
        super(r5g.a, nfgVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
