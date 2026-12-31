// default package

import android.os.SystemClock;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class w0h implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x26 b;
    public final /* synthetic */ pjh c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ w0h(x26 x26Var, pjh pjhVar, String str, boolean z, byte b) {
        this.a = b;
        this.b = x26Var;
        this.c = pjhVar;
        this.d = str;
        this.e = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z;
        ArrayList v;
        ina inaVar;
        byte b = this.a;
        int i = 0;
        String str = this.d;
        pjh pjhVar = this.c;
        switch (b) {
            case 0:
                x26 x26Var = this.b;
                boolean z2 = this.e;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    v = pjhVar.v(str.substring(0, Math.min(str.length(), ws7.d3)));
                    Object[] objArr = new Object[4];
                    int size = v.size();
                    int i2 = 0;
                    while (i < size) {
                        Object obj = v.get(i);
                        i++;
                        IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
                        mqg mqgVar = new mqg();
                        mqgVar.b = identifiedLanguage.a;
                        mqgVar.a = Float.valueOf(identifiedLanguage.b);
                        nzh nzhVar = new nzh(mqgVar);
                        int i3 = i2 + 1;
                        int length = objArr.length;
                        if (length < i3) {
                            int i4 = length + (length >> 1) + 1;
                            if (i4 < i3) {
                                i4 = Integer.highestOneBit(i2) << 1;
                            }
                            if (i4 < 0) {
                                i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            }
                            objArr = Arrays.copyOf(objArr, i4);
                        }
                        objArr[i2] = nzhVar;
                        i2 = i3;
                    }
                    inaVar = new ina((byte) 25);
                    inaVar.b = osi.m(i2, objArr);
                    z = z2;
                } catch (RuntimeException e) {
                    e = e;
                    z = z2;
                }
                try {
                    x26Var.f(elapsedRealtime, z, new g1i(inaVar), null, kuh.b);
                    return v;
                } catch (RuntimeException e2) {
                    e = e2;
                    x26Var.f(elapsedRealtime, z, null, null, kuh.c);
                    throw e;
                }
            default:
                x26 x26Var2 = this.b;
                boolean z3 = this.e;
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                try {
                    String u = pjhVar.u(str.substring(0, Math.min(str.length(), ws7.d3)));
                    y6g y6gVar = new y6g((byte) 11);
                    mqg mqgVar2 = new mqg();
                    mqgVar2.b = u;
                    y6gVar.b = new nzh(mqgVar2);
                    x26Var2.f(elapsedRealtime2, z3, null, new q0i(y6gVar), kuh.b);
                    return u;
                } catch (RuntimeException e3) {
                    x26Var2.f(elapsedRealtime2, z3, null, null, kuh.c);
                    throw e3;
                }
        }
    }
}
