// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x30 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ y30 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ x30(y30 y30Var, String str, ArrayList arrayList) {
        this.b = y30Var;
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
        y30 y30Var = this.b;
        switch (b) {
            case 0:
                y30Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cm.f3(new x30(y30Var, new ArrayList(), str3));
                    break;
                } else {
                    String S0 = on6.D0().S0(lowerCase, true, false);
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
                        ug7 ug7Var = (ug7) arrayList.get(i2);
                        int i3 = 0;
                        while (true) {
                            if (i3 < i) {
                                String str4 = strArr[i3];
                                String J0 = ug7Var.J0();
                                if (J0 != null && J0.length() != 0) {
                                    if (J0.toLowerCase().contains(str4)) {
                                        arrayList2.add(ug7Var);
                                    } else {
                                        int i4 = ug7Var.D;
                                        TLRPC.Message message = ug7Var.k;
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
                                            arrayList2.add(ug7Var);
                                        }
                                    }
                                }
                                i3++;
                            }
                        }
                    }
                    cm.f3(new x30(y30Var, arrayList2, str3));
                    break;
                }
                break;
            default:
                z30 z30Var = y30Var.n;
                if (z30Var.p1) {
                    z30Var.o1 = true;
                    y30Var.d = arrayList;
                    y30Var.e = str3;
                    y30Var.f();
                    z30Var.r1.m0(0);
                    le9.r(null, null, 2131747850, new Object[]{str3}, z30Var.v1);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x30(y30 y30Var, ArrayList arrayList, String str) {
        this.b = y30Var;
        this.c = arrayList;
        this.d = str;
    }
}
