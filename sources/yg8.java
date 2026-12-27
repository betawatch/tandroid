// default package

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yg8 {
    public final /* synthetic */ TLRPC.SecureValueType a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ rh8 d;

    public yg8(rh8 rh8Var, TLRPC.SecureValueType secureValueType, boolean z, int i) {
        this.d = rh8Var;
        this.a = secureValueType;
        this.b = z;
        this.c = i;
    }

    public static x4c a(mga mgaVar) {
        if (mgaVar.d == null) {
            y4c y4cVar = new y4c();
            TLRPC.TL_secureFile tL_secureFile = mgaVar.b;
            y4cVar.id = tL_secureFile.id;
            y4cVar.access_hash = tL_secureFile.access_hash;
            return y4cVar;
        }
        z4c z4cVar = new z4c();
        TLRPC.TL_inputFile tL_inputFile = mgaVar.d;
        z4cVar.id = tL_inputFile.id;
        z4cVar.parts = tL_inputFile.parts;
        z4cVar.md5_checksum = tL_inputFile.md5_checksum;
        z4cVar.file_hash = mgaVar.f;
        z4cVar.secret = mgaVar.e;
        return z4cVar;
    }

    public static void b(mga mgaVar, TLRPC.TL_secureFile tL_secureFile) {
        hk4.I(mfe.w0);
        File L = hk4.L(mgaVar);
        String str = mgaVar.b.dc_id + "_" + mgaVar.b.id;
        hk4.I(mfe.w0);
        File L2 = hk4.L(tL_secureFile);
        String str2 = tL_secureFile.dc_id + "_" + tL_secureFile.id;
        L.renameTo(L2);
        nz5.z().P(str, str2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(e8c e8cVar, String str, String str2, e8c e8cVar2, String str3, ArrayList arrayList, mga mgaVar, ArrayList arrayList2, mga mgaVar2, mga mgaVar3, Runnable runnable, us4 us4Var) {
        TLRPC.TL_inputSecureValue tL_inputSecureValue;
        c8c c8cVar;
        TLRPC.TL_inputSecureValue tL_inputSecureValue2;
        int i;
        boolean isEmpty = TextUtils.isEmpty(str2);
        rh8 rh8Var = this.d;
        if (!isEmpty) {
            tL_inputSecureValue = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue.type = e8cVar.type;
            tL_inputSecureValue.flags |= 1;
            jq2 l1 = rh8Var.l1(an.k1(str2));
            v7c v7cVar = new v7c();
            tL_inputSecureValue.data = v7cVar;
            v7cVar.data = (byte[]) l1.d;
            v7cVar.data_hash = (byte[]) l1.e;
            v7cVar.secret = (byte[]) l1.b;
        } else if (TextUtils.isEmpty(str)) {
            tL_inputSecureValue = null;
        } else {
            TLRPC.SecureValueType secureValueType = this.a;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
                b8c b8cVar = new b8c();
                b8cVar.email = str;
                c8cVar = b8cVar;
            } else {
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePhone)) {
                    return;
                }
                c8c c8cVar2 = new c8c();
                c8cVar2.phone = str;
                c8cVar = c8cVar2;
            }
            TLRPC.TL_inputSecureValue tL_inputSecureValue3 = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue3.type = e8cVar.type;
            tL_inputSecureValue3.flags |= 32;
            tL_inputSecureValue3.plain_data = c8cVar;
            tL_inputSecureValue = tL_inputSecureValue3;
        }
        boolean z = this.b;
        if (!z && tL_inputSecureValue == null) {
            if (us4Var != null) {
                us4Var.X(null, null);
                return;
            }
            return;
        }
        if (e8cVar2 != null) {
            TLRPC.TL_inputSecureValue tL_inputSecureValue4 = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue4.type = e8cVar2.type;
            if (!TextUtils.isEmpty(str3)) {
                tL_inputSecureValue4.flags |= 1;
                jq2 l12 = rh8Var.l1(an.k1(str3));
                v7c v7cVar2 = new v7c();
                tL_inputSecureValue4.data = v7cVar2;
                v7cVar2.data = (byte[]) l12.d;
                v7cVar2.data_hash = (byte[]) l12.e;
                v7cVar2.secret = (byte[]) l12.b;
            }
            if (mgaVar2 != null) {
                tL_inputSecureValue4.front_side = a(mgaVar2);
                tL_inputSecureValue4.flags |= 2;
            }
            if (mgaVar3 != null) {
                tL_inputSecureValue4.reverse_side = a(mgaVar3);
                tL_inputSecureValue4.flags |= 4;
            }
            if (mgaVar != null) {
                tL_inputSecureValue4.selfie = a(mgaVar);
                tL_inputSecureValue4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                tL_inputSecureValue4.flags |= 64;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_inputSecureValue4.translation.add(a((mga) arrayList2.get(i2)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                tL_inputSecureValue4.flags |= 16;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    tL_inputSecureValue4.files.add(a((mga) arrayList.get(i3)));
                }
            }
            if (!z) {
                tL_inputSecureValue2 = tL_inputSecureValue4;
                ytc ytcVar = new ytc();
                ytcVar.value = tL_inputSecureValue;
                ytcVar.secure_secret_id = rh8Var.f1;
                i = ((e) rh8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(ytcVar, new xg8(this, us4Var, str, ytcVar, e8cVar2, e8cVar, arrayList, mgaVar, mgaVar2, mgaVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
            }
            tL_inputSecureValue = tL_inputSecureValue4;
        }
        tL_inputSecureValue2 = null;
        ytc ytcVar2 = new ytc();
        ytcVar2.value = tL_inputSecureValue;
        ytcVar2.secure_secret_id = rh8Var.f1;
        i = ((e) rh8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(ytcVar2, new xg8(this, us4Var, str, ytcVar2, e8cVar2, e8cVar, arrayList, mgaVar, mgaVar2, mgaVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
    }
}
