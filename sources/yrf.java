// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yrf implements ori {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public yrf() {
        this.a = -1L;
        this.f = new xrf(this);
        this.c = new ArrayList();
    }

    public final void a() {
        if (this.b) {
            ArrayList arrayList = (ArrayList) this.c;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((wrf) obj).b();
            }
            this.b = false;
        }
    }

    public final void b() {
        View view;
        if (this.b) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wrf wrfVar = (wrf) obj;
            long j = this.a;
            if (j >= 0) {
                wrfVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) wrfVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((asf) this.e) != null) {
                wrfVar.d((xrf) this.f);
            }
            View view2 = (View) wrfVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // ori
    public final xy zza() {
        xzh xzhVar = (xzh) this.c;
        long j = this.a;
        oii oiiVar = (oii) this.d;
        boolean z = this.b;
        tr5 tr5Var = (tr5) this.e;
        rsi rsiVar = (rsi) this.f;
        byte b = 26;
        boolean z2 = false;
        ll2 ll2Var = new ll2(b, z2);
        mlf mlfVar = new mlf((byte) 27);
        mlfVar.b = Long.valueOf(j & Long.MAX_VALUE);
        mlfVar.c = oiiVar;
        mlfVar.d = Boolean.valueOf(z);
        ll2Var.b = new chi(mlfVar);
        xzh.x.getClass();
        Bitmap bitmap = tr5Var.a;
        c7i.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        slg slgVar = new slg();
        slgVar.a = ogi.b;
        slgVar.b = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        ll2Var.c = new rgi(slgVar);
        ll2Var.d = xzhVar.e.a();
        if (rsiVar != null) {
            ArrayList arrayList = rsiVar.d;
            xmg xmgVar = nng.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            gji.a(length, array);
            ll2Var.f = nng.m(length, array);
            ArrayList arrayList2 = rsiVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    psi psiVar = (psi) obj;
                    m7g m7gVar = new m7g(b, z2);
                    m7gVar.b = Integer.valueOf(psiVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    m7gVar.c = Integer.valueOf(psiVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    m7gVar.d = Integer.valueOf(psiVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    m7gVar.e = Integer.valueOf(psiVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    jpi jpiVar = new jpi(m7gVar);
                    int i3 = i + 1;
                    int length2 = objArr.length;
                    if (length2 < i3) {
                        int i4 = length2 + (length2 >> 1) + 1;
                        if (i4 < i3) {
                            i4 = Integer.highestOneBit(i) << 1;
                        }
                        if (i4 < 0) {
                            i4 = Integer.MAX_VALUE;
                        }
                        objArr = Arrays.copyOf(objArr, i4);
                    }
                    objArr[i] = jpiVar;
                    i = i3;
                }
                ll2Var.e = nng.m(i, objArr);
            }
        }
        s4f s4fVar = new s4f((byte) 4);
        s4fVar.d = xhi.b;
        s4fVar.g = new hoi(ll2Var);
        return new xy(s4fVar, 0);
    }

    public /* synthetic */ yrf(xzh xzhVar, long j, oii oiiVar, boolean z, tr5 tr5Var, rsi rsiVar) {
        this.c = xzhVar;
        this.a = j;
        this.d = oiiVar;
        this.b = z;
        this.e = tr5Var;
        this.f = rsiVar;
    }
}
