// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class y40 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ z40 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ y40(z40 z40Var, String str, ArrayList arrayList) {
        this.b = z40Var;
        this.d = str;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String str;
        byte b = this.a;
        String str2 = null;
        String str3 = this.d;
        ArrayList arrayList = this.c;
        z40 z40Var = this.b;
        switch (b) {
            case 0:
                z40Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cn.g3(new y40(z40Var, new ArrayList(), str3));
                    break;
                } else {
                    String S0 = uo6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        str2 = S0;
                    }
                    int i = (str2 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i];
                    strArr[0] = lowerCase;
                    if (str2 != null) {
                        strArr[1] = str2;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        qh7 qh7Var = (qh7) arrayList.get(i2);
                        int i3 = 0;
                        while (true) {
                            if (i3 < i) {
                                String str4 = strArr[i3];
                                String M0 = qh7Var.M0();
                                if (M0 != null && M0.length() != 0) {
                                    if (M0.toLowerCase().contains(str4)) {
                                        arrayList2.add(qh7Var);
                                    } else {
                                        int i4 = qh7Var.D;
                                        TLRPC.Message message = qh7Var.k;
                                        TLRPC.Document document = i4 == 0 ? message.media.webpage.document : message.media.document;
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 < document.attributes.size()) {
                                                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i5);
                                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                    String str5 = documentAttribute.performer;
                                                    z = str5 != null ? str5.toLowerCase().contains(str4) : false;
                                                    if (!z && (str = documentAttribute.title) != null) {
                                                        z = str.toLowerCase().contains(str4);
                                                    }
                                                } else {
                                                    i5++;
                                                }
                                            } else {
                                                z = false;
                                            }
                                        }
                                        if (z) {
                                            arrayList2.add(qh7Var);
                                        }
                                    }
                                }
                                i3++;
                            }
                        }
                    }
                    cn.g3(new y40(z40Var, arrayList2, str3));
                    break;
                }
                break;
            default:
                a50 a50Var = z40Var.n;
                if (a50Var.p1) {
                    a50Var.o1 = true;
                    z40Var.d = arrayList;
                    z40Var.e = str3;
                    z40Var.f();
                    a50Var.r1.m0(0);
                    hd9.q(null, null, 2131747809, new Object[]{str3}, a50Var.v1);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y40(z40 z40Var, ArrayList arrayList, String str) {
        this.b = z40Var;
        this.c = arrayList;
        this.d = str;
    }
}
