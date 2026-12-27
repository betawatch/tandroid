// default package

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wne implements uoh {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public wne() {
        this.a = -1L;
        this.f = new vne(this);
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
                ((une) obj).b();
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
            une uneVar = (une) obj;
            long j = this.a;
            if (j >= 0) {
                uneVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) uneVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((yne) this.e) != null) {
                uneVar.d((vne) this.f);
            }
            View view2 = (View) uneVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override // uoh
    public final rz zza() {
        axg axgVar = (axg) this.c;
        long j = this.a;
        rfh rfhVar = (rfh) this.d;
        boolean z = this.b;
        n26 n26Var = (n26) this.e;
        xph xphVar = (xph) this.f;
        boolean z2 = false;
        iq2 iq2Var = new iq2((byte) 23, z2);
        ymf ymfVar = new ymf((byte) 16);
        ymfVar.b = Long.valueOf(j & Long.MAX_VALUE);
        ymfVar.c = rfhVar;
        ymfVar.d = Boolean.valueOf(z);
        iq2Var.b = new feh(ymfVar);
        axg.x.getClass();
        Bitmap bitmap = n26Var.a;
        t2h.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        m7b m7bVar = new m7b((byte) 26, z2);
        m7bVar.b = rdh.b;
        m7bVar.c = Integer.valueOf(allocationByteCount & ConnectionsManager.DEFAULT_DATACENTER_ID);
        iq2Var.c = new udh(m7bVar);
        iq2Var.d = axgVar.e.a();
        if (xphVar != null) {
            ArrayList arrayList = xphVar.d;
            wjf wjfVar = mkf.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            rbh.a(length, array);
            iq2Var.f = mkf.m(length, array);
            ArrayList arrayList2 = xphVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    vph vphVar = (vph) obj;
                    e4f e4fVar = new e4f((byte) 22, z2);
                    e4fVar.b = Integer.valueOf(vphVar.c & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    e4fVar.c = Integer.valueOf(vphVar.d & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    e4fVar.d = Integer.valueOf(vphVar.e & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    e4fVar.e = Integer.valueOf(vphVar.f & ConnectionsManager.DEFAULT_DATACENTER_ID);
                    omh omhVar = new omh(e4fVar);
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
                    objArr[i] = omhVar;
                    i = i3;
                }
                iq2Var.e = mkf.m(i, objArr);
            }
        }
        f0e f0eVar = new f0e((byte) 4);
        f0eVar.d = afh.b;
        f0eVar.g = new mlh(iq2Var);
        return new rz(f0eVar, 0);
    }

    public /* synthetic */ wne(axg axgVar, long j, rfh rfhVar, boolean z, n26 n26Var, xph xphVar) {
        this.c = axgVar;
        this.a = j;
        this.d = rfhVar;
        this.b = z;
        this.e = n26Var;
        this.f = xphVar;
    }
}
