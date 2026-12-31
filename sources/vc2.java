// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vc2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((yc2) obj4).a();
                sk.D((Context) obj3, (wue) obj2, new qi(this.b, obj, (byte) 4));
                break;
            case 1:
                xo3 xo3Var = (xo3) obj4;
                String str = (String) obj3;
                rn3 rn3Var = (rn3) obj2;
                d05 d05Var = (d05) obj;
                xo3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(rn3Var.a());
                }
                ArrayList q = ecf.q(null);
                int size = q.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = q.get(i);
                    i++;
                    xbf xbfVar = (xbf) obj5;
                    if (xbfVar != null && hashSet.add(xbfVar.a)) {
                        arrayList3.add(xbfVar.a);
                        arrayList4.add(xbfVar.b);
                    }
                }
                ArrayList p = ecf.p();
                int size2 = p.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = p.get(i2);
                    i2++;
                    xbf xbfVar2 = (xbf) obj6;
                    if (xbfVar2 != null && hashSet.add(xbfVar2.a)) {
                        arrayList3.add(xbfVar2.a);
                        arrayList4.add(xbfVar2.b);
                    }
                }
                rn3 rn3Var2 = xo3Var.N;
                byte b2 = 1;
                boolean z = (rn3Var2 == null || rn3Var2.e == null || xo3Var.M == null) ? false : true;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    arrayList.add(new m7(xo3Var.h, (CharSequence) arrayList4.get(i3), null, this.b, z && str2.equals(xo3Var.N.e)));
                    arrayList2.add(new so3(xo3Var, str2, b2));
                }
                d05Var.h(arrayList, arrayList2);
                break;
            default:
                xg2 xg2Var = (xg2) obj2;
                f2c f2cVar = (f2c) obj;
                ((sy0) obj4).dismiss();
                Activity X = pm.X((Activity) obj3);
                if (X != null) {
                    gg7.g1().edit().putBoolean("callmiconstart", xg2Var.a.q).apply();
                    pei.g(X, this.b, f2cVar, false, null, null);
                    break;
                }
                break;
        }
    }
}
