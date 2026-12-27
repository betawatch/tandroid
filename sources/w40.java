// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w40 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ x40 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ w40(x40 x40Var, String str, ArrayList arrayList) {
        this.b = x40Var;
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
        x40 x40Var = this.b;
        switch (b) {
            case 0:
                x40Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    an.h3(new w40(x40Var, new ArrayList(), str3));
                    break;
                } else {
                    String S0 = oo6.D0().S0(lowerCase, true, false);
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
                        hh7 hh7Var = (hh7) arrayList.get(i2);
                        int i3 = 0;
                        while (true) {
                            if (i3 < i) {
                                String str4 = strArr[i3];
                                String M0 = hh7Var.M0();
                                if (M0 != null && M0.length() != 0) {
                                    if (M0.toLowerCase().contains(str4)) {
                                        arrayList2.add(hh7Var);
                                    } else {
                                        int i4 = hh7Var.D;
                                        TLRPC.Message message = hh7Var.k;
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
                                            arrayList2.add(hh7Var);
                                        }
                                    }
                                }
                                i3++;
                            }
                        }
                    }
                    an.h3(new w40(x40Var, arrayList2, str3));
                    break;
                }
                break;
            default:
                y40 y40Var = x40Var.n;
                if (y40Var.p1) {
                    y40Var.o1 = true;
                    x40Var.d = arrayList;
                    x40Var.e = str3;
                    x40Var.f();
                    y40Var.r1.m0(0);
                    dd9.q(null, null, 2131747809, new Object[]{str3}, y40Var.v1);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ w40(x40 x40Var, ArrayList arrayList, String str) {
        this.b = x40Var;
        this.c = arrayList;
        this.d = str;
    }
}
