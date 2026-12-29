// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wjf implements kki {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public wjf() {
        this.a = -1L;
        this.f = new vjf(this);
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
                ((ujf) obj).b();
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
            ujf ujfVar = (ujf) obj;
            long j = this.a;
            if (j >= 0) {
                ujfVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) ujfVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((yjf) this.e) != null) {
                ujfVar.d((vjf) this.f);
            }
            View view2 = (View) ujfVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // kki
    public final cz zza() {
        qsh qshVar = (qsh) this.c;
        long j = this.a;
        hbi hbiVar = (hbi) this.d;
        boolean z = this.b;
        bx5 bx5Var = (bx5) this.e;
        nli nliVar = (nli) this.f;
        boolean z2 = false;
        vn2 vn2Var = new vn2((byte) 25, z2);
        sbg sbgVar = new sbg((byte) 20);
        sbgVar.b = Long.valueOf(j & Long.MAX_VALUE);
        sbgVar.c = hbiVar;
        sbgVar.d = Boolean.valueOf(z);
        vn2Var.b = new w9i(sbgVar);
        qsh.x.getClass();
        Bitmap bitmap = bx5Var.a;
        ryh.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        ul9 ul9Var = new ul9((byte) 29, z2);
        ul9Var.b = i9i.b;
        ul9Var.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        vn2Var.c = new l9i(ul9Var);
        vn2Var.d = qshVar.e.a();
        if (nliVar != null) {
            ArrayList arrayList = nliVar.d;
            nfg nfgVar = dgg.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            p7i.a(length, array);
            vn2Var.f = dgg.m(length, array);
            ArrayList arrayList2 = nliVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    lli lliVar = (lli) obj;
                    zzf zzfVar = new zzf((byte) 24, z2);
                    zzfVar.b = Integer.valueOf(lliVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    zzfVar.c = Integer.valueOf(lliVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    zzfVar.d = Integer.valueOf(lliVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    zzfVar.e = Integer.valueOf(lliVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    fii fiiVar = new fii(zzfVar);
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
                    objArr[i] = fiiVar;
                    i = i3;
                }
                vn2Var.e = dgg.m(i, objArr);
            }
        }
        sve sveVar = new sve((byte) 4);
        sveVar.d = qai.b;
        sveVar.g = new dhi(vn2Var);
        return new cz(sveVar, 0);
    }

    public /* synthetic */ wjf(qsh qshVar, long j, hbi hbiVar, boolean z, bx5 bx5Var, nli nliVar) {
        this.c = qshVar;
        this.a = j;
        this.d = hbiVar;
        this.b = z;
        this.e = bx5Var;
        this.f = nliVar;
    }
}
