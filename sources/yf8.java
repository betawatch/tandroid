// default package

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yf8 {
    public final /* synthetic */ TLRPC.SecureValueType a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ rg8 d;

    public yf8(rg8 rg8Var, TLRPC.SecureValueType secureValueType, boolean z, int i) {
        this.d = rg8Var;
        this.a = secureValueType;
        this.b = z;
        this.c = i;
    }

    public static q3c a(nfa nfaVar) {
        if (nfaVar.d == null) {
            r3c r3cVar = new r3c();
            TLRPC.TL_secureFile tL_secureFile = nfaVar.b;
            r3cVar.id = tL_secureFile.id;
            r3cVar.access_hash = tL_secureFile.access_hash;
            return r3cVar;
        }
        s3c s3cVar = new s3c();
        TLRPC.TL_inputFile tL_inputFile = nfaVar.d;
        s3cVar.id = tL_inputFile.id;
        s3cVar.parts = tL_inputFile.parts;
        s3cVar.md5_checksum = tL_inputFile.md5_checksum;
        s3cVar.file_hash = nfaVar.f;
        s3cVar.secret = nfaVar.e;
        return s3cVar;
    }

    public static void b(nfa nfaVar, TLRPC.TL_secureFile tL_secureFile) {
        gk4.I(aee.w0);
        File L = gk4.L(nfaVar);
        String str = nfaVar.b.dc_id + "_" + nfaVar.b.id;
        gk4.I(aee.w0);
        File L2 = gk4.L(tL_secureFile);
        String str2 = tL_secureFile.dc_id + "_" + tL_secureFile.id;
        L.renameTo(L2);
        lz5.z().P(str, str2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(w6c w6cVar, String str, String str2, w6c w6cVar2, String str3, ArrayList arrayList, nfa nfaVar, ArrayList arrayList2, nfa nfaVar2, nfa nfaVar3, Runnable runnable, ts4 ts4Var) {
        TLRPC.TL_inputSecureValue tL_inputSecureValue;
        u6c u6cVar;
        TLRPC.TL_inputSecureValue tL_inputSecureValue2;
        int i;
        boolean isEmpty = TextUtils.isEmpty(str2);
        rg8 rg8Var = this.d;
        if (!isEmpty) {
            tL_inputSecureValue = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue.type = w6cVar.type;
            tL_inputSecureValue.flags |= 1;
            iq2 l1 = rg8Var.l1(an.k1(str2));
            n6c n6cVar = new n6c();
            tL_inputSecureValue.data = n6cVar;
            n6cVar.data = (byte[]) l1.d;
            n6cVar.data_hash = (byte[]) l1.e;
            n6cVar.secret = (byte[]) l1.b;
        } else if (TextUtils.isEmpty(str)) {
            tL_inputSecureValue = null;
        } else {
            TLRPC.SecureValueType secureValueType = this.a;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
                t6c t6cVar = new t6c();
                t6cVar.email = str;
                u6cVar = t6cVar;
            } else {
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePhone)) {
                    return;
                }
                u6c u6cVar2 = new u6c();
                u6cVar2.phone = str;
                u6cVar = u6cVar2;
            }
            TLRPC.TL_inputSecureValue tL_inputSecureValue3 = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue3.type = w6cVar.type;
            tL_inputSecureValue3.flags |= 32;
            tL_inputSecureValue3.plain_data = u6cVar;
            tL_inputSecureValue = tL_inputSecureValue3;
        }
        boolean z = this.b;
        if (!z && tL_inputSecureValue == null) {
            if (ts4Var != null) {
                ts4Var.Y(null, null);
                return;
            }
            return;
        }
        if (w6cVar2 != null) {
            TLRPC.TL_inputSecureValue tL_inputSecureValue4 = new TLRPC.TL_inputSecureValue();
            tL_inputSecureValue4.type = w6cVar2.type;
            if (!TextUtils.isEmpty(str3)) {
                tL_inputSecureValue4.flags |= 1;
                iq2 l12 = rg8Var.l1(an.k1(str3));
                n6c n6cVar2 = new n6c();
                tL_inputSecureValue4.data = n6cVar2;
                n6cVar2.data = (byte[]) l12.d;
                n6cVar2.data_hash = (byte[]) l12.e;
                n6cVar2.secret = (byte[]) l12.b;
            }
            if (nfaVar2 != null) {
                tL_inputSecureValue4.front_side = a(nfaVar2);
                tL_inputSecureValue4.flags |= 2;
            }
            if (nfaVar3 != null) {
                tL_inputSecureValue4.reverse_side = a(nfaVar3);
                tL_inputSecureValue4.flags |= 4;
            }
            if (nfaVar != null) {
                tL_inputSecureValue4.selfie = a(nfaVar);
                tL_inputSecureValue4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                tL_inputSecureValue4.flags |= 64;
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_inputSecureValue4.translation.add(a((nfa) arrayList2.get(i2)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                tL_inputSecureValue4.flags |= 16;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    tL_inputSecureValue4.files.add(a((nfa) arrayList.get(i3)));
                }
            }
            if (!z) {
                tL_inputSecureValue2 = tL_inputSecureValue4;
                qsc qscVar = new qsc();
                qscVar.value = tL_inputSecureValue;
                qscVar.secure_secret_id = rg8Var.f1;
                i = ((e) rg8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(qscVar, new xf8(this, ts4Var, str, qscVar, w6cVar2, w6cVar, arrayList, nfaVar, nfaVar2, nfaVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
            }
            tL_inputSecureValue = tL_inputSecureValue4;
        }
        tL_inputSecureValue2 = null;
        qsc qscVar2 = new qsc();
        qscVar2.value = tL_inputSecureValue;
        qscVar2.secure_secret_id = rg8Var.f1;
        i = ((e) rg8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(qscVar2, new xf8(this, ts4Var, str, qscVar2, w6cVar2, w6cVar, arrayList, nfaVar, nfaVar2, nfaVar3, arrayList2, str2, str3, runnable, this, tL_inputSecureValue2));
    }
}
