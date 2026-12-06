// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zqc implements srf {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public zqc() {
        this.a = -1L;
        this.f = new yqc(this);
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
                ((xqc) obj).b();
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
            xqc xqcVar = (xqc) obj;
            long j = this.a;
            if (j >= 0) {
                xqcVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) xqcVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((brc) this.e) != null) {
                xqcVar.d((yqc) this.f);
            }
            View view2 = (View) xqcVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // srf
    public final jy zza() {
        xze xzeVar = (xze) this.c;
        long j = this.a;
        pif pifVar = (pif) this.d;
        boolean z = this.b;
        su5 su5Var = (su5) this.e;
        vsf vsfVar = (vsf) this.f;
        byte b = 21;
        boolean z2 = false;
        vn2 vn2Var = new vn2(b, z2);
        g0e g0eVar = new g0e((byte) 10);
        g0eVar.b = Long.valueOf(j & Long.MAX_VALUE);
        g0eVar.c = pifVar;
        g0eVar.d = Boolean.valueOf(z);
        vn2Var.b = new ehf(g0eVar);
        xze.x.getClass();
        Bitmap bitmap = su5Var.a;
        r4f.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        bec becVar = new bec(b, z2);
        becVar.b = qgf.b;
        becVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        vn2Var.c = new tgf(becVar);
        vn2Var.d = xzeVar.e.a();
        if (vsfVar != null) {
            ArrayList arrayList = vsfVar.d;
            qmd qmdVar = gnd.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            tdf.a(length, array);
            vn2Var.f = gnd.m(length, array);
            ArrayList arrayList2 = vsfVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    tsf tsfVar = (tsf) obj;
                    z6d z6dVar = new z6d((byte) 20, z2);
                    z6dVar.b = Integer.valueOf(tsfVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    z6dVar.c = Integer.valueOf(tsfVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    z6dVar.d = Integer.valueOf(tsfVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    z6dVar.e = Integer.valueOf(tsfVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    npf npfVar = new npf(z6dVar);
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
                    objArr[i] = npfVar;
                    i = i3;
                }
                vn2Var.e = gnd.m(i, objArr);
            }
        }
        ng4 ng4Var = new ng4();
        ng4Var.c = yhf.b;
        ng4Var.f = new lof(vn2Var);
        return new jy(ng4Var, 0);
    }

    public /* synthetic */ zqc(xze xzeVar, long j, pif pifVar, boolean z, su5 su5Var, vsf vsfVar) {
        this.c = xzeVar;
        this.a = j;
        this.d = pifVar;
        this.b = z;
        this.e = su5Var;
        this.f = vsfVar;
    }
}
