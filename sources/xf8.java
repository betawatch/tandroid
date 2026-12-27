// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xf8 implements RequestDelegate {
    public final /* synthetic */ ts4 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ qsc c;
    public final /* synthetic */ w6c d;
    public final /* synthetic */ w6c e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ nfa g;
    public final /* synthetic */ nfa h;
    public final /* synthetic */ nfa i;
    public final /* synthetic */ ArrayList j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ Runnable m;
    public final /* synthetic */ yf8 n;
    public final /* synthetic */ TLRPC.TL_inputSecureValue o;
    public final /* synthetic */ yf8 p;

    public xf8(yf8 yf8Var, ts4 ts4Var, String str, qsc qscVar, w6c w6cVar, w6c w6cVar2, ArrayList arrayList, nfa nfaVar, nfa nfaVar2, nfa nfaVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, yf8 yf8Var2, TLRPC.TL_inputSecureValue tL_inputSecureValue) {
        this.p = yf8Var;
        this.a = ts4Var;
        this.b = str;
        this.c = qscVar;
        this.d = w6cVar;
        this.e = w6cVar2;
        this.f = arrayList;
        this.g = nfaVar;
        this.h = nfaVar2;
        this.i = nfaVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = yf8Var2;
        this.o = tL_inputSecureValue;
    }

    public final void a(final TLRPC.TL_error tL_error, final TLRPC.TL_secureValue tL_secureValue, final TLRPC.TL_secureValue tL_secureValue2) {
        yf8 yf8Var = this.p;
        final boolean z = yf8Var.b;
        final int i = yf8Var.c;
        final ts4 ts4Var = this.a;
        final String str = this.b;
        final qsc qscVar = this.c;
        final w6c w6cVar = this.d;
        final w6c w6cVar2 = this.e;
        final ArrayList arrayList = this.f;
        final nfa nfaVar = this.g;
        final nfa nfaVar2 = this.h;
        final nfa nfaVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        an.h3(new Runnable() { // from class: wf8
            @Override // java.lang.Runnable
            public final void run() {
                w6c w6cVar3;
                int i2;
                rg8 rg8Var = xf8.this.p.d;
                TLRPC.TL_error tL_error2 = tL_error;
                String str4 = str;
                if (tL_error2 != null) {
                    ts4 ts4Var2 = ts4Var;
                    if (ts4Var2 != null) {
                        ts4Var2.Y(tL_error2.text, str4);
                    }
                    i2 = ((e) rg8Var).currentAccount;
                    dl.c0(i2, tL_error2, rg8Var, qscVar, str4);
                    return;
                }
                boolean z2 = z;
                w6c w6cVar4 = w6cVar;
                w6c w6cVar5 = w6cVar2;
                if (!z2) {
                    rg8Var.S1(w6cVar5);
                    rg8Var.S1(w6cVar4);
                } else if (w6cVar4 != null) {
                    rg8Var.S1(w6cVar4);
                } else {
                    rg8Var.S1(w6cVar5);
                }
                TLRPC.TL_secureValue tL_secureValue3 = tL_secureValue;
                if (tL_secureValue3 != null) {
                    rg8Var.H.values.add(tL_secureValue3);
                }
                TLRPC.TL_secureValue tL_secureValue4 = tL_secureValue2;
                if (tL_secureValue4 != null) {
                    rg8Var.H.values.add(tL_secureValue4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        nfa nfaVar4 = (nfa) arrayList3.get(i3);
                        if (nfaVar4.d != null) {
                            int size2 = tL_secureValue3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                TLRPC.SecureFile secureFile = tL_secureValue3.files.get(i4);
                                if (secureFile instanceof TLRPC.TL_secureFile) {
                                    TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) secureFile;
                                    w6cVar3 = w6cVar5;
                                    if (Utilities.d(nfaVar4.e, tL_secureFile.secret, 0)) {
                                        yf8.b(nfaVar4, tL_secureFile);
                                        break;
                                    }
                                } else {
                                    w6cVar3 = w6cVar5;
                                }
                                i4++;
                                w6cVar5 = w6cVar3;
                            }
                        }
                        w6cVar3 = w6cVar5;
                        i3++;
                        w6cVar5 = w6cVar3;
                    }
                }
                w6c w6cVar6 = w6cVar5;
                nfa nfaVar5 = nfaVar;
                if (nfaVar5 != null && nfaVar5.d != null) {
                    TLRPC.SecureFile secureFile2 = tL_secureValue3.selfie;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile2;
                        if (Utilities.d(nfaVar5.e, tL_secureFile2.secret, 0)) {
                            yf8.b(nfaVar5, tL_secureFile2);
                        }
                    }
                }
                nfa nfaVar6 = nfaVar2;
                if (nfaVar6 != null && nfaVar6.d != null) {
                    TLRPC.SecureFile secureFile3 = tL_secureValue3.front_side;
                    if (secureFile3 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile3;
                        if (Utilities.d(nfaVar6.e, tL_secureFile3.secret, 0)) {
                            yf8.b(nfaVar6, tL_secureFile3);
                        }
                    }
                }
                nfa nfaVar7 = nfaVar3;
                if (nfaVar7 != null && nfaVar7.d != null) {
                    TLRPC.SecureFile secureFile4 = tL_secureValue3.reverse_side;
                    if (secureFile4 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile4;
                        if (Utilities.d(nfaVar7.e, tL_secureFile4.secret, 0)) {
                            yf8.b(nfaVar7, tL_secureFile4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        nfa nfaVar8 = (nfa) arrayList4.get(i5);
                        if (nfaVar8.d != null) {
                            int size4 = tL_secureValue3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    TLRPC.SecureFile secureFile5 = tL_secureValue3.translation.get(i6);
                                    if (secureFile5 instanceof TLRPC.TL_secureFile) {
                                        TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) secureFile5;
                                        if (Utilities.d(nfaVar8.e, tL_secureFile5.secret, 0)) {
                                            yf8.b(nfaVar8, tL_secureFile5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                rg8Var.W1(w6cVar6, str4, str2, w6cVar4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xf8 xf8Var;
        int i;
        int i2;
        rg8 rg8Var = this.p.d;
        if (tL_error != null) {
            boolean equals = tL_error.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                vsc vscVar = new vsc();
                vscVar.purpose = new m1c((byte) 1);
                vscVar.email = str;
                i2 = ((e) rg8Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(vscVar, new dq0((Object) this, (Object) this.b, (Object) this.e, (Object) this.n, (Object) this.a, (byte) 12));
                return;
            }
            xf8Var = this;
            if (tL_error.text.equals("PHONE_VERIFICATION_NEEDED")) {
                an.h3(new h98(xf8Var.a, tL_error, str, (byte) 2));
                return;
            }
        } else {
            xf8Var = this;
            TLRPC.TL_inputSecureValue tL_inputSecureValue = xf8Var.o;
            if (tL_inputSecureValue != null) {
                qsc qscVar = new qsc();
                qscVar.value = tL_inputSecureValue;
                qscVar.secure_secret_id = rg8Var.f1;
                i = ((e) rg8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(qscVar, new tn7(xf8Var, (TLRPC.TL_secureValue) tLObject, (byte) 4));
                return;
            }
        }
        xf8Var.a(tL_error, (TLRPC.TL_secureValue) tLObject, null);
    }
}
