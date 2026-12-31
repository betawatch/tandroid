// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z3f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mba b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ z3f(mba mbaVar, String str, int i, byte b) {
        this.a = b;
        this.b = mbaVar;
        this.c = str;
        this.d = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        switch (this.a) {
            case 0:
                mba mbaVar = this.b;
                String str = this.c;
                int i = this.d;
                mbaVar.getClass();
                Utilities.g.b(new z3f(mbaVar, str, i, (byte) 1));
                break;
            default:
                mba mbaVar2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                a4f a4fVar = (a4f) mbaVar2.n;
                ArrayList arrayList = a4fVar.f;
                String lowerCase = str2.trim().toLowerCase();
                ArrayList arrayList2 = null;
                if (lowerCase.length() == 0) {
                    pm.h3(new mga((qb9) mbaVar2, i2, arrayList2, (Serializable) arrayList2, (byte) 17));
                    break;
                } else {
                    boolean z = false;
                    String S0 = rf6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        arrayList2 = S0;
                    }
                    int i3 = (arrayList2 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i3];
                    strArr[0] = lowerCase;
                    if (arrayList2 != null) {
                        strArr[1] = arrayList2;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    int i4 = 0;
                    while (i4 < arrayList.size()) {
                        iqb iqbVar = (iqb) arrayList.get(i4);
                        int i5 = z ? 1 : 0;
                        int i6 = i5;
                        boolean z2 = z;
                        while (true) {
                            if (i5 >= 2) {
                                break;
                            }
                            String K = i5 == 0 ? iqbVar.title : gd2.K(z2, iqbVar);
                            if (K != null) {
                                String lowerCase2 = K.toLowerCase();
                                for (int i7 = z2; i7 < i3; i7++) {
                                    String str3 = strArr[i7];
                                    if (lowerCase2.startsWith(str3) || dd8.t(" ", str3, lowerCase2)) {
                                        i6 = 1;
                                        if (i6 == 0) {
                                            arrayList3.add(iqbVar);
                                            arrayList4.add((String) a4fVar.h.get(i4));
                                        }
                                    }
                                }
                                if (i6 == 0) {
                                }
                            }
                            i5++;
                            z2 = 0;
                        }
                        i4++;
                        z = false;
                    }
                    pm.h3(new mga((qb9) mbaVar2, i2, arrayList3, (Serializable) arrayList4, (byte) 17));
                    break;
                }
                break;
        }
    }
}
