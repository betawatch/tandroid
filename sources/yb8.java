// default package

import android.app.Activity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yb8 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ qic d;

    public /* synthetic */ yb8(String[] strArr, Activity activity, qic qicVar, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = activity;
        this.d = qicVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        qic qicVar = this.d;
        Activity activity = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (activity.checkSelfPermission(strArr[i]) == 0) {
                            z = true;
                        } else {
                            i++;
                        }
                    }
                }
                qicVar.a(Boolean.valueOf(z));
                break;
            default:
                int length2 = strArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        z = true;
                    } else if (activity.checkSelfPermission(strArr[i2]) == 0) {
                        i2++;
                    }
                }
                qicVar.a(Boolean.valueOf(z));
                break;
        }
    }
}
